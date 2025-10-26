#pragma once

#ifndef _ROLE_MAPPER_
#define _ROLE_MAPPER_

#include "Mapper.h"
#include "../../domain/do/Role/RoleDO.h"

/**
 * ʾ�����ֶ�ƥ��ӳ��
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
 * ʾ�����ֶ�ƥ��ӳ��-��������ָ�����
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

#endif // !_SAMPLE_MAPPER_