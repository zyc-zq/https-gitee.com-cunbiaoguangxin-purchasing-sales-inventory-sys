#ifndef _SUPPLIER_MAPPER_H
#define _SUPPLIER_MAPPER_H

#include "Mapper.h"
#include "domain/do/SupplierDO.h"
// SupplierMapper
class SupplierMapper : public Mapper<SupplierDO>
{
public:
	SupplierDO mapper(ResultSet* resultSet) const override
	{
		SupplierDO data;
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
class PtrSupplierMapper : public Mapper<PtrSupplierDO>
{
public:
	PtrSupplierDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<PtrSupplierDO>();
		//data->setId(resultSet->getString(1));
		//data->setName(resultSet->getString(2));
		//data->setSex(resultSet->getString(3));
		//data->setAge(resultSet->getInt(4));
		return data;
	}
};


#endif // !_SUPPLIER_MAPPER_H
