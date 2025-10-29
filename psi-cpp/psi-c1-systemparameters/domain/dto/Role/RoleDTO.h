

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
 * 权限操作项数据传输模型
*/
class PermissionOperationDTO : public oatpp::DTO
{
    DTO_INIT(PermissionOperationDTO, DTO);
    // 操作项列表
    API_DTO_FIELD_DEFAULT(List<String>, operations, ZH_WORDS_GETTER("role.field.operations"));
    // 是否选中
    API_DTO_FIELD_DEFAULT(Boolean, checked, ZH_WORDS_GETTER("role.field.checked"));
};

/**
 * 权限树节点数据传输模型
*/
class PermissionTreeNodeDTO : public oatpp::DTO
{
    DTO_INIT(PermissionTreeNodeDTO, DTO);
    // 节点ID
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("role.field.id"));
    // 节点名称
    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("role.field.name"));
    // 节点类型
    API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("role.field.type"));
    // 操作项列表
    API_DTO_FIELD_DEFAULT(List<String>, operations, ZH_WORDS_GETTER("role.field.operations"));
    // 是否选中
    API_DTO_FIELD_DEFAULT(Boolean, checked, ZH_WORDS_GETTER("role.field.checked"));
    // 子节点
    API_DTO_FIELD_DEFAULT(List<PermissionTreeNodeDTO::Wrapper>, children, ZH_WORDS_GETTER("role.field.children"));
};

/**
 * 获取角色功能权限数据传输模型
*/
class RoleFunctionPermissionsDTO : public oatpp::DTO
{
    DTO_INIT(RoleFunctionPermissionsDTO, DTO);
    // 权限树
    API_DTO_FIELD_DEFAULT(List<PermissionTreeNodeDTO::Wrapper>, permissionTree, ZH_WORDS_GETTER("role.field.permissionTree"));
};

/**伞 一定要保留这个
 * 获取角色名称列表（条件）节点的数据传输模型，返回时要用
 */
class RoleNameListNodeDTO : public oatpp::DTO
{
    DTO_INIT(RoleNameListNodeDTO, DTO);
    // 角色ID
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("role.field.id"));
    // 角色名称
    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("role.field.name"));
};
/**伞 一定要保留这个
 * 获取角色名称列表（条件）的数据传输模型，返回时要用
 */
class RoleNameListDTO :public oatpp::DTO
{
    DTO_INIT(RoleNameListDTO, DTO)
    API_DTO_FIELD_DEFAULT(List<RoleNameListNodeDTO::Wrapper>, roleNameList, ZH_WORDS_GETTER("role.field.roleNameList"));
};

// 删除成功结果DTO
class DeleteResultDTO : public oatpp::DTO {
    DTO_INIT(DeleteResultDTO, DTO);

    // 删除的ID
    DTO_FIELD(String, deletedId, "deletedId");

    // 删除的名称
    DTO_FIELD(String, deletedName, "deletedName");
};
#include OATPP_CODEGEN_END(DTO)
#endif