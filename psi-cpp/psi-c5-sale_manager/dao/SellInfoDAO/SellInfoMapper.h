#pragma once
#ifndef _SAMPLE_MAPPER_
#define _SAMPLE_MAPPER_

#include "Mapper.h"
#include "../../domain/do/SellInfoDO.h"



/**
 * 示例表字段匹配映射-创建智能指针对象
 */
class PtrSampleMapper : public Mapper<PtrSellInfoDO>
{
public:
	PtrSellInfoDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<SellInfoDO>();
		data->setId(resultSet->getInt("id"));
		data->setPid(resultSet->getInt("pid"));
		data->setSource(resultSet->getInt("source"));
		data->setGoods(resultSet->getInt("goods"));
		data->setAttr(resultSet->getString("attr"));
		data->setUnit(resultSet->getString("unit"));
		data->setWarehouse(resultSet->getInt("warehouse"));
		data->setBatch(resultSet->getString("batch"));
		data->setMfd(resultSet->getInt("mfd"));
		data->setPrice(resultSet->getDouble("price"));
		data->setNums(resultSet->getDouble("nums"));
		data->setSerial(resultSet->getString("serial"));
		data->setDiscount(resultSet->getDouble("discount"));
		data->setDsc(resultSet->getDouble("dsc"));
		data->setTotal(resultSet->getDouble("total"));
		data->setTax(resultSet->getDouble("tax"));
		data->setTat(resultSet->getDouble("tat"));
		data->setTpt(resultSet->getDouble("tpt"));
		data->setData(resultSet->getString("data"));
		data->setRetreat(resultSet->getDouble("retreat"));
		return data;
	}
};

#endif // !_SAMPLE_MAPPER_

