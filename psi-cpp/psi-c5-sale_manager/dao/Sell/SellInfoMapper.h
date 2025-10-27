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
#ifndef _SAMPLE_MAPPER_
#define _SAMPLE_MAPPER_

#include "Mapper.h"
#include "../../domain/do/SellInfoDO.h"

/**
 * 示例表字段匹配映射
 */
class SellInfoMapper : public Mapper<SellInfoDO>
{
public:
    SellInfoDO mapper(ResultSet* resultSet) const override
    {
        SellInfoDO data;

        // 按照表中字段顺序依次赋值
        data.setId(resultSet->getInt(1));           // id - int -> getInt
        data.setPid(resultSet->getInt(2));          // pid - int -> getInt
        data.setSource(resultSet->getInt(3));       // source - int -> getInt
        data.setGoods(resultSet->getInt(4));        // goods - int -> getInt
        data.setAttr(resultSet->getString(5));         // attr - varchar -> getString
        data.setUnit(resultSet->getString(6));         // unit - varchar -> getString
        data.setWarehouse(resultSet->getInt(7));    // warehouse - int -> getInt
        data.setBatch(resultSet->getString(8));        // batch - varchar -> getString
        data.setMfd(resultSet->getInt(9));          // mfd - int -> getInt
        data.setPrice(resultSet->getDouble(10));       // price - decimal -> getDouble
        data.setNums(resultSet->getDouble(11));        // nums - decimal -> getDouble
        data.setSerial(resultSet->getString(12));      // serial - text -> getString
        data.setDiscount(resultSet->getDouble(13));    // discount - decimal -> getDouble
        data.setDsc(resultSet->getDouble(14));         // dsc - decimal -> getDouble
        data.setTotal(resultSet->getDouble(15));       // total - decimal -> getDouble
        data.setTax(resultSet->getDouble(16));         // tax - decimal -> getDouble
        data.setTat(resultSet->getDouble(17));         // tat - decimal -> getDouble
        data.setTpt(resultSet->getDouble(18));         // tpt - decimal -> getDouble
        data.setData(resultSet->getString(19));        // data - varchar -> getString
        data.setRetreat(resultSet->getDouble(20));     // retreat - decimal -> getDouble

        return data;
    }
};

/**
 * 示例表字段匹配映射-创建智能指针对象
 */
class PtrSellInfoMapper : public Mapper<PtrSellInfoDO>
{
public:
	PtrSellInfoDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<SellInfoDO>();
        // 按照表中字段顺序依次赋值
        data->setId(resultSet->getInt(1));           // id - int -> getInt
        data->setPid(resultSet->getInt(2));          // pid - int -> getInt
        data->setSource(resultSet->getInt(3));       // source - int -> getInt
        data->setGoods(resultSet->getInt(4));        // goods - int -> getInt
        data->setAttr(resultSet->getString(5));         // attr - varchar -> getString
        data->setUnit(resultSet->getString(6));         // unit - varchar -> getString
        data->setWarehouse(resultSet->getInt(7));    // warehouse - int -> getInt
        data->setBatch(resultSet->getString(8));        // batch - varchar -> getString
        data->setMfd(resultSet->getInt(9));          // mfd - int -> getInt
        data->setPrice(resultSet->getDouble(10));       // price - decimal -> getDouble
        data->setNums(resultSet->getDouble(11));        // nums - decimal -> getDouble
        data->setSerial(resultSet->getString(12));      // serial - text -> getString
        data->setDiscount(resultSet->getDouble(13));    // discount - decimal -> getDouble
        data->setDsc(resultSet->getDouble(14));         // dsc - decimal -> getDouble
        data->setTotal(resultSet->getDouble(15));       // total - decimal -> getDouble
        data->setTax(resultSet->getDouble(16));         // tax - decimal -> getDouble
        data->setTat(resultSet->getDouble(17));         // tat - decimal -> getDouble
        data->setTpt(resultSet->getDouble(18));         // tpt - decimal -> getDouble
        data->setData(resultSet->getString(19));        // data - varchar -> getString
        data->setRetreat(resultSet->getDouble(20));     // retreat - decimal -> getDouble
		return data;
	}
};

#endif // !_SAMPLE_MAPPER_