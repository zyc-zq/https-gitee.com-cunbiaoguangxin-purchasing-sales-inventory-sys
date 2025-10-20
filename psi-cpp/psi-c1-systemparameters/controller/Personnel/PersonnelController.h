#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/13 21:38:24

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
#ifndef _PERSONNELCONTROLLER_H_
#define _PERSONNELCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/Personnel/PersonnelQuery.h"
#include "domain/vo/Personnel/PersonnelVO.h"
#include "domain/dto/Personnel/PersonnelDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("per.tag")


class PersonnelController : public oatpp::web::server::api::ApiController
{
    // 定义控制器访问入口
    API_ACCESS_DECLARE(PersonnelController);
public://定义接口

	// 查询所有人员接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("per.query-all.summary"), queryAllCus, PersonnelQuery, PersonnelListPageJsonVO::Wrapper, API_TAG);
	// 查询所有人员接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/per", queryAllCus, PersonnelQuery, executeQueryAll(query));

	// 获取人员详细信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("per.query-one.summary"), queryOnePer, PersonnelDetailJsonVO::Wrapper, API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("per.field.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
	);
	// 获取客户详细信息接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/per/detail", queryOnePer, QUERY(String, id), executeQueryOne(id));

private: // 定义接口执行函数
	// 查询所有人员
	PersonnelListPageJsonVO::Wrapper executeQueryAll(const PersonnelQuery::Wrapper& query);
	// 获取人员详细信息
	PersonnelDetailJsonVO::Wrapper executeQueryOne(const String& id);
};

#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_PERSONNELCONTROLLER_H_