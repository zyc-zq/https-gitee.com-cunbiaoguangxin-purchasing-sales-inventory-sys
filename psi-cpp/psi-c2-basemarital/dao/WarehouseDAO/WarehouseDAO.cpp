/*
 Copyright Zero One Star. All rights reserved.

 @Author: mlg
 @Date: 2025/10/27 20:26:52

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
#include "WarehouseDAO.h"
#include "WarehouseMapper.h"

std::string WarehouseDAO::queryConditionBuilder(const WarehouseQuery::Wrapper& query, SqlParams& params)
{
	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";
	if (query->name) {

		sqlCondition << " AND `name`=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
	}
	if (query->number) {

		sqlCondition << " AND number=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
	}
	if (query->contacts) {

		sqlCondition << " AND contacts=?";
		SQLPARAMS_PUSH(params, "i", std::string, query->contacts.getValue(0));
	}
	if (query->tel) {

		sqlCondition << " AND tel=?";
		SQLPARAMS_PUSH(params, "i", std::string, query->tel.getValue(0));
	}
	if (query->add) {

		sqlCondition << " AND add=?";
		SQLPARAMS_PUSH(params, "i", std::string, query->add.getValue(0));
	}
	if (query->data) {

		sqlCondition << " AND data=?";
		SQLPARAMS_PUSH(params, "i", std::string, query->data.getValue(0));
	}
	return sqlCondition.str();
}




uint64_t WarehouseDAO::count(const WarehouseQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "SELECT COUNT(*) FROM is_warehouse ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 执行查询
	return sqlSession->executeQueryNumerical(sql, params);
}

std::list<WarehouseDO> WarehouseDAO::selectWithPage(const WarehouseQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "SELECT name,number,contacts,tel,add,data FROM is_warehouse ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 构建分页条件
	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

	// 执行查询
	return sqlSession->executeQuery<WarehouseDO>(sql, WarehouseMapper(), params);
}

int WarehouseDAO::WarehouseDelete_is_warehouse_ById(std::string id)
{
	string sql = "DELETE FROM `is_warehouse` WHERE `id` = ?;";
	return sqlSession->executeUpdate(sql, "%s", id);
}
