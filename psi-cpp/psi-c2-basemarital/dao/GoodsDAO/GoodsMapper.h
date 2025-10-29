#ifndef GOODSMAPPER_H
#define GOODSMAPPER_H
#include "Mapper.h"
#include "../../domain/do/GoodsDO.h"
#include "memory"
class GoodsMapper : public Mapper<GoodsDO>
{
public:
	GoodsDO mapper(ResultSet* resultSet) const override
	{
		GoodsDO data;
		data.setId(resultSet->getString(1));
		data.setName(resultSet->getString(2));
		data.setNumber(resultSet->getString(3));
		data.setCategory(resultSet->getString(4));
		data.setBrand(resultSet->getString(5));
		data.setUnit(resultSet->getString(6));
		return data;
	}
};
/**
 * 示例表字段匹配映射-创建智能指针对象
 */
class PtrGoodsMapper : public Mapper<PtrGoodsDO>
{
public:
	PtrGoodsDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<GoodsDO>();
		data->setId(resultSet->getString(1));
		data->setName(resultSet->getString(2));
		data->setNumber(resultSet->getString(3));
		data->setCategory(resultSet->getString(4));
		data->setBrand(resultSet->getString(5));
		data->setUnit(resultSet->getString(6));
		return data;
	}
};
#endif // !GOODSMAPPER_HUSERMAPPER_H_