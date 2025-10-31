#pragma once

#ifndef _ROLE_MAPPER_
#define _ROLE_MAPPER_

#include "Mapper.h"
#include "../../domain/do/Role/RoleDO.h"

/**
 * 角色表字段匹配映射器
 */
class RoleMapper : public Mapper<RoleDO>
{
public:
	RoleDO mapper(ResultSet* resultSet) const override
	{
		RoleDO data;
		data.setId(resultSet->getString(1));
		data.setName(resultSet->getString(2));
		data.setData(resultSet->getString(3));
		data.setRoot(resultSet->getString(4));
		data.setAuth(resultSet->getString(5));
		return data;
	}
};
/**
 *  角色表字段匹配映射器
 */
class PtrRoleMapper : public Mapper<PtrRoleDO>
{
public:
	PtrRoleDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<RoleDO>();
		data->setId(resultSet->getString(1));
		data->setName(resultSet->getString(2));
		data->setData(resultSet->getString(3));
		data->setRoot(resultSet->getString(4));
		data->setAuth(resultSet->getString(5)); 
		return data;
	}
};
/**
 * 简化版 mapper，仅映射 id, name, data（三列）
 * 用于只返回三列的分页/列表查询，避免列索引越界或多余读取
 */
class RoleSimpleMapper : public Mapper<RoleDO>
{
public:
	RoleDO mapper(ResultSet* resultSet) const override
	{
		RoleDO data;
		data.setId(resultSet->getString(1));
		data.setName(resultSet->getString(2));
		data.setData(resultSet->getString(3));
		// 对于简化查询，root/auth 置空
		data.setRoot(std::string());
		data.setAuth(std::string());
		return data;
	}
};

/**
 * 简化版 mapper 返回 shared_ptr<RoleDO>
 */
class PtrRoleSimpleMapper : public Mapper<PtrRoleDO>
{
public:
	PtrRoleDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<RoleDO>();
		data->setId(resultSet->getString(1));
		data->setName(resultSet->getString(2));
		data->setData(resultSet->getString(3));
		data->setRoot(std::string());
		data->setAuth(std::string());
		return data;
	}
};

#endif // !_SAMPLE_MAPPER_