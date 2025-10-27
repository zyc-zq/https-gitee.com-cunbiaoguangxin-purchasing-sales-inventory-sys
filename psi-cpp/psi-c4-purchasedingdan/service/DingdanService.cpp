#include <stdafx.h>
#include "DingdanService.h"
#include "id/UuidFacade.h"
#include "../dao/DingdanDAO.h"
#include "domain/dto/DingdanDTO.h"
#include "SimpleDateTimeFormat.h"
#include "Mapper.h"

using oatpp::List;
using oatpp::String;

std::string DingdanService::getDfsServerAddrssUrl()
{
	/** 定义一个Nacos客户端对象，用于获取配置 */
	NacosClient _ns(ServerInfo::getInstance().getNacosAddr(), ServerInfo::getInstance().getNacosNs());
#ifdef LINUX
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("third-services.yaml");
#else
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("./conf/third-services.yaml");
#endif
	return "http://" + YamlHelper().getString(&_thirdServerConfig, "fastdfs.nginx-servers") + "/";
}

DingdanListPageJsonVO::Wrapper DingdanService::queryAllDingdan(const DingdanQuery::Wrapper& query)
{
	// 定义一个分页对象
	auto page = DingdanListPageDTO::createShared();
	page->pageIndex = query->pageIndex;
	page->pageSize = query->pageSize;

	// 获取总记录数
	DingdanDAO ud;
	auto count = ud.count(query);
	if (count <= 0) {                                                                            
		//return page;
		auto result = DingdanListPageJsonVO::createShared();                                                   
		return result;                                                                                        
	}
	page->total = count;
	page->calcPages();

	// 获取文件服务器地址
	std::string urlPrefix = getDfsServerAddrssUrl();
	// 查询分页数据
	auto list = ud.selectWithPage(query);
	for (auto one : list)
	{
		auto dingdan = DingdanListDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO_1(dingdan, one, id, Id, source, Source, frame, Frame, supplier, Supplier, time, Time, number, Number, total, Total, actual, Actual, people, People, arrival, Arrival, logistics, Logistics, file, File, data, Data, more, More, examine, Examine, state, State, user, User);
		/*if (one->getFile())
		{
			dingdan->file = urlPrefix + one->getFile()->getSavePath();
		}*/
		// 处理文件URL
		auto fileObj = one->getFileUrl();
		if (fileObj != nullptr && !fileObj->getSavePath().empty()) {
			dingdan->file = urlPrefix + fileObj->getSavePath();
		}
		page->addData(dingdan);
	}
	/*auto result = DingdanListPageJsonVO::createShared();                                                     
	result->success = true;   
	result->data = page;                                                                                     
	return result;*/
	
	auto result = DingdanListPageJsonVO::createShared();
	result->success(page);
	return result;
}

bool DingdanService::modifyDingdan(const DingdanDetailDTO::Wrapper& dto)
{
	// 创建订单详情对象
	DingdanDetailDO detail;
	ZO_STAR_DOMAIN_DTO_TO_DO(detail, dto, Pid, pid, Goods, goods, Attr, attr, Unit, unit, Warehouse, warehouse, Price, price, Nums, nums, Discount, discount, Dsc, dsc, Total, total, Tax, tax, Tat, tat, Tpt, tpt, Data, data, Handle, handle);

	// 手动设置ID（主键，用于WHERE条件）
	detail.setId(dto->id.getValue(""));

	// 执行数据修改
	DingdanDAO dao;
	bool updateResult = dao.update(detail) == 1;

	// 记录操作日志
	if (updateResult) {
		LogDO log;
		UuidFacade uuidGenerator;
		log.setId(uuidGenerator.genUuid());
		log.setTime(SimpleDateTimeFormat::format());
		log.setUser(dto->getPayload()->getUsername());
		log.setInfo("修改采购订单详情，ID: " + dto->id.getValue("") +
				   ", 商品: " + dto->goods.getValue("") +
				   ", 数量: " + std::to_string(dto->nums.getValue(0)) +
				   ", 单价: " + std::to_string(dto->price.getValue(0)));

		// 插入日志记录到log表
		std::string logSql = "INSERT INTO log (id, time, user, info) VALUES (?, ?, ?, ?)";
		SqlParams logParams;
		SQLPARAMS_PUSH(logParams, "s", std::string, log.getId());
		SQLPARAMS_PUSH(logParams, "s", std::string, log.getTime());
		SQLPARAMS_PUSH(logParams, "s", std::string, log.getUser());
		SQLPARAMS_PUSH(logParams, "s", std::string, log.getInfo());

		// 执行日志插入
		dao.getSqlSession()->executeUpdate(logSql, logParams);
	}

	return updateResult;
}

StringJsonVO::Wrapper DingdanService::examineDingdan(const DingdanExamineDTO::Wrapper& dto)
{
	// 定义返回对象
	auto jvo = StringJsonVO::createShared();

	// 参数验证
	if (!dto->ids || dto->ids->size() == 0) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	// 执行批量审核/反审核
	DingdanDAO dao;
	bool success;
	std::string actionDesc;
	std::string successMsg;
	std::string failMsg;

	// 根据status值判断操作类型
	if (dto->status == 1) {
		// status为1时，执行审核（将审核状态设为1-已审核）
		success = dao.batchUpdateExamineStatus(dto->ids, 1);
		actionDesc = ZH_WORDS_GETTER("dingdan.examine.detail.actionDesc1");
		successMsg = ZH_WORDS_GETTER("dingdan.examine.detail.successMsg1");
		failMsg = ZH_WORDS_GETTER("dingdan.examine.detail.failMsg1");
	} else if (dto->status == 0 || !dto->status) {
		// status为0或不传时，执行反审核（将审核状态设为0-未审核）
		
		// 直接使用DTO中的ids，不需要额外的vector
		// 查询每个订单的入库状态，分类存储
		auto canUnExamineList = List<String>::createShared();
		auto cannotUnExamineList = List<String>::createShared();

		// 创建一个简单的mapper来获取state字段
		class StateMapper : public Mapper<int> {
		public:
			int mapper(ResultSet* rs) const override {
				return rs->getInt("state");
			}
		};
		StateMapper stateMapper;

		for (const auto& id : *dto->ids) {
			std::string checkSql = "SELECT state FROM bor WHERE id = ?";
			SqlParams checkParams;
			SQLPARAMS_PUSH(checkParams, "s", std::string, id);

			// 使用mapper对象来获取state字段
			auto result = dao.getSqlSession()->executeQueryOne<int>(checkSql, stateMapper, checkParams);

			// state=2或3表示已入库或关闭，不能反审核
			if (result == 2 || result == 3) {
				cannotUnExamineList->push_back(String(id));
			} else {
				canUnExamineList->push_back(String(id));
			}
		}

		// 如果有已入库或关闭的订单，返回错误
		if (!cannotUnExamineList->empty()) {
			std::string errorMsg = ZH_WORDS_GETTER("dingdan.examine.errmsg1");
			for (v_int32 i = 0; i < cannotUnExamineList->size(); ++i) {
				errorMsg += (*cannotUnExamineList[i]).c_str();
				if (i < cannotUnExamineList->size() - 1) {
					errorMsg += ",";
				}
			}
			auto resultMsg = String(errorMsg);
			jvo->init(resultMsg, RS_FORBIDDEN);
			return jvo;
		}

		// 执行反审核
		if (!canUnExamineList->empty()) {

			success = dao.batchUpdateExamineStatus(canUnExamineList, 0);
			actionDesc = ZH_WORDS_GETTER("dingdan.examine.detail.actionDesc2");;
			successMsg = ZH_WORDS_GETTER("dingdan.examine.detail.successMsg2");
			failMsg = ZH_WORDS_GETTER("dingdan.examine.detail.failMsg2");
		} else {
			// 没有可反审核的订单
			auto errorMsg = String(ZH_WORDS_GETTER("dingdan.examine.detail.nothing"));
		jvo->init(errorMsg, RS_FORBIDDEN);
			return jvo;
		}
	} else {
		// 其他状态值无效
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	if (success) {
		// 记录操作日志
		for (const auto& id : *dto->ids) {
			LogDO log;
			UuidFacade uuidGenerator;
			log.setId(uuidGenerator.genUuid());
			log.setTime(SimpleDateTimeFormat::format());
			log.setUser(dto->getPayload()->getUsername());
			log.setInfo("订单" + actionDesc + "，订单ID: " + id);

			// 插入日志记录到log表
			std::string logSql = "INSERT INTO log (id, time, user, info) VALUES (?, ?, ?, ?)";
			SqlParams logParams;
			SQLPARAMS_PUSH(logParams, "s", std::string, log.getId());
			SQLPARAMS_PUSH(logParams, "s", std::string, log.getTime());
			SQLPARAMS_PUSH(logParams, "s", std::string, log.getUser());
			SQLPARAMS_PUSH(logParams, "s", std::string, log.getInfo());

			dao.getSqlSession()->executeUpdate(logSql, logParams);
		}

		jvo->success(successMsg);
	} else {
		jvo->fail(failMsg);
	}

	return jvo;
}
