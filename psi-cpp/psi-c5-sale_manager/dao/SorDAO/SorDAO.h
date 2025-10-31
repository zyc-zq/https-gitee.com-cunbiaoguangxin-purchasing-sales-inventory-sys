#ifndef _SOR_DAO_
#define _SOR_DAO_

#include "BaseDAO.h"
#include "domain/do/SorDO.h"  // 数据库
#include "SorMapper.h"  // 映射
#include "domain/query/SaleOrderListQuery.h" // 查询参数

class SorDAO : public BaseDAO {
public:
	bool deleteById(const std::string& id);
	bool approveById(const std::string& id);
	bool unapproveById(const std::string& id);
	bool isOrderApproved(const std::string& id);  // 检查是否已审核
};

#endif