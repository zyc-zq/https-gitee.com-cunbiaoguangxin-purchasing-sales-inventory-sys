#ifndef _SOR_DAO_
#define _SOR_DAO_

#include "BaseDAO.h"
#include "domain/do/SorDO.h"  // 数据库
#include "SorMapper.h"  // 映射
#include "domain/query/SaleOrderListQuery.h" // 查询参数

struct SorDetailDO {
	PtrSorDO sor;
	std::vector<PtrSor_infoDO> sorInfoList;
};

using PtrSorDetailDO = std::shared_ptr<SorDetailDO>;

class SorDAO : public BaseDAO {
public:
	bool SorUpdate(const PtrSorDO& sorDO);
	std::vector<PtrSorDO> querySimpleReport(const std::string& startDate, const std::string& endDate);
	std::vector<PtrSorDetailDO> queryDetailReport(const std::string& orderNoLike);
};

#endif