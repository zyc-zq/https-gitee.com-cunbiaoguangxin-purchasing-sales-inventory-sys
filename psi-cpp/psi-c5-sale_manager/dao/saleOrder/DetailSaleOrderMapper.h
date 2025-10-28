#pragma once

#ifndef  _DETAUKSAKEORDER_MAPPER_
#define _DETAUKSAKEORDER_MAPPER_

#include "Mapper.h"
#include "../../domain/do/sor_infoDO.h"


/*
	销售订单详情表匹配映射
*/
class DetailSaleOrderMapper : public Mapper<Sor_infoDO>
{
public:
	Sor_infoDO mapper(ResultSet* res)const override
	{
		Sor_infoDO data;
		data.setId(res->getString(1));
		data.setPid(res->getString(2));
		data.setAttr(res->getString(4));
		data.setUnit(res->getString(5));
		data.setWarehouse(res->getString(6));
		data.setPrice(res->getInt(7));
		data.setNums(res->getInt(8));
		data.setDiscount(res->getInt(9));
		data.setDsc(res->getInt(10));
		data.setTotal(res->getInt(11));
		data.setTax(res->getInt(12));
		data.setTat(res->getInt(13));
		data.setTpt(res->getInt(14));
		data.setData(res->getString(15));
		data.setHandle(res->getInt(16));
		return data;

	}
};

/*
	创建智能指针对象
*/
class PtrDetailSaleOrderMapper : public Mapper<PtrSor_infoDO>
{
	PtrSor_infoDO mapper(ResultSet* res)const override
	{
		auto data = std::make_shared< Sor_infoDO>();
		data.setId(res->getString(1));
		data.setPid(res->getString(2));
		data.setAttr(res->getString(4));
		data.setUnit(res->getString(5));
		data.setWarehouse(res->getString(6));
		data.setPrice(res->getInt(7));
		data.setNums(res->getInt(8));
		data.setDiscount(res->getInt(9));
		data.setDsc(res->getInt(10));
		data.setTotal(res->getInt(11));
		data.setTax(res->getInt(12));
		data.setTat(res->getInt(13));
		data.setTpt(res->getInt(14));
		data.setData(res->getString(15));
		data.setHandle(res->getInt(16));
		return data;
	}
};

#endif // ! _DETAUKSAKEORDER_MAPPER_
