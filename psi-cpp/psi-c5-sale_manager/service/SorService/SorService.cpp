#include "stdafx.h"
#include "SorService.h"
#include "service/SellInfoService/SellInfoService.h"	//销售单详情查询
#include "service/BorInfoService/BorInfoService.h"		//采购订单详情查询
#include "domain/do/SellInfoDO.h"
#include "domain/do/BorInfoDO.h"


typedef oatpp::data::mapping::type::String String;


SO_by_saleJsonVO::Wrapper SorService::getSellGenerateData(const SellGenerateDTO::Wrapper& create)
{
	std::string pid = create->pid;
	auto res = SO_by_saleJsonVO::createShared();
	SellInfoService ser;
	PtrSellInfoDO sdo = ser.queryByPid(pid);
	// 如果查询失败
	if (!sdo)
	{
		res->code = 114514;
		res->message = "Can't find the corresponding PID";
		return res;
	}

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

PO_by_saleJsonVO::Wrapper SorService::getPurchaseGenerateData(const PurchaseGenerateDTO::Wrapper& create)
{
	std::string pid = create->pid;
	auto res = PO_by_saleJsonVO::createShared();
	BorInfoService ber;
	PtrBorInfoDO sdo = ber.queryByPid(pid);
	// 如果查询失败
	if (!sdo)
	{
		res->code = 114514;
		res->message = "Can't find the corresponding PID";
		return res;
	}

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
