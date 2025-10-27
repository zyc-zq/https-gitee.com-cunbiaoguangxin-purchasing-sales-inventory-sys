#ifndef _GOODS_MAPPER_
#define _GOODS_MAPPER_

#include "Mapper.h"
#include "../../domain/do/GoodsDO.h"

/**
 * 商品表字段匹配映射
 */
class GoodsMapper : public Mapper<GoodsDO>
{
public:
	GoodsDO mapper(ResultSet* resultSet) const override
	{
		GoodsDO data;

		//data.setId(resultSet->getString(1));
		//data.setName(resultSet->getString(2));
		//data.setSex(resultSet->getString(3));
		//data.setAge(resultSet->getInt(4));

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
		//data->setSex(resultSet->getString(3));
		//data->setAge(resultSet->getInt(4));
		return data;
	}
};

#endif // !_GOODS_MAPPER_