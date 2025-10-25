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
#include "domain/dto/Role/RoleDTO.h"
using namespace oatpp;

#include OATPP_CODEGEN_BEGIN(ApiController)
#define API_TAG ZH_WORDS_GETTER("role.tag")

class RoleController : public oatpp::web::server::api::ApiController
{
    // 定义控制器访问入口
    API_ACCESS_DECLARE(RoleController);
public:
    // 定义查询所有角色信息接口描述
    //API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("role.query-all.summary"), queryAllRole, RoleQuery, RoleListPageJsonVO::Wrapper, API_TAG);
    //API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/roles", queryAllRole, RoleQuery, executeQueryALL(query));
    

   // 定义新增角色信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("role.add-role.summary"), addRole, StringJsonVO::Wrapper, API_TAG);
	// 定义新增角色信息接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/role/add-role", addRole, BODY_DTO(RoleAddDTO::Wrapper, dto), executeAddRole(dto, authObject->getPayload()));


	//定义删除角色接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("role.delete.summary"), removeRole, ListJsonVO<String>::Wrapper, API_TAG);
	//定义删除角色接口处理
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/role/delete-role", removeRole, BODY_DTO(List<String>, ids), execRemoveRole(ids));


	//定义修改接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("role.put.summary"), modifyRole, StringJsonVO::Wrapper, API_TAG);
	//定义修改接口处理
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/role/modify-role", modifyRole, BODY_DTO(RoleListDTO::Wrapper, dto), execModifyRole(dto, authObject->getPayload()));



	// 定义查询所有角色接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("role.query-role.summary"), queryRole, RoleQuery, RoleListPageJsonVO::Wrapper, API_TAG);
	// 定义查询所有角色接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/role/query-role", queryRole, RoleQuery, executeQueryRole(query));



	// 定义获取角色功能权限数据接口描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("role.get-function-permissions.summary"), 
		queryRoleFunctionPermissions,
		RoleFunctionPermissionsJsonVO::Wrapper, 
		API_TAG,
		API_DEF_ADD_QUERY_PARAMS(
			String, 
			"id",
			ZH_WORDS_GETTER("role.field.id"), 
			"ae65c714d48d4f34b52479f5482c0edd", 
			true);
	);
	// 定义获取角色功能权限数据接口端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_GET, 
		"/role/get-function-permissions", 
		queryRoleFunctionPermissions, 
		QUERY(String, id), 
		executeQueryRoleFunctionPermissions(id)
	);

	//角色分页查询接口
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("role.query-all.summary"), queryAllRole, RoleQuery, RoleListPageJsonVO::Wrapper, API_TAG);
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/role/query-all", queryAllRole, RoleQuery, executeQueryALL(query));
	//角色详情查询接口
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("role.query-detail.summary"),
		queryById,
		RoleDetailJsonVO::Wrapper,
		API_TAG,
	//	API_DEF_ADD_QUERY_PARAMS(String, "name", ZH_WORDS_GETTER("role.field.name"), "psi.lisi", true);
	// API_DEF_ADD_QUERY_PARAMS(String, "data", ZH_WORDS_GETTER("role.field.data"), "psi.wu", true);
	API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("role.field.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
		);
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/role/query-by-id", queryById, QUERY(String, id), executeQueryDetail(id)
	);
private:
	//查询角色
	RoleListPageJsonVO::Wrapper executeQueryALL(const RoleQuery::Wrapper& query);
	//查询角色详情
	RoleDetailJsonVO::Wrapper executeQueryDetail(const String& id);

	// 定义接口执行函数
	RoleListPageJsonVO::Wrapper executeQueryRole(const RoleQuery::Wrapper& query);

	RoleFunctionPermissionsJsonVO::Wrapper executeQueryRoleFunctionPermissions(const String& id);

	//RoleListPageJsonVO::Wrapper executeQueryALL(const RoleQuery::Wrapper& query);


// 新增角色
	RoleListPageJsonVO::Wrapper executeAddRole(const RoleAddDTO::Wrapper& dto, const PayloadDTO& payload);

	//删除角色
	ListJsonVO<String>::Wrapper execRemoveRole(const List<String>& ids);

	//修改角色
	StringJsonVO::Wrapper execModifyRole(const RoleAddDTO::Wrapper& dto, const PayloadDTO& payload);

};


#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_ROLECONTROLLER_H_