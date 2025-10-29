#include "stdafx.h"
#include "WarehouseDAO.h"
#include "WarehouseMapper.h"

//通过ID查询仓库详情数据
PtrWarehouseDO WarehouseDAO::selectWareDetailById(std::string id) 
{
	string sql = "SELECT id,name,number,frame,contacts,tel,`add`,data FROM warehouse WHERE `id` = ? ";
	return sqlSession->executeQueryOne<PtrWarehouseDO>(sql, PtrWarehouseMapper(), "%s", id);
}
