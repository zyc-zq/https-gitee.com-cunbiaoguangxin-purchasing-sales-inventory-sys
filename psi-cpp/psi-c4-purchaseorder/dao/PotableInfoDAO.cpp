#include "stdafx.h"
#include"PotableInfoDAO.h"
#include"PotableInfoMapper.h"

std::list<PotableInfoDO> PotableInfoDAO::selectPotableInfoPID(const PotableInfoQuery::Wrapper& query)
{
	stringstream sqlCondition;
	SqlParams params;
	sqlCondition << "WHERE buy_info.pid = ? ";
	SQLPARAMS_PUSH(params, "i", int, query->pid.getValue(0));
	string sql = "SELECT * FROM buy_info JOIN goods ON buy_info.goods=goods.id ";
	sql += sqlCondition.str();
<<<<<<< HEAD
	return sqlSession->executeQuery<PotableInfoDO>(sql, PotableInfoMapper(), params);
}

uint64_t PotableInfoDAO::count(const PotableInfoQuery::Wrapper& query) {
	stringstream sqlCondition;
	SqlParams params;
	sqlCondition << "WHERE buy_info.pid = ? ";
	SQLPARAMS_PUSH(params, "i", int, query->pid.getValue(0));
	string sql = "SELECT * FROM buy_info JOIN goods ON buy_info.goods=goods.id ";
	sql += sqlCondition.str();
	// ÷¥––≤È—Ø
	return sqlSession->executeQueryNumerical(sql, params);
=======
	return sqlSession->executeQuery<PotableInfoDo>(sql, PotableInfoMapper(), params);
>>>>>>> origin/c4-ÊúàÂ§èÂ§?
}