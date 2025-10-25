
#include "stdafx.h"
#include "RoleService.h"
#include "../../dao/Role/RoleDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"



// ä¿å­˜æ•°æ®
std::string RoleService::saveData(const RoleAddDTO::Wrapper& dto)
{
	//ç»„è?…DOæ•°æ®
	RoleDO data_;
	ZO_STAR_DOMAIN_DTO_TO_DO(data_, dto, Name, name, Data, data, Root, root, Auth, auth);
	// ç”ŸæˆID
	UuidFacade uf;
	data_.setId(uf.genUuid());
	// æ‰§è?Œæ•°æ?æ·»åŠ 
	RoleDAO dao;
	return dao.insert(data_) == 1 ? data_.getId() : "";
}


// ä¿?æ”¹æ•°æ?
bool RoleService::updateData(const RoleListDTO::Wrapper& dto)
{
	// ç»„è?…DOæ•°æ®
	RoleDO data_;
	ZO_STAR_DOMAIN_DTO_TO_DO(data_, dto, Name, name, Data, data, Root, root, Auth, auth, Id, id);
	// æ‰§è?Œæ•°æ?ä¿?æ”?
	RoleDAO dao;
	return dao.update(data_) == 1;
}

// é€šè¿‡IDåˆ é™¤æ•°æ®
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
