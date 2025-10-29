#ifndef _WAREHOUSE_DAO_
#define _WAREHOUSE_DAO_
#include "BaseDAO.h"
#include "domain/do/WarehouseDO.h"

class WarehouseDAO : public BaseDAO
{

public:
	//通过ID查询仓库详情数据
	PtrWarehouseDO selectWareDetailById(std::string id);
	//新增仓库——调用基类BaseDO的Insert
	

};






#endif