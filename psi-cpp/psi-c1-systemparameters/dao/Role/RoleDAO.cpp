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
    std::ostringstream sql;
    sql << "SELECT id, name, data, root, auth FROM role WHERE name = ?";

    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, name);

    RoleMapper mapper;
    return sqlSession->executeQuery<RoleDO, RoleMapper>(sql.str(), mapper, params);
}

PtrRoleDO RoleDAO::selectById(std::string id)
{
	// 参数验证
	if (id.empty()) return nullptr;

	try {
		std::ostringstream sql;
		sql << "SELECT id, name, data, root, auth FROM role WHERE id = ?";

		// 创建Mapper对象和参数
		RoleMapper mapper;
		SqlParams params;
		SQLPARAMS_PUSH(params, "s", std::string, id);

		// 执行查询获取单个角色对象
		RoleDO result = sqlSession->executeQueryOne<RoleDO, RoleMapper>(sql.str(), mapper, params);

		// 检查查询结果是否有效
		if (!result.getId().empty()) {
			return std::make_shared<RoleDO>(std::move(result));
		}
	}
	catch (const std::exception& e) {
		// 捕获异常，避免程序崩溃
		return nullptr;
	}

	return nullptr;
}
// ??????????б??????????????????
std::list<RoleDO> RoleDAO::selectRole(const RoleQuery::Wrapper& query)
{
    std::ostringstream sql;
    sql << "SELECT id, name, data, root, auth FROM role WHERE 1=1";

    SqlParams params;

    // ?????????? - ????????????
    if (query->name) {
        sql << " AND name LIKE ?";
        SQLPARAMS_PUSH(params, "s", std::string, "%" + *query->name + "%");
    }

    // ?????????? - ?????????????
    if (query->data) {
        sql << " AND data LIKE ?";
        SQLPARAMS_PUSH(params, "s", std::string, "%" + *query->data + "%");
    }

    // ??????
    sql << " LIMIT ? OFFSET ?";
    SQLPARAMS_PUSH(params, "ull", uint64_t, query->pageSize);
    SQLPARAMS_PUSH(params, "ull", uint64_t, (query->pageIndex - 1) * query->pageSize);

    // ??? Mapper ?? SqlParams ??в??
    RoleMapper mapper;
    return sqlSession->executeQuery<RoleDO, RoleMapper>(sql.str(), mapper, params);
}


// ???? ID ??????
PtrRoleDO RoleDAO::selectByIdtwo(std::string id)
{
    std::ostringstream sql;
    sql << "SELECT id, name, data, root, auth FROM role WHERE id = ?";

    // ??ò????????
    RoleMapper mapper;
    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, id);

    // ???? executeQueryOne ??? RoleDO ????
    RoleDO result = sqlSession->executeQueryOne<RoleDO, RoleMapper>(sql.str(), mapper, params);

    if (!result.getId().empty()) {
        return std::make_shared<RoleDO>(std::move(result));
    }

    return nullptr;
}

// ???? keyword ???????б?
std::list<RoleDO> RoleDAO::selectByKeyword(const string& keyword)
{
    std::ostringstream sql;
    sql << "SELECT id, name, data, root, auth FROM role";
    
    SqlParams params;
    
    // ?ж? keyword ?????????????????
    if (!keyword.empty()) {
        sql << " WHERE name LIKE ?";
        SQLPARAMS_PUSH(params, "s", std::string, "%" + keyword + "%");
    }
    
    // ??? Mapper ??в??
    RoleMapper mapper;
    return sqlSession->executeQuery<RoleDO, RoleMapper>(sql.str(), mapper, params);
}

// 根据 mid 查询子功能权限列表
std::list<Func_permDo> RoleDAO::selectRoleFunctionPermissionsByMid(const string& mid)
{
    std::ostringstream sql;
    sql << "SELECT id, name, is_enable FROM func_perm";
    SqlParams params;
    if (!mid.empty()) {
        sql << " WHERE mid = ?";
        SQLPARAMS_PUSH(params, "s", std::string, mid);
    }
    
    return std::list<Func_permDo>();
}
