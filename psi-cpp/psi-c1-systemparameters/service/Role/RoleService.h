#pragma once


#ifndef _ROLE_SERVICE_
#define _ROLE_SERVICE_
#include"domain/query/Role/RoleQuery.h"
#include"domain/vo/Role/RoleVO.h"
#include "domain/dto/Role/RoleDTO.h"
#include "dao/Role/RoleDAO.h"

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
	// 根据条件查询角色（分页，根据名称和备注过滤）
	RoleListPageDTO::Wrapper listByCondition(const RoleQuery::Wrapper& query);

	// 根据ID查询角色详情
	RoleDetailDTO::Wrapper getById(const oatpp::String& id);
private:
	RoleDAO roleDAO;

};

#endif // !_SAMPLE_SERVICE_

