#pragma once


#ifndef _ROLE_SERVICE_
#define _ROLE_SERVICE_
#include"domain/query/Role/RoleQuery.h"
#include"domain/vo/Role/RoleVO.h"
#include "domain/dto/Role/RoleDTO.h"

/**
 * 角色服务层
 */
class RoleService
{
public:

	// 保存数据
	std::string saveData(const RoleAddDTO::Wrapper& dto);
	// 修改数据
	bool updateData(const RoleListDTO::Wrapper& dto);
	// 通过ID删除数据
	bool removeData(const oatpp::List<oatpp::String>& ids);

};

#endif // !_SAMPLE_SERVICE_

