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
#include "RoleController.h"




// 查询所有角色
RoleListPageJsonVO::Wrapper RoleController::executeQueryRole(const RoleQuery::Wrapper& query)
{
	return {};
}

// 获取角色功能权限数据
RoleFunctionPermissionsJsonVO::Wrapper RoleController::executeQueryRoleFunctionPermissions(const String& id)
{
	return {};
}

//RoleListPageJsonVO::Wrapper RoleController::executeQueryALL(const RoleQuery::Wrapper& query)
//{
	//return {};
//}
// 新增角色实现
RoleListPageJsonVO::Wrapper RoleController::executeAddRole(const RoleAddDTO::Wrapper& dto, const PayloadDTO& payload)
{

	return{};
}
// 删除角色
ListJsonVO<String>::Wrapper RoleController::execRemoveRole(const List<String>& ids) {

	return {};

}

// 修改角色
StringJsonVO::Wrapper RoleController::execModifyRole(const RoleAddDTO::Wrapper& dto, const PayloadDTO& payload)
{
	return {};
}


RoleListPageJsonVO::Wrapper RoleController::executeQueryALL(const RoleQuery::Wrapper& query)
{
	return {};
}
RoleDetailJsonVO::Wrapper RoleController::executeQueryDetail(const String& id)
{
	return {};
}








