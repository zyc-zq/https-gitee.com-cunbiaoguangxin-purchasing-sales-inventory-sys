#include "LogOperationDAO.h"

inline std::string LogOperationDAO::queryConditionBuilder(const LogOperationQuery::Wrapper& query, SqlParams& params)
{
	/*stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";*/
	

	return std::string();
}

uint64_t LogOperationDAO::count(const LogOperationQuery::Wrapper& query)
{
	return 0;
}

std::list<LogOperationDO> LogOperationDAO::selectWithPage(const LogOperationQuery::Wrapper& query)
{
	return std::list<LogOperationDO>();
}

int LogOperationDAO::removeAll()
{
	return 0;
}