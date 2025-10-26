/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/18 19:25:14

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
#include "OrganizationMapper.h"
#include "OrganizationDAO.h"

//获取数据库数据并映射到Do中
std::list<PtrOrganizationDO> OrganizationDAO::selectAll()
{
    string sql = "select id,pid,name,sort,data from frame ORDER BY sort ASC;";
    return sqlSession->executeQuery<PtrOrganizationDO>(sql, OrgMapper());
}

PtrOrganizationDO OrganizationDAO::selectById(const string& id)
{
    string sql = "select id,pid,name,sort,data from frame where id=?;";
    return sqlSession->executeQueryOne<PtrOrganizationDO>(sql, OrgMapper(), "%s", id);
}