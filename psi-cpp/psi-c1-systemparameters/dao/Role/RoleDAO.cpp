#include "RoleDAO.h"
#include "stdafx.h"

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
