#include "stdafx.h"
#include"PotableDAO.h"
#include"PotableMapper.h"

std::string PotableDAO::queryConditionBuilder(const PotableQuery::Wrapper& query, SqlParams& params)
{
	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";
	if (query->name) {

		sqlCondition << " AND `name`=?";
		SQLPARAMS_PUSH(params, "s", string, query->name.getValue(""));
	}
	if (query->supplier) {

		sqlCondition << " AND `supplier`=?";
		SQLPARAMS_PUSH(params, "i", int, query->supplier.getValue(0));
	}
	if (query->number) {

		sqlCondition << " AND number=?";
		SQLPARAMS_PUSH(params, "s", string, query->number.getValue(""));
	}
	if (query->user) {

		sqlCondition << " AND user=?";
		SQLPARAMS_PUSH(params, "i", int, query->user.getValue(0));
	}
	if (query->s_time) {

		sqlCondition << " AND time>=?";
		SQLPARAMS_PUSH(params, "i", int, query->s_time.getValue(0));
	}
	if (query->e_time) {

		sqlCondition << " AND time<=?";
		SQLPARAMS_PUSH(params, "i", int, query->e_time.getValue(0));
	}
	if (query->people) {

		sqlCondition << " AND people=?";
		SQLPARAMS_PUSH(params, "i", int, query->people.getValue(0));
	}
	if (query->examine) {

		sqlCondition << " AND examine=?";
		SQLPARAMS_PUSH(params, "i", int, query->examine.getValue(0));

	}
	if (query->nucleus) {

		sqlCondition << " AND nucleus=?";
		SQLPARAMS_PUSH(params, "i", int, query->nucleus.getValue(0));
	}

	if (query->cse) {
		sqlCondition << " AND cse=?";
		SQLPARAMS_PUSH(params, "i", int, query->cse.getValue(0));
	}
	
	if (query->invoice) {
		sqlCondition << " AND invoice=?";
		SQLPARAMS_PUSH(params, "i", int, query->invoice.getValue(0));
	}

	if (query->check) {
		sqlCondition << " AND \'check\'=?";
		SQLPARAMS_PUSH(params, "i", int, query->check.getValue(0));
	}

	if (query->data) {
		sqlCondition << " AND \'data\'=?";
		SQLPARAMS_PUSH(params, "s", string, query->data.getValue(""));
	}
	return sqlCondition.str();
}


std::list<PotableDo> PotableDAO::selectWithPage(const PotableQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "WITH g AS(SELECT is_goods.name,is_buy_info.pid FROM is_goods JOIN is_buy_info ON is_goods.id=is_buy_info.goods)\
	SELECT * FROM is_buy JOIN g ON g.pid=is_buy.id";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 构建分页条件
	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

	// 执行查询
	return sqlSession->executeQuery<PotableDo>(sql, PotableMapper(), params);
}

uint64_t PotableDAO::count(const PotableQuery::Wrapper& query) {
	SqlParams params;
	string sql = "WITH g AS(SELECT is_goods.name,is_buy_info.pid FROM is_goods JOIN is_buy_info ON is_goods.id=is_buy_info.goods)\
	SELECT * FROM is_buy JOIN g ON g.pid=is_buy.id";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 执行查询
	return sqlSession->executeQueryNumerical(sql, params);
}