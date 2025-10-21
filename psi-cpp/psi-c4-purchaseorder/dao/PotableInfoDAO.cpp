#include "stdafx.h"
#include"PotableInfoDAO.h"
#include"PotableInfoMapper.h"

std::list<PotableInfoDo> PotableInfoDAO::selectPotableInfoPID(const PotableInfoQuery::Wrapper& query)
{
	stringstream sqlCondition;
	SqlParams params;
	sqlCondition << "WHERE is_buy_info.pid = ? ";
	SQLPARAMS_PUSH(params, "i", int, query->pid.getValue(0));
	string sql = "SELECT * FROM is_buy_info JOIN is_goods ON is_buy_info.goods=is_goods.id ";
	sql += sqlCondition.str();
	return sqlSession->executeQuery<PotableInfoDo>(sql, PotableInfoMapper(), params);
}

uint64_t PotableInfoDAO::count(const PotableInfoQuery::Wrapper& query) {
	stringstream sqlCondition;
	SqlParams params;
	sqlCondition << "WHERE is_buy_info.pid = ? ";
	SQLPARAMS_PUSH(params, "i", int, query->pid.getValue(0));
	string sql = "SELECT * FROM is_buy_info JOIN is_goods ON is_buy_info.goods=is_goods.id ";
	sql += sqlCondition.str();
	// Ö´ÐÐ²éÑ¯
	return sqlSession->executeQueryNumerical(sql, params);
}