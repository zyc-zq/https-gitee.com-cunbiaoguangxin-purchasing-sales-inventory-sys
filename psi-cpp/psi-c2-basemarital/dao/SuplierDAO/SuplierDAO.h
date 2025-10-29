#ifndef _SUPPLIER_DAO_
#define _SUPPLIER_DAO_

#include "BaseDAO.h"
#include "../../domain/do/SupplierDO.h"
#include "../../domain/query/SupplierQuery/SupplierQuery.h"

class SupplierDAO : public BaseDAO
{
private:
	inline std::string queryConditionBuilder(const SupplierQuery::Wrapper& query, SqlParams& params);
public:
	uint64_t count(const SupplierQuery::Wrapper& query);
	std::list<SupplierDO> selectWithPage(const SupplierQuery::Wrapper& query);
};

#endif // !_SUPPLIER_DAO_
