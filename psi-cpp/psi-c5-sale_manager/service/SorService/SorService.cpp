#include "stdafx.h"
#include "SorService.h"
#include "dao/SorDAO/SorDAO.h"
#include "dao/SorInfoDAO/SorInfoDAO.h"
#include "../../Macros.h"
#include "NacosClient.h"
#include "id/UuidFacade.h"
#include "TransactionManager.h"


////获取文件服务器地址
//std::string SorService::getDfsServerAddrssUrl() {
//	/** 定义一个Nacos客户端对象，用于获取配置 */
//	NacosClient _ns(ServerInfo::getInstance().getNacosAddr(), ServerInfo::getInstance().getNacosNs());
//#ifdef LINUX
//	/** 读取配置数据节点 */
//	auto _thirdServerConfig = _ns.getConfig("third-services.yaml");
//#else
//	/** 读取配置数据节点 */
//	auto _thirdServerConfig = _ns.getConfig("./conf/third-services.yaml");
//#endif
//	return "http://" + YamlHelper().getString(&_thirdServerConfig, "fastdfs.nginx-servers") + "/";
//}

//分页查询销售订单列表（条件+分页）
SaleOrderListPageDTO::Wrapper SorService::listAll(const SaleOrderListQuery::Wrapper& query) {
	auto page = SaleOrderListPageDTO::createShared();
	page->pageIndex = query->pageIndex;
	page->pageSize = query->pageSize;

	SorDAO sd;
	auto count = sd.count(query);
	if (count <= 0) {
		return page;
	}
	page->total = count;
	page->calcPages();

	//std::string urlPrefix = getDfsServerAddrssUrl();
	auto list = sd.selectAll(query);

	for (auto one : list) {
		auto saleOrder = SaleOrderListDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO_1(saleOrder, one, frame, Frame, customer, Customer, time, Time, number,
			Number, total, Total, actual, Actual, arrival, Arrival, people, People, examine, Examine, state,
			State, user, User, data, Data);
		//判断
		/*if (one->getAnnex()) {
			saleOrder->fileUrl = urlPrefix + one->getAnnex()->getSavePath();
		}*/
		page->addData(saleOrder);
	}
	return page;
}

std::string SorService::saveData(const SaleOrderAddDTO::Wrapper& dto) {
	//将dto中数据提取到do中
	//dto中sor字段正常，sorinfo和good字段存储在列表字段中
	UuidFacade uf(1);
	auto id = uf.genUuid();
	std::cout << id << " " << id.size() << '\n';

	//存储销售订单字段
	SorDO sdo;
	sdo.setId(id);
	//sdo.setExamine(0);
	ZO_STAR_DOMAIN_DTO_TO_DO(sdo, dto, Customer, customer, Time, time, Number, number, Total, total, Actual,
		actual, People, people, Arrival, arrival, Logistics, logistics, Data, data, Examine, examine, State,
		state, User, user);
	SorDAO sd;
	SorInfoDAO sid;
	// 定义事务管理器
	TransactionManager tm(&sd, &sid);
	int rows = sd.insert(sdo);
	// 存储销售订单详情
	for (auto& goodinfodto : *dto->goodses) {
		SorInfoDO sido;
		sido.setId(uf.genUuid());
		sido.setPid(id);
		ZO_STAR_DOMAIN_DTO_TO_DO(sido, goodinfodto, Total, total, Tat, tat);
		sido.setTpt(sido.getTotal() - sido.getTat());
		ZO_STAR_DOMAIN_DTO_TO_DO(sido, goodinfodto, Goods, goods, Attr, attr, Unit, unit, Warehouse,
			warehouse, Price, price, Nums, nums, Discount, discount, Dsc, dsc, Total, total);
		rows += sid.insert(sido);
	}
	// 判断是否提交事务
	if (rows == dto->goodses->size() + 1) 
	{
		tm.commit();
		return id;
	}
	tm.rollback();
	return "";
}