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
#ifndef _DETAILREPORT_MAPPER_
#define _DETAILREPORT_MAPPER_

#include "Mapper.h"
#include "../domain/do/ReturnorderInfoDO.h"
// 示例表字段匹配映射
class ExReportDeMapper : public Mapper<BreInfoDo>
{
public:
    BreInfoDo mapper(ResultSet* resultSet) const override
    {
        BreInfoDo data;
        // 主键字段
        data.setId(resultSet->getString(1));      // 主键ID
        data.setPid(resultSet->getString(2));     // 所属ID（外键到主表）

        // 业务字段
        data.setGoods(resultSet->getString(3));   // 所属商品
        data.setAttr(resultSet->getString(4));     // 辅助属性
        data.setUnit(resultSet->getString(5));     // 单位
        data.setWarehouse(resultSet->getString(6));// 仓库
        data.setPrice(resultSet->getDouble(7));    // 单价 decimal(12,4)
        data.setNums(resultSet->getDouble(8));     // 数量 decimal(12,4)
        data.setDiscount(resultSet->getDouble(9)); // 折扣率 decimal(5,2)
        data.setDsc(resultSet->getDouble(10));     // 折扣额 decimal(12,4)
        data.setTotal(resultSet->getDouble(11));   // 金额 decimal(12,4)
        data.setTax(resultSet->getDouble(12));     // 税率 decimal(5,2)
        data.setTat(resultSet->getDouble(13));     // 税额 decimal(12,4)
        data.setTpt(resultSet->getDouble(14));     // 价税合计 decimal(12,4)
        data.setData(resultSet->getString(15));    // 备注信息
       /* data.setHandle(resultSet->getDouble(16));*/

        return data;
    }
};

// 示例表字段匹配映射-创建智能指针对象

class PtrExReportDeMapper : public Mapper<std::shared_ptr<BreInfoDo>>
{
public:
    std::shared_ptr<BreInfoDo> mapper(ResultSet* resultSet) const override
    {
        auto data = std::make_shared<BreInfoDo>(); // 创建智能指针
        // 正确映射字段（与 ExReportDeMapper 逻辑一致）
        data->setId(resultSet->getString(1));
        data->setPid(resultSet->getString(2));
        data->setGoods(resultSet->getString(3));
        data->setAttr(resultSet->getString(4));
        data->setUnit(resultSet->getString(5));
        data->setWarehouse(resultSet->getString(6));
        data->setPrice(resultSet->getDouble(7));
        data->setNums(resultSet->getDouble(8));
        data->setDiscount(resultSet->getDouble(9));
        data->setDsc(resultSet->getDouble(10));
        data->setTotal(resultSet->getDouble(11));
        data->setTax(resultSet->getDouble(12));
        data->setTat(resultSet->getDouble(13));
        data->setTpt(resultSet->getDouble(14));
        data->setData(resultSet->getString(15));
        return data; // 返回智能指针
    }
};
//class PtrExReportDeMapper : public Mapper<BreInfoDo>
//{
//public:
//    std::shared_ptr<BreInfoDo> mapper(ResultSet* resultSet) const override
//    {
//        auto data = std::make_shared<BreInfoDo>();
//         主键字段
//         主键字段
//        data->setId(resultSet->getString(1));      // 主键ID
//        data->setPid(resultSet->getString(2));     // 所属ID（外键到主表）
//
//         业务字段
//        data->setGoods(resultSet->getString(3));   // 所属商品
//        data->setAttr(resultSet->getString(4));     // 辅助属性
//        data->setUnit(resultSet->getString(5));     // 单位
//        data->setWarehouse(resultSet->getString(6));// 仓库
//        data->setPrice(resultSet->getDouble(7));    // 单价 decimal(12,4)
//        data->setNums(resultSet->getDouble(8));     // 数量 decimal(12,4)
//        data->setDiscount(resultSet->getDouble(9)); // 折扣率 decimal(5,2)
//        data->setDsc(resultSet->getDouble(10));     // 折扣额 decimal(12,4)
//        data->setTotal(resultSet->getDouble(11));   // 金额 decimal(12,4)
//        data->setTax(resultSet->getDouble(12));     // 税率 decimal(5,2)
//        data->setTat(resultSet->getDouble(13));     // 税额 decimal(12,4)
//        data->setTpt(resultSet->getDouble(14));     // 价税合计 decimal(12,4)
//        data->setData(resultSet->getString(15));    // 备注信息
//        /*data->setHandle(resultSet->getDouble(16));*/
//        return data;
//    }
//};


#endif // !_SAMPLE_MAPPER_