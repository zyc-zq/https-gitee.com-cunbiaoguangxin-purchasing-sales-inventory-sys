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
#include "../../service/Role/RoleService.h"


//增加角色
StringJsonVO::Wrapper RoleController::executeAddRole(const RoleAddDTO::Wrapper& dto, const PayloadDTO& payload)
{   
	auto jvo = StringJsonVO::createShared();

	//参数校验
	if (!dto->name || !dto->data || !dto->root || !dto->auth) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	if (dto->name->empty() || dto->data->empty() || dto->root->empty() || dto->auth->empty()) {

		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	RoleService  service;
	// 执行数据新增
	dto->setPayload(&payload);
	std::string id = service.saveData(dto);
	if (id != "") {
		jvo->success(id);
	}
	else
	{
		jvo->fail("");
	}
	//响应结果
	return jvo;

}

//删除角色
ListJsonVO<String>::Wrapper RoleController::execRemoveRole(const List<String>& ids)
{
	// 定义返回数据对象
	auto jvo = ListJsonVO<String>::createShared();
	// 参数校验
	if (ids->empty())
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	RoleService service;
	// 执行数据删除
	if (service.removeData(ids)) {
		jvo->success(ids);
	}
	else
	{
		jvo->fail(nullptr);
	}
	// 响应结果
	return jvo;
}

//修改角色
StringJsonVO::Wrapper RoleController::execModifyRole(const RoleListDTO::Wrapper& dto, const PayloadDTO& payload)
{
	// 定义返回数据对象
	auto jvo = StringJsonVO::createShared();
	// 参数校验
	if (!dto->id)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	RoleService service;
	// 执行数据修改
	dto->setPayload(&payload);
	if (service.updateData(dto)) {
		jvo->success(dto->id);
	}
	else
	{
		jvo->fail(dto->id);
	}
	// 响应结果
	return jvo;
}

// 获取角色列表
RoleNameListJsonVO::Wrapper RoleController::execGetRoleList(const RoleListQuery::Wrapper& query)
{
	return {};
}

// 获取角色功能权限数据
RoleFunctionPermissionsJsonVO::Wrapper RoleController::execGetRolePermission(const String& id)
{
	return {};
}