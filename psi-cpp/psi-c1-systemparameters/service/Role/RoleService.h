#pragma once


#ifndef _ROLE_SERVICE_
#define _ROLE_SERVICE_
#include"domain/query/Role/RoleQuery.h"
#include"domain/vo/Role/RoleVO.h"
#include "domain/dto/Role/RoleDTO.h"
#include "dao/Role/RoleDAO.h"

/**
 * 角色服务类
 */
class RoleService
{
public:

	// 保存数据
	std::string saveData(const RoleAddDTO::Wrapper& dto);
	// 更新数据
	bool updateData(const RoleListDTO::Wrapper& dto);
	// ?通过 ID 删除数据
	bool removeData(const oatpp::List<oatpp::String>& ids);
	// 根据条件查询角色列表分页数据，支持名称和描述查询
	RoleListPageDTO::Wrapper listByCondition(const RoleQuery::Wrapper& query);

	// 根据 ID 查询角色详情
	RoleDetailDTO::Wrapper getById(const oatpp::String& id);

	// 根据关键词获取角色列表
	RoleNameListDTO::Wrapper getRoleListByKeyword(const oatpp::String& keyword);
private:
	RoleDAO roleDAO;

};

#endif // !_SAMPLE_SERVICE_

