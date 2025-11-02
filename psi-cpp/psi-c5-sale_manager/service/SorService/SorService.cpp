#include "stdafx.h"
#include "SorService.h"
#include "dao/SorDAO/SorDAO.h"
#include "dao/SorInfoDAO/SorInfoDAO.h"
#include "../../Macros.h"
#include "NacosClient.h"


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
	UuidFacade uf{ 1 };
	auto id = uf.genUuid();

	//存储销售订单字段
	SorDO sdo;
	sdo.setId(id);
	sdo.setExamine(0);
	ZO_STAR_DOMAIN_DTO_TO_DO(sdo, dto, Customer, customer, Time, time, Number, number, Total, total, Actual,
		actual, People, people, Arrival, arrival, Logistics, logistics, Data, data, Examine, examine, State,
		state, User, user);
	SorDAO sd;
	cout << "in" << endl;
	if (sd.insert(sdo)) {
		if (dto->goodses && !dto->goodses->empty()) {
			//存储销售订单详情与商品字段
			for (auto& goodinfodto : *dto->goodses) {
				SorInfoDO sido;
				sido.setId(UuidFacade{ 1 }.genUuid());
				sido.setPid(id);
				SorInfoDAO sid;
				ZO_STAR_DOMAIN_DTO_TO_DO(sido, goodinfodto, Goods, goods, Attr, attr, Unit, unit, Warehouse,
					warehouse, Price, price, Nums, nums, Discount, discount, Dsc, dsc, Total, total);
				sid.insert(sido);
				cout << "1" << endl;

				/*if (!sid.insert(sido)) {
					return "";
				}*///暂时注释一下主要是为了在这后面输出一下，这个是数据库qurey返回result，然后Mapper之后，大概定个范围
			}
		}
		return id;
	}
	cout << "insert error" << endl;
	return "";
}