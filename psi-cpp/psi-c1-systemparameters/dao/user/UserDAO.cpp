/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/07/19 14:41:24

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
#include "UserDAO.h"
#include "UserMapper.h"

uint64_t UserDAO::count(const UserQuery::Wrapper& query)
{
	string sql = "SELECT count(id) FROM `user` ";
	SqlParams params;
	if (query->name)
	{
		sql += "WHERE name LIKE CONCAT('%',?,'%') ";
		SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
	}
	return sqlSession->executeQueryNumerical(sql, params);
}

std::list<PtrUserDO> UserDAO::selectAll(const UserQuery::Wrapper& query)
{
	string sql = "SELECT su.id, su.name, su.py, su.tel, su.frame, su.role, su.user, su.pwd, su.img, "
		"sf.save_path AS avatar_save_path, sf.name AS avatar_name "  // 别名区分user.name和annex.name
		"FROM `user` su "
		"LEFT JOIN annex sf ON sf.id = su.img ";
	SqlParams params;
	if (query->name)
	{
		sql += "WHERE su.name LIKE CONCAT('%',?,'%') ";
		SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
	}
	sql += "LIMIT ?,?";
	SQLPARAMS_PUSH(params, "ull", uint64_t, (query->pageIndex.getValue(1) - 1) * query->pageSize.getValue(10));
	SQLPARAMS_PUSH(params, "ull", uint64_t, query->pageSize.getValue(10));
	return sqlSession->executeQuery<PtrUserDO>(sql, UserMapper(), params);
}

PtrUserDO UserDAO::selectById(const string& id)
{
	string sql ="SELECT su.id, su.name, su.py, su.tel, su.frame, su.role, su.user, su.pwd, su.img, "
		"sf.save_path AS avatar_save_path, sf.name AS avatar_name "  
		"FROM `user` su "
		"LEFT JOIN annex sf ON sf.id = su.img "  
		"WHERE su.id = ?";
	return sqlSession->executeQueryOne<PtrUserDO>(sql, UserMapper(), "%s", id);
}
