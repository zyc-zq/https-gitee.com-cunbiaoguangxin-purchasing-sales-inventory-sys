#include "stdafx.h"
#include "SreInfoDAO.h"
#include "SreInfoMapper.h"

std::string SreInfoDAO::queryConditionBuilder(const SreDetailQuery::Wrapper& query, SqlParams& params) {
	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";
	if (query->id) {
		sqlCondition << " AND id=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->id.getValue(""));
	}
	return sqlCondition.str();
}