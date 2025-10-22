

#pragma once
#ifndef _ROLEDTO_H_
#define _ROLEDTO_H_

#include"../../GlobalInclude.h"
#include"../../query/Role/RoleQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)

#include OATPP_CODEGEN_BEGIN(DTO)

// 定义一个添加角色信息的数据传输模型
class RoleAddDTO : public  oatpp::DTO
{
    DTO_INIT(RoleAddDTO, DTO);

    // 角色名称
    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("role.field.name"));
    // 角色备注
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("role.field.data"));
    //角色功能权限
    API_DTO_FIELD_DEFAULT(String, root, ZH_WORDS_GETTER("role.field.root"));
    //角色数据权限
    API_DTO_FIELD_DEFAULT(String, auth, ZH_WORDS_GETTER("role.field.auth"));

    //关联一个PayloadDTO负载数据对象
    CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);

};


// 角色数据传输对象
class RoleListDTO : public RoleAddDTO {
    DTO_INIT(RoleListDTO, RoleAddDTO)
        // 角色ID
        API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("common.field.id"));

};
// 角色分页数据传输对象
class RoleListPageDTO :public PageDTO<RoleListDTO::Wrapper>
{
    DTO_INIT(RoleListPageDTO, PageDTO<RoleListDTO::Wrapper>)

};

//角色详情
class RoleDetailDTO : public RoleAddDTO {
    DTO_INIT(RoleDetailDTO, RoleAddDTO)
        // 角色ID
        API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("common.field.id"));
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
#endif