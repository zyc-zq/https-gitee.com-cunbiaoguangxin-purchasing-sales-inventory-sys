#include "stdafx.h"
#include "SuplierDAO.h"
#include "SupplierMapper.h"


std::string SupplierDAO::queryConditionBuilder(const SupplierQuery::Wrapper& query, SqlParams& params)
{
	stringstream sqlCondition;
	sqlCondition << "WHERE 1=1";
	if (query->id) {
		sqlCondition << "AND id=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->id.getValue(""));
	}
	if (query->category) {
		sqlCondition << "AND category=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->category.getValue(""));
	}
	if (query->rate) {
		sqlCondition << "AND rate=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->rate.getValue(""));
	}	
	if (query->bank) {
		sqlCondition << "AND bank=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->bank.getValue(""));
	}	
	if (query->account) {
		sqlCondition << "AND account=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->account.getValue(""));
	}	
	if (query->tax) {
		sqlCondition << "AND tax=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->tax.getValue(""));
	}	
	if (query->balance) {
		sqlCondition << "AND balance=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->balance.getValue(""));
	}
	if (query->frame) {
		sqlCondition << "AND frame=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->frame.getValue(""));
	}
	if (query->user) {
		sqlCondition << "AND user=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
	}
	if (query->data) {
		sqlCondition << "AND data=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->data.getValue(""));
	}
	if (query->contacts) {
		sqlCondition << "AND contacts=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->contacts.getValue(""));
	}
	return sqlCondition.str();
}

uint64_t SupplierDAO::count(const SupplierQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "SELECT COUNT(*) FROM supplier ";
	sql += queryConditionBuilder(query, params);
	return sqlSession->executeQueryNumerical(sql, params);
}

std::list<SupplierDO> SupplierDAO::selectWithPage(const SupplierQuery::Wrapper& query)
{
	SqlParams params;
	//构建查询条件
	string sql = "SELECT id,category,rate,bank,account,tax,balance,frame,user,data,contacts FROM supplier";
	//构建排序语句
	sql += queryConditionBuilder(query, params);
	//构建分页条件
	sql += "ORDER BY IFNULL(`update_time`,`create_time`) DESC, `id` DESC";
	//执行查询
	return sqlSession->executeQuery<SupplierDO>(sql, SupplierMapper(), params);
}