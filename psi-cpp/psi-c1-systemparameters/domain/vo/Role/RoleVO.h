#pragma once
#ifndef _ROLEVO_H_
#define _ROLEVO_H_
#include"../../GlobalInclude.h"
#include"../../dto/Role/RoleDTO.h"
#include OATPP_CODEGEN_BEGIN(DTO)
//角色列表分页数据json，用于接口返回值
class RoleListPageJsonVO : public JsonVO<RoleListPageDTO::Wrapper>
{
	DTO_INIT(RoleListPageJsonVO, JsonVO<RoleListPageDTO::Wrapper>)
};
//角色详情数据json，用于接口返回值
class RoleDetailJsonVO : public JsonVO<RoleDetailDTO::Wrapper>
{
	DTO_INIT(RoleDetailJsonVO, JsonVO<RoleDetailDTO::Wrapper>)
};
#include OATPP_CODEGEN_END(DTO)
#endif // !_ROLEVO
