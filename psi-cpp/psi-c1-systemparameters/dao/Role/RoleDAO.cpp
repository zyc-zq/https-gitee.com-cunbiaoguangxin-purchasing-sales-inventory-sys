#include "RoleDAO.h"
#include "stdafx.h"
#include "RoleMapper.h"
#include "../../../lib-mysql/include/SqlSession.h"

inline std::string RoleDAO::queryConditionBuilder(const RoleQuery::Wrapper& query, SqlParams& params)
{
	return std::string();
}

std::list<RoleDO> RoleDAO::selectWithPage(const RoleQuery::Wrapper& query)
{
	return std::list<RoleDO>();
}

std::list<RoleDO> RoleDAO::selectByName(const string& name)
{
	return std::list<RoleDO>();
}

PtrRoleDO RoleDAO::selectById(std::string id)
{
	return PtrRoleDO();
}
// 分页查询角色列表，支持名称和描述查询
std::list<RoleDO> RoleDAO::selectRole(const RoleQuery::Wrapper& query)
{
    std::ostringstream sql;
    sql << "SELECT id, name, data, root, auth FROM role WHERE 1=1";

    SqlParams params;

    // 添加查询条件 - 按名称模糊查询
    if (query->name) {
        sql << " AND name LIKE ?";
        SQLPARAMS_PUSH(params, "s", std::string, "%" + *query->name + "%");
    }

    // 添加查询条件 - 按数据描述查询
    if (query->data) {
        sql << " AND data LIKE ?";
        SQLPARAMS_PUSH(params, "s", std::string, "%" + *query->data + "%");
    }

    // 添加分页
    sql << " LIMIT ? OFFSET ?";
    SQLPARAMS_PUSH(params, "ull", uint64_t, query->pageSize);
    SQLPARAMS_PUSH(params, "ull", uint64_t, (query->pageIndex - 1) * query->pageSize);

    // 使用 Mapper 和 SqlParams 执行查询
    RoleMapper mapper;
    return sqlSession->executeQuery<RoleDO, RoleMapper>(sql.str(), mapper, params);
}


// 根据 ID 查询角色
PtrRoleDO RoleDAO::selectByIdtwo(std::string id)
{
    std::ostringstream sql;
    sql << "SELECT id, name, data, root, auth FROM role WHERE id = ?";

    // 使用参数化查询
    RoleMapper mapper;
    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, id);

    // 调用 executeQueryOne 获取 RoleDO 对象
    RoleDO result = sqlSession->executeQueryOne<RoleDO, RoleMapper>(sql.str(), mapper, params);

    if (!result.getId().empty()) {
        return std::make_shared<RoleDO>(std::move(result));
    }

    return nullptr;
}

// 根据 keyword 查询角色列表
std::list<RoleDO> RoleDAO::selectByKeyword(const string& keyword)
{
    std::ostringstream sql;
    sql << "SELECT id, name, data, root, auth FROM role";
    
    SqlParams params;
    
    // 判断 keyword 是否为空，添加查询条件
    if (!keyword.empty()) {
        sql << " WHERE name LIKE ?";
        SQLPARAMS_PUSH(params, "s", std::string, "%" + keyword + "%");
    }
    
    // 使用 Mapper 执行查询
    RoleMapper mapper;
    return sqlSession->executeQuery<RoleDO, RoleMapper>(sql.str(), mapper, params);
}
