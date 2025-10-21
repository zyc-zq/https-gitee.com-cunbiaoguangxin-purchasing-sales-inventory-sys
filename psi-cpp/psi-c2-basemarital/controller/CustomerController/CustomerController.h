#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/18 19:19:32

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
#ifndef _CUSTOMERCONTROLLER_H_
#define _CUSTOMERCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/CustomerQuery/CustomerQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class CustomerController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(CustomerController);
public: 
	// 查询所有客户接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("cus.query-all.summary"), queryAllCus, CustomerQuery, CustomerListPageJsonVO::Wrapper, API_TAG);
	// 查询所有客户接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/cus", queryAllCus, CustomerQuery, executeQueryAll(query));
private: 
	// 查询所有客户
	CustomerListPageJsonVO::Wrapper executeQueryAll(const CustomerQuery::Wrapper& query);
};

#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_CUSTOMERCONTROLLER_H_