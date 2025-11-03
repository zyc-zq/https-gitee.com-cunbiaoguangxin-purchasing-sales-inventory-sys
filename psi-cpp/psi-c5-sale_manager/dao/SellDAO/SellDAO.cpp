/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 14:26:52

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
#include "SellDAO.h"
#include "SellMapper.h"

std::list<SellDO> SellDAO::selectByNumber(const std::string& number)
{
    // 构建查询SQL
    std::string sql = "SELECT * FROM `sell` WHERE `number` = ?";

    // 设置参数
    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, number);
    OATPP_LOGD("SELL", sql.c_str());

    // 执行查询
    //auto resultSet = sqlSession->executeQuery(sql, params);
    SellMapper mapper;
    return sqlSession->executeQuery<SellDO>(sql, mapper,params);
}
