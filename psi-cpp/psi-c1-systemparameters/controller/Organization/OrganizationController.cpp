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
#include "stdafx.h"
#include "OrganizationController.h"
#include "OrganizationController.h"

// 查询所有组织
OrganizationListJsonVO::Wrapper OrganizationController::executeQueryAll(const OrganizationQuery::Wrapper& query)
{
	return{};
}

// 获取组织详细信息
OrganizationDetailJsonVO::Wrapper OrganizationController::executeQueryOne(const String& id)
{
	return {};
}

//获取组织结构树
OrganizationTreeJsonVO::Wrapper OrganizationController::executeQueryTree()
{
	return {};
}

StringJsonVO::Wrapper OrganizationController::execAdd(const OrganizationAddDTO::Wrapper& dto)
{
	return{};
}
StringJsonVO::Wrapper OrganizationController::execcha(const OrganizationDetailDTO::Wrapper& dto)
{
	return{};
}
ListJsonVO<oatpp::web::server::api::ApiController::String>::Wrapper OrganizationController::execdel(const List<String>& ids)
{
	return{};
}




