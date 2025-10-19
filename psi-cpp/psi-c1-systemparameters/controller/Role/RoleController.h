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
#ifndef _ROLECONTROLLER_H_
#define _ROLECONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include"domain/query/Role/RoleQuery.h"
#include"domain/vo/Role/RoleVO.h"


#include OATPP_CODEGEN_BEGIN(ApiController)
#define API_TAG ZH_WORDS_GETTER("role.tag")

class RoleController : public oatpp::web::server::api::ApiController
{
    // 定义控制器访问入口
    API_ACCESS_DECLARE(RoleController);
public:
    API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("role.query-all.summary"), queryAllRole, RoleQuery, RoleListPageJsonVO::Wrapper, API_TAG);
    API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/roles", queryAllRole, RoleQuery, executeQueryALL(query));
private: // 定义接口执行函数
	RoleListPageJsonVO::Wrapper executeQueryALL(const RoleQuery::Wrapper& query);
};
#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_ROLECONTROLLER_H_