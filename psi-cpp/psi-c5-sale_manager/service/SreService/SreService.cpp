#include "stdafx.h"
#include "SreService.h"

bool SreService::removeSaleReturnOrder(const std::string& id)
{
	// 参数校验
	if (id.empty()) {
		return false;
	}

	// 调用DAO层删除数据
	SrebillDAO dao;
	return dao.removeById(id);
}
