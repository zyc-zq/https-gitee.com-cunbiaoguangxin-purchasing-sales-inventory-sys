#pragma once

#ifndef _SUPPLIER_MAPPER_
#define _SUPPLIER_MAPPER_

#include "Mapper.h"
#include "../../domain/do/SupplierDO.h"

/**
 * 供应商表字段匹配映射
 */
class SupplierMapper : public Mapper<SupplierDO>
{
public:
    SupplierDO mapper(ResultSet* resultSet) const override
    {
        SupplierDO data;
        data.setId(resultSet->getString(1));
        data.setName(resultSet->getString(2));
        data.setCategory(resultSet->getString(3));
        data.setRate(resultSet->getString(4));
        data.setBank(resultSet->getString(5));
        data.setAccount(resultSet->getString(6));
        data.setTax(resultSet->getString(7));
        data.setBalance(resultSet->getString(8));
        data.setFrame(resultSet->getString(9));
        data.setUser(resultSet->getString(10));
        data.setData(resultSet->getString(11));
        data.setContacts(resultSet->getString(12));
        return data;
    }
};

/**
 * 供应商表字段匹配映射 - 智能指针版本
 */
class PtrSupplierMapper : public Mapper<PtrSupplierDO>
{
public:
    PtrSupplierDO mapper(ResultSet* resultSet) const override
    {
        auto data = std::make_shared<SupplierDO>();
        data->setId(resultSet->getString(1));
        data->setName(resultSet->getString(2));
        data->setCategory(resultSet->getString(3));
        data->setRate(resultSet->getString(4));
        data->setBank(resultSet->getString(5));
        data->setAccount(resultSet->getString(6));
        data->setTax(resultSet->getString(7));
        data->setBalance(resultSet->getString(8));
        data->setFrame(resultSet->getString(9));
        data->setUser(resultSet->getString(10));
        data->setData(resultSet->getString(11));
        data->setContacts(resultSet->getString(12));
        return data;
    }
};

#endif // !_SUPPLIER_MAPPER_
