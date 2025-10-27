
#include "stdafx.h"
#include "RoleService.h"
#include "../../dao/Role/RoleDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"
#include"../../domain/dto/Role/RoleDTO.h"
#include"../../domain/VO/Role/RoleVO.h"
#include "../../../lib-mysql/include/SqlSession.h"




// 保存数据
std::string RoleService::saveData(const RoleAddDTO::Wrapper& dto)
{
	//组装 DO 数据
	RoleDO data_;
	ZO_STAR_DOMAIN_DTO_TO_DO(data_, dto, Name, name, Data, data, Root, root, Auth, auth);
	// 生成ID
	UuidFacade uf;
	data_.setId(uf.genUuid());
	// 生成 ID
	RoleDAO dao;
	return dao.insert(data_) == 1 ? data_.getId() : "";
}


// 修改数据
bool RoleService::updateData(const RoleListDTO::Wrapper& dto)
{
	// 组装 DO 数据
	RoleDO data_;
	ZO_STAR_DOMAIN_DTO_TO_DO(data_, dto, Name, name, Data, data, Root, root, Auth, auth, Id, id);
	// 执行数据修改
	RoleDAO dao;
	return dao.update(data_) == 1;
}

// 通过ID删除数据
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

// 根据条件查询角色列表分页数据，支持名称和描述查询
RoleListPageDTO::Wrapper RoleService::listByCondition(const RoleQuery::Wrapper& query)
{
    // 创建分页 DTO
    auto pageDto = RoleListPageDTO::createShared();

    // 使用 DAO 查询
    try {
        // 统计总数，使用自定义 SqlSession 执行 COUNT 查询，替代 DAO::count 方法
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

        // 查询列表
        std::list<RoleDO> list = roleDAO.selectRole(query);

        // 转换为 oatpp 列表
        auto rows = oatpp::List<RoleListDTO::Wrapper>::createShared();
        for (auto& rd : list) {
            auto dto = RoleListDTO::createShared();
            dto->id = rd.getId().empty() ? nullptr : oatpp::String(rd.getId().c_str());
            dto->name = rd.getName().empty() ? nullptr : oatpp::String(rd.getName().c_str());
            dto->data = rd.getData().empty() ? nullptr : oatpp::String(rd.getData().c_str());
            rows->push_back(dto);
        }

        // 设置分页 DTO
        pageDto->pageIndex = query->pageIndex;
        pageDto->pageSize = query->pageSize;
        pageDto->total = (v_int64)total;
        // 计算总页数
        pageDto->pages = (v_int64)((total + query->pageSize - 1) / query->pageSize);
        pageDto->rows = rows;

        return pageDto;
    }
    catch (const std::exception& e) {
        // 发生异常时返回空指针
        return nullptr;
    }
}

// 根据 ID 查询角色详情
RoleDetailDTO::Wrapper RoleService::getById(const oatpp::String& id)
{
    if (!id || id->empty()) return nullptr;

    try {
        // 查询 DAO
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


// 根据关键词获取角色列表
RoleNameListDTO::Wrapper RoleService::getRoleListByKeyword(const oatpp::String& keyword)
{
    try {
        // 获取数据 DAO
        std::string keywordStr = keyword ? std::string(keyword->c_str()) : "";
        std::list<RoleDO> roleList = roleDAO.selectByKeyword(keywordStr);

        // 构建 RoleNameListDTO
        auto roleNameListDto = RoleNameListDTO::createShared();
        auto roleNameNodes = oatpp::List<RoleNameListNodeDTO::Wrapper>::createShared();

        // 转换 DO 到 DTO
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