#pragma once
#pragma once

#ifndef _ROLE_DAO_
#define _ROLE_DAO_
#include "BaseDAO.h"
#include "../../domain/do/Role/RoleDO.h"
#include "../../domain/query/Role/RoleQuery.h"

/**
 * 示例表数据库操作实现
 */
class RoleDAO : public BaseDAO
{
private:
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    SampleDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const SampleQuery::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据SampleQuery对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const RoleQuery::Wrapper& query, SqlParams& params);
public:
	// 统计数据条数
	uint64_t count(const RoleQuery::Wrapper& query);
	// 分页查询数据
	std::list<RoleDO> selectWithPage(const RoleQuery::Wrapper& query);
	// 通过姓名查询数据
	std::list<RoleDO> selectByName(const string& name);
	// 通过ID查询数据
	PtrRoleDO selectById(std::string id);
	// 分页查询角色列表（根据名称和备注过滤）
	std::list<RoleDO> selectRole(const RoleQuery::Wrapper& query);
	// 根据ID查询角色详情
	PtrRoleDO selectByIdtwo(std::string id);
};
#endif // !_SAMPLE_DAO_
