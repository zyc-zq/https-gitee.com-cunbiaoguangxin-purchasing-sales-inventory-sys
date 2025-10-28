/*
 Copyright Zero One Star. All rights reserved.

 @Author: mlg
 @Date: 2025/10/26 22:08:11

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
#include "stdafx.h"
#include "WarehouseService.h"
#include "../../dao/WarehouseDAO/WarehouseDAO.h"
#include "id/UuidFacade.h"
#include "id/SnowFlake.h"
#include "SimpleDateTimeFormat.h"



bool WareHouseService::updateData(const WarehouseAddDTO::Wrapper& dto)
{
	//雪花算法
	SnowFlake snowFlake(1, 1);
	// 组装DO数据
	WarehouseDO data;
	ZO_STAR_DOMAIN_DTO_TO_DO(data, dto, Id, id, Name, name, Number, number,Tel,tel,Add,add,Data,data);
	// 执行数据修改
	WarehouseDAO dao;
	return dao.update(data) == 1;
}

bool WareHouseService::removeData(const oatpp::List<oatpp::String>& ids)
{
	WarehouseDAO dao;
	// 开启事务
		dao.getSqlSession()->beginTransaction();
	// 循环删除
	int rows = 0;
	for (auto one : *ids.get())
	{
		rows += dao.WarehouseDelete_is_warehouse_ById(one.getValue({}));
	}
	// 判断是否全部删除成功
	if (rows == ids->size()) {
		// 提交事务
		dao.getSqlSession()->commitTransaction();
		return true;
	}
	// 回滚事务
	dao.getSqlSession()->rollbackTransaction();
	return false;
}
