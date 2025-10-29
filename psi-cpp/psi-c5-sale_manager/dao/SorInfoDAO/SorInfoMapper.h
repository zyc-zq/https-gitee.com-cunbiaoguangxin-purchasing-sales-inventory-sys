#pragma once

#ifndef _DETAUKSAKEORDER_MAPPER_
#define _DETAUKSAKEORDER_MAPPER_

#include "Mapper.h"
#include "../../domain/do/SorInfoDO.h"


/*
	销售订单详情表匹配映射
*/
class SorInfoMapper : public Mapper<SorInfoDO>
{
public:
	SorInfoDO mapper(ResultSet* res)const override
	{
		SorInfoDO data;
		data.setId(res->getString("id"));
		data.setPid(res->getString("pid"));
		data.setGoods(res->getString("goods"));
		data.setAttr(res->getString("attr"));
		data.setUnit(res->getString("unit"));
		data.setWarehouse(res->getString("warehouse"));
		data.setPrice(res->getInt("price"));
		data.setNums(res->getInt("nums"));
		data.setDiscount(res->getInt("discount"));
		data.setDsc(res->getInt("dsc"));
		data.setTotal(res->getInt("total"));
		data.setTax(res->getInt("tax"));
		data.setTat(res->getInt("tat"));
		data.setTpt(res->getInt("tpt"));
		data.setData(res->getString("data"));
		data.setHandle(res->getInt("handle"));
		return data;

	}
};

/*
	创建智能指针对象
*/
class PtrSorInfoMapper : public Mapper<PtrSor_infoDO>
{
public:
	PtrSor_infoDO mapper(ResultSet* res)const override
	{
		PtrSor_infoDO data = std::make_shared<SorInfoDO>();
		data->setId(res->getString("id"));
		data->setPid(res->getString("pid"));
		data->setAttr(res->getString("attr"));
		data->setGoods(res->getString("goods"));
		data->setUnit(res->getString("unit"));
		data->setWarehouse(res->getString("warehouse"));
		data->setPrice(res->getInt("price"));
		data->setNums(res->getInt("nums"));
		data->setDiscount(res->getInt("discount"));
		data->setDsc(res->getInt("dsc"));
		data->setTotal(res->getInt("total"));
		data->setTax(res->getInt("tax"));
		data->setTat(res->getInt("tat"));
		data->setTpt(res->getInt("tpt"));
		data->setData(res->getString("data"));
		data->setHandle(res->getInt("handle"));
		return data;
	}
};

#endif // ! _DETAUKSAKEORDER_MAPPER_
