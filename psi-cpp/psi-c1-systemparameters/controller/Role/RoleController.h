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
    // ????????????????
    API_ACCESS_DECLARE(RoleController);
public:
   // ?????????????????????
    API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("role.add-role.summary"), addRole, StringJsonVO::Wrapper, API_TAG);
    // ???????????????????
    API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/role/add-role", addRole, BODY_DTO(RoleAddDTO::Wrapper, dto), executeAddRole(dto, authObject->getPayload()));

    //?????????????????
    API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("role.delete.summary"), removeRole, ListJsonVO<String>::Wrapper, API_TAG);
    //????????????????
    API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/role/delete-role", removeRole, BODY_DTO(List<String>, ids), execRemoveRole(ids));

    //?????????????
    API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("role.put.summary"), modifyRole, StringJsonVO::Wrapper, API_TAG);
    //????????????
    API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/role/modify-role", modifyRole, BODY_DTO(RoleListDTO::Wrapper, dto), execModifyRole(dto, authObject->getPayload()));
    
    //????????????
    API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("role.query-all.summary"), queryAllRole, RoleQuery, RoleListPageJsonVO::Wrapper, API_TAG);
    API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/roles", queryAllRole, RoleQuery, executeQueryALL(query));
    //????????????
    API_DEF_ENDPOINT_INFO_AUTH(
        ZH_WORDS_GETTER("role.query-detail.summary"),
        queryOneRole,
        RoleDetailJsonVO::Wrapper,
        API_TAG,
        //API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("role.field.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
    );
    API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/roles/{id}", queryOneRole, PATH(String, id), executeQueryDetail(id)
    );

    // ??????????งา????????
    API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("role.list.summary"), getRoleList, RoleListQuery, RoleNameListJsonVO::Wrapper, API_TAG);
    // ??????????งา???????
    API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/role/list", getRoleList, RoleListQuery, execGetRoleList(query));
    
    // ??????????????????????????
    API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("role.permission.summary"), getRolePermission, RoleFunctionPermissionsJsonVO::Wrapper, API_TAG,
        API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("role.field.id"), "", false);
    );
    // ?????????????????????????
    API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/role/permission", getRolePermission, QUERY(String, id), execGetRolePermission(id));
private: // ????????งÜ???

    
    // ???????
    StringJsonVO::Wrapper executeAddRole(const RoleAddDTO::Wrapper& dto, const PayloadDTO& payload);

    //??????
    ListJsonVO<DeleteResultDTO::Wrapper>::Wrapper RoleController::execRemoveRole(const List<String>& ids);

    
    //?????
    StringJsonVO::Wrapper execModifyRole(const RoleListDTO::Wrapper& dto, const PayloadDTO& payload);

    //??????
    RoleListPageJsonVO::Wrapper executeQueryALL(const RoleQuery::Wrapper& query);
    //??????????
    RoleDetailJsonVO::Wrapper executeQueryDetail(const String& id);

    // ???????งา?
    RoleNameListJsonVO::Wrapper execGetRoleList(const RoleListQuery::Wrapper& query);

    // ?????????????????
    RoleFunctionPermissionsJsonVO::Wrapper execGetRolePermission(const String& id);
};
#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_ROLECONTROLLER_H_