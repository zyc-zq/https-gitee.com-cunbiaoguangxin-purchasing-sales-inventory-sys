#include "stdafx.h"
#include "SorService.h"
#include "service/SellInfoService/SellInfoService.h"
#include "domain/do/SellInfoDO.h"


typedef oatpp::data::mapping::type::String String;


SO_by_saleJsonVO::Wrapper SorService::getSellGenerateData(const SellGenerateDTO::Wrapper& create)
{
	std::string id = create->id;
	SellInfoService ser;
	PtrSellInfoDO sdo = ser.queryById(id);

	auto res = SO_by_saleJsonVO::createShared();
	res->code = 10000;
	res->message = "114514";
	//res->success
	//String s;
	res->pid = String(sdo.get()->getPid());
	res->goods = String(sdo.get()->getGoods());
	res->unit = String(sdo.get()->getUnit());
	//仓库要与销售订单一致
	res->warehouse = create->warehouse;
	res->price = sdo.get()->getPrice();
	res->nums = sdo.get()->getNums();
	res->total = sdo.get()->getTotal();
	res->tax = sdo.get()->getTax();
	res->tat = sdo.get()->getTat();
	res->tpt = sdo.get()->getTpt();


	return res;
}
