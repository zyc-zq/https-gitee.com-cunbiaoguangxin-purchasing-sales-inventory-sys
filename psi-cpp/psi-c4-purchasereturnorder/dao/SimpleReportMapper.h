#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 14:21:55

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

      https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#ifndef _SIMPLEREPORT_MAPPER_
#define _SIMPLEREPORT_MAPPER_

#include "Mapper.h"
#include "../domain/do/getreturnlistD0.h"
// 示例表字段匹配映射
class SimpleReportMapper : public Mapper<BreDO>
{
public:
    BreDO mapper(ResultSet* resultSet) const override
    {
        BreDO data;
        // 主键字段
        data.setId(resultSet->getString(1));

        // 业务字段
        data.setFrame(resultSet->getString(2));
        data.setSupplier(resultSet->getString(3));
        data.setTime(resultSet->getString(4));
        data.setNumber(resultSet->getString(5));
        data.setTotal(resultSet->getDouble(6));
        data.setActual(resultSet->getDouble(7));

        data.setMoney(resultSet->getDouble(8));
        data.setMoney1(resultSet->getDouble(9));  // Int8 对应 getInt
        data.setCost(resultSet->getDouble(10));   // Int8 对应 getInt
        data.setPeople(resultSet->getString(11));
        data.setExamine(resultSet->getInt(12));
        data.setNucleus(resultSet->getInt(13));
        data.setCse(resultSet->getInt(14));
        data.setInvoice(resultSet->getInt(15));
        data.setCheck(resultSet->getInt(16));
        
        data.setUser(resultSet->getString(17));
        data.setData(resultSet->getString(18));

        //// 系统字段
        //data.setMore(resultSet->getString(14));
        //data.setExamine(resultSet->getInt(15));
        //data.setState(resultSet->getInt(16));
        //data.setUser(resultSet->getString(17));

        return data;
    }
};

// 示例表字段匹配映射-创建智能指针对象
//class PtrExReportSimMapper : public Mapper<PtrPurchaseDingDanDO>
//{
//public:
//    PtrPurchaseDingDanDO mapper(ResultSet* resultSet) const override
//    {
//        auto data = std::make_shared<PurchaseDingDanDO>();
//        // 主键字段
//        data->setId(resultSet->getString(1));
//
//        // 业务字段
//        data->setFrame(resultSet->getString(2));
//        data->setSupplier(resultSet->getString(3));
//        data->setTime(resultSet->getString(4));
//        data->setNumber(resultSet->getString(5));
//        data->setTotal(resultSet->getInt(6));
//        data->setActual(resultSet->getInt(7));
//        data->setArrival(resultSet->getString(8));
//        data->setExamine(resultSet->getInt(9));  // Int8 对应 getInt
//        data->setState(resultSet->getInt(10));   // Int8 对应 getInt
//        data->setPeople(resultSet->getString(11));
//        data->setUser(resultSet->getString(12));
//        data->setData(resultSet->getString(13));
//
//        // 系统字段
//        data->setMore(resultSet->getString(14));
//        data->setExamine(resultSet->getInt(15));
//        data->setState(resultSet->getInt(16));
//        data->setUser(resultSet->getString(17));
//        return data;
//    }
//};


#endif // !_SAMPLE_MAPPER_