#pragma once
#ifndef _ROLEDTO_H_
#define _ROLEDTO_H_

#include"../../GlobalInclude.h"
#include"../../query/Role/RoleQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)
// 角色数据传输对象
class RoleListDTO : public oatpp::DTO {
	DTO_INIT(RoleListDTO, DTO)
	// 角色ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("role.field.id"));
	// 角色名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("role.field.name"));
	// 角色备注
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("role.field.data"));

};
// 角色分页数据传输对象
class RoleListPageDTO :public PageDTO< RoleListDTO::Wrapper>
{
	DTO_INIT(RoleListPageDTO, PageDTO< RoleListDTO::Wrapper>)

};
// 定义一个添加角色信息的数据传输模型
class RoleAddDTO : public  RoleListDTO 
{
	DTO_INIT(RoleAddDTO, RoleListDTO);
	//后续再加。
	//
};

#include OATPP_CODEGEN_END(DTO)
#endif