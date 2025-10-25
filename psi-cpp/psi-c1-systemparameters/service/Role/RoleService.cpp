
#include "stdafx.h"
#include "RoleService.h"
#include "../../dao/Role/RoleDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"



// 保存数据
std::string RoleService::saveData(const RoleAddDTO::Wrapper& dto)
{
	//组装DO数据
	RoleDO data_;
	ZO_STAR_DOMAIN_DTO_TO_DO(data_, dto, Name, name, Data, data, Root, root, Auth, auth);
	// 生成ID
	UuidFacade uf;
	data_.setId(uf.genUuid());
	// 执行数据添加
	RoleDAO dao;
	return dao.insert(data_) == 1 ? data_.getId() : "";
}


// 修改数据
bool RoleService::updateData(const RoleListDTO::Wrapper& dto)
{
	// 组装DO数据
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
