
#include "stdafx.h"
#include "RoleService.h"
#include "../../dao/Role/RoleDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"
#include"../../domain/dto/Role/RoleDTO.h"
#include"../../domain/vo/Role/RoleVO.h"
#include "../../../lib-mysql/include/SqlSession.h"




// ????????
std::string RoleService::saveData(const RoleAddDTO::Wrapper& dto)
{
	//??? DO ????
	RoleDO data_;
	ZO_STAR_DOMAIN_DTO_TO_DO(data_, dto, Name, name, Data, data, Root, root, Auth, auth);
	// ????ID
	UuidFacade uf;
	data_.setId(uf.genUuid());
	// ???? ID
	RoleDAO dao;
	return dao.insert(data_) == 1 ? data_.getId() : "";
}


// ???????
bool RoleService::updateData(const RoleListDTO::Wrapper& dto)
{
	// ??? DO ????
	RoleDO data_;
	ZO_STAR_DOMAIN_DTO_TO_DO(data_, dto, Name, name, Data, data, Root, root, Auth, auth, Id, id);
	// ??????????
	RoleDAO dao;
	return dao.update(data_) == 1;
}

// ???ID???????
bool RoleService::removeData(const oatpp::List<oatpp::String>& ids)
{
	RoleDAO dao;
	std::list<std::string> datas;
	for (auto one : *ids.get())
		datas.emplace_back(one.getValue({}));
	int rows = dao.deleteByIds<RoleDO>(datas);
	if (rows == ids->size())
		return true;
	return false;
}
// 检查角色名称是否已存在
bool RoleService::isRoleNameExists(const oatpp::String& name)
{
    if (!name || name->empty()) return false;

    RoleDAO dao;
    auto roles = dao.selectByName(std::string(name->c_str()));
    return !roles.empty();
}

// 检查角色ID是否已存在
bool RoleService::isRoleIDExists(const oatpp::String& id)
{
    if (!id || id->empty()) return false;

    try {
        // 直接调用已有的selectByIdtwo方法检查角色是否存在
        auto role = roleDAO.selectByIdtwo(std::string(id->c_str()));
        return role != nullptr;
    } catch (const std::exception& e) {
        // 异常情况下返回false
        return false;
    }
}
// ???????????????б????????????????????????
RoleListPageDTO::Wrapper RoleService::listByCondition(const RoleQuery::Wrapper& query)
{
    // ??????? DTO
    auto pageDto = RoleListPageDTO::createShared();

    // ??? DAO ???
    try {
        // ????????????????? SqlSession ??? COUNT ???????? DAO::count ????
        std::ostringstream countSql;
        countSql << "SELECT COUNT(*) as total_count FROM role WHERE 1=1";
        SqlParams countParams;
        if (query->name) {
            countSql << " AND name LIKE ?";
            SQLPARAMS_PUSH(countParams, "s", std::string, "%" + *query->name + "%");
        }
        if (query->data) {
            countSql << " AND data LIKE ?";
            SQLPARAMS_PUSH(countParams, "s", std::string, "%" + *query->data + "%");
        }
        SqlSession sqlSession;
        uint64_t total = sqlSession.executeQueryNumerical(countSql.str(), countParams);

        // ????б?
        std::list<RoleDO> list = roleDAO.selectRole(query);

        // ???? oatpp ?б?
        auto rows = oatpp::List<RoleListDTO::Wrapper>::createShared();
        for (auto& rd : list) {
            auto dto = RoleListDTO::createShared();
            dto->id = rd.getId().empty() ? nullptr : oatpp::String(rd.getId().c_str());
            dto->name = rd.getName().empty() ? nullptr : oatpp::String(rd.getName().c_str());
            dto->data = rd.getData().empty() ? nullptr : oatpp::String(rd.getData().c_str());
            rows->push_back(dto);
        }

        // ???÷?? DTO
        pageDto->pageIndex = query->pageIndex;
        pageDto->pageSize = query->pageSize;
        pageDto->total = (v_int64)total;
        // ?????????
        pageDto->pages = (v_int64)((total + query->pageSize - 1) / query->pageSize);
        pageDto->rows = rows;

        return pageDto;
    }
    catch (const std::exception& e) {
        // ???????????????
        return nullptr;
    }
}

// ???? ID ??????????
RoleDetailDTO::Wrapper RoleService::getById(const oatpp::String& id)
{
    if (!id || id->empty()) return nullptr;

    try {
        // ??? DAO
        auto role = roleDAO.selectByIdtwo(std::string(id->c_str()));
        if (!role) return nullptr;

        auto dto = RoleDetailDTO::createShared();
        dto->id = role->getId().empty() ? nullptr : oatpp::String(role->getId().c_str());
        dto->name = role->getName().empty() ? nullptr : oatpp::String(role->getName().c_str());
        dto->data = role->getData().empty() ? nullptr : oatpp::String(role->getData().c_str());
        dto->root = role->getRoot().empty() ? nullptr : oatpp::String(role->getRoot().c_str());
        dto->auth = role->getAuth().empty() ? nullptr : oatpp::String(role->getAuth().c_str());

        return dto;
    }
    catch (const std::exception& e) {
        return nullptr;
    }
}


// ??????????????б?
RoleNameListDTO::Wrapper RoleService::getRoleListByKeyword(const oatpp::String& keyword)
{
    try {
        // ??????? DAO
        std::string keywordStr = keyword ? std::string(keyword->c_str()) : "";
        std::list<RoleDO> roleList = roleDAO.selectByKeyword(keywordStr);

        // ???? RoleNameListDTO
        auto roleNameListDto = RoleNameListDTO::createShared();
        auto roleNameNodes = oatpp::List<RoleNameListNodeDTO::Wrapper>::createShared();

        // ??? DO ?? DTO
        for (const auto& role : roleList) {
            auto node = RoleNameListNodeDTO::createShared();
            node->id = role.getId().empty() ? nullptr : oatpp::String(role.getId().c_str());
            node->name = role.getName().empty() ? nullptr : oatpp::String(role.getName().c_str());
            roleNameNodes->push_back(node);
        }

        roleNameListDto->roleNameList = roleNameNodes;
        return roleNameListDto;
    }
    catch (const std::exception& e) {
        return nullptr;
    }
}

// 返回可用的权限
RoleFunctionPermissionseDTO::Wrapper RoleService::getRoleFunctionPermissions()
{
    try { 

        

    }
    catch (const std::exception& e) {
        return nullptr;
    }

    return RoleFunctionPermissionseDTO::Wrapper();
}
}
// 检查角色是否关联用户
uint64_t RoleService::checkRoleUserRelation(const oatpp::String& roleId)
{
    if (!roleId || roleId->empty()) return 0;

    try {
        // 先检查角色是否存在
        auto role = roleDAO.selectByIdtwo(std::string(roleId->c_str()));
        if (!role) return 0;

        // 如果角色存在，查询关联用户数量
        return roleDAO.countUsersByRoleId(std::string(roleId->c_str()));
    }
    catch (const std::exception& e) {
        return 0;
    }
}