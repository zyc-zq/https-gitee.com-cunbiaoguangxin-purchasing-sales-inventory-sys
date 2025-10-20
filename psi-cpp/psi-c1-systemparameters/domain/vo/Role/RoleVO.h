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
#ifndef _ROLEVO_H_
#define _ROLEVO_H_

#include "../../GlobalInclude.h"
#include "../../dto/Role/RoleDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class RoleListJsonVO : public oatpp::DTO
{
	DTO_INIT(RoleListJsonVO, DTO);

};

/**
 * 角色列表分页显示JsonVO，用于像一个给客户端的Json对象
*/
class RoleListPageJsonVO : public JsonVO<RoleListPageDTO::Wrapper> {
	DTO_INIT(RoleListPageJsonVO, JsonVO<RoleListPageDTO::Wrapper>);
};

/**
 * 功能权限数据显示JsonVO，用于像一个给客户端的Json对象
*/
class RoleFunctionPermissionsJsonVO : public oatpp::DTO {
	DTO_INIT(RoleFunctionPermissionsJsonVO, DTO);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_ROLEVO_H_