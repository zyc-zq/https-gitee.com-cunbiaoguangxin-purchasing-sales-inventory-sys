#pragma once
#ifndef _SAMPLE_MAPPER_
#define _SAMPLE_MAPPER_
#include "Mapper.h"
#include "../../domain/do/SellDO.h"

/**
 * 示例表字段匹配映射
 */
class SellMapper : public Mapper<SellDO>{
public:
	SellDO mapper(ResultSet* resultSet) const override{
		SellDO data;
		data.setId(resultSet->getString("id"));//
		data.setFrame(resultSet->getString("frame"));//
		data.setCustomer(resultSet->getString("customer"));//
		data.setTotal(resultSet->getDouble("total"));//
		data.setTime(resultSet->getString("time"));//
		data.setNumber(resultSet->getString("number"));//
		data.setUser(resultSet->getString("user"));//
		data.setActual(resultSet->getDouble("actual"));//
		data.setMoney(resultSet->getDouble("money"));//
		data.setCost(resultSet->getDouble("cost"));//
		data.setExamine(resultSet->getInt("examine"));//
		data.setNucleus(resultSet->getInt("nucleus"));//
		data.setCse(resultSet->getInt("cse"));//
		data.setInvoice(resultSet->getInt("invoice"));//
		data.setCheck(resultSet->getInt("check"));//
		return data;
	}
};

/**
 * 示例表字段匹配映射-创建智能指针对象
 */
class PtrSellMapper : public Mapper<PtrSellDO>
{
public:
	PtrSellDO mapper(ResultSet* resultSet) const override
	{
		PtrSellDO data = std::make_shared<SellDO>();
		data->setId(resultSet->getString("id"));//
		data->setFrame(resultSet->getString("frame"));//
		data->setCustomer(resultSet->getString("customer"));//
		data->setTotal(resultSet->getDouble("total"));//
		data->setTime(resultSet->getString("time"));//
		data->setNumber(resultSet->getString("number"));//
		data->setUser(resultSet->getString("user"));//
		data->setActual(resultSet->getDouble("actual"));//
		data->setMoney(resultSet->getDouble("money"));//
		data->setCost(resultSet->getDouble("cost"));//
		data->setExamine(resultSet->getInt("examine"));//
		data->setNucleus(resultSet->getInt("nucleus"));//
		data->setCse(resultSet->getInt("cse"));//
		data->setInvoice(resultSet->getInt("invoice"));//
		data->setCheck(resultSet->getInt("check"));//
		return data;
	}
};




#endif