#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: mlg
 @Date: 2025/10/27 20:21:55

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
#ifndef _WAREHOUSE_MAPPER_
#define _WAREHOUSE_MAPPER_

#include "Mapper.h"
#include "../../domain/do/WarehouseDO.h"

/**
 * 示例表字段匹配映射
 */
class WarehouseMapper : public Mapper<WarehouseDO>
{
public:
	WarehouseDO mapper(ResultSet* resultSet) const override
	{
		WarehouseDO data;
		data.setId(resultSet->getString(1));
		data.setName(resultSet->getString(2));
		data.setNumber(resultSet->getString(3));
		data.setFrame(resultSet->getInt(4));
		data.setContacts(resultSet->getString(5));
		data.setTel(resultSet->getString(6));
		data.setAdd(resultSet->getString(7));
		data.setData(resultSet->getString(8));
		return data;
	}
};

/**
 * 示例表字段匹配映射-创建智能指针对象
 */
class PtrWarehouseMapper : public Mapper<PtrWarehouseDO>
{
public:
	PtrWarehouseDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<WarehouseDO>();
		data->setId(resultSet->getString(1));
		data->setName(resultSet->getString(2));
		data->setNumber(resultSet->getString(3));
		data->setFrame(resultSet->getInt(4));
		data->setContacts(resultSet->getString(5));
		data->setTel(resultSet->getString(6));
		data->setAdd(resultSet->getString(7));
		data->setData(resultSet->getString(8));
		return data;
	}
};

#endif // !_SAMPLE_MAPPER_