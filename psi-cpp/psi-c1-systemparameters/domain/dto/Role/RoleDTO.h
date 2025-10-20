#pragma once
/*
Copyright Zero One Star. All rights reserved.

@Author: awei
@Date: 2023/10/13 21:38:24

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
#ifndef _ROLEDTO_H_
#define _ROLEDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 用户角色列表数据传输模型
*/
class RoleListDTO : public oatpp::DTO
{
	DTO_INIT(RoleListDTO, DTO);
	// 角色ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("role.field.id"));
	// 用户角色名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("role.field.name"));

};

/**
 * 用户角色列表分页数据传输模型
*/
class RoleListPageDTO : public PageDTO<RoleListDTO::Wrapper>
{
	DTO_INIT(RoleListPageDTO, PageDTO<RoleListDTO::Wrapper>);

};

/**
 * 获取角色功能权限数据传输模型
*/
class RoleFunctionPermissionsDTO : public oatpp::DTO
{
	DTO_INIT(RoleFunctionPermissionsDTO, DTO);
	// 功能数据
	API_DTO_FIELD_DEFAULT(String, root, ZH_WORDS_GETTER("role.field.root"));
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_ROLEDTO_H_