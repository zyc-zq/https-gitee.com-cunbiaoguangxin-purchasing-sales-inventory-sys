#include "stdafx.h"
#include "SorDAO.h"
#include "oatpp/core/base/Environment.hpp"
#include "oatpp/core/utils/ConversionUtils.hpp"
//头文件
#include "domain/do/SorInfoDO.h"
#include "dao/SorInfoDAO/SorInfoMapper.h"
// 在 SorDAO.cpp 顶部定义（仅用于调试）
#ifndef LOG_INFO
#define LOG_INFO std::cout << "[INFO] "
#endif
//转化数字为排序方式(0：降序1:升序)
#define SORT_ORDER(x) ((x == 1)?"ASC":"DESC")

std::string SorDAO::queryConditionBuilder(const SaleOrderListQuery::Wrapper& query, SqlParams& params) {
	stringstream sqlCondition;
	//根据编号内联详情表得到商品编号，根据商品编号内联商品表得到商品名称
	if (query->name) {
		sqlCondition << R"(
		INNER JOIN (SELECT pid,goods FROM sor_info) inf ON sor.id=inf.pid
		INNER JOIN (SELECT id,name FROM goods) g ON inf.goods=g.id
	)";
	}

	//构建WHRER用于筛选
	sqlCondition << " WHERE 1=1 ";
	if (query->name) {
		sqlCondition << " AND g.`name` LIKE CONCAT('%',?,'%')";
		SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
	}
	if (query->number) {
		sqlCondition << " AND sor.number LIKE CONCAT('%',?,'%')";
		SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
	}
	if (query->customer) {
		sqlCondition << " AND sor.customer=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
	}
	if (query->people) {
		sqlCondition << " AND sor.people=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->people.getValue(""));
	}
	if (query->begintime) {
		sqlCondition << " AND sor.time >= ?";
		SQLPARAMS_PUSH(params, "dt", std::string, query->begintime.getValue(""));
	}
	if (query->endtime) {
		sqlCondition << " AND sor.time <= ?";
		SQLPARAMS_PUSH(params, "dt", std::string, query->endtime.getValue(""));
	}
	if (query->user) {
		sqlCondition << " AND sor.user=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
	}
	if (query->examine) {
		sqlCondition << " AND sor.examine=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->examine.getValue(0));
	}
	if (query->nucleus) {
		sqlCondition << " AND sor.nucleus=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->nucleus.getValue(0));
	}
	if (query->cse) {
		sqlCondition << " AND sor.cse=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->cse.getValue(0));
	}
	if (query->invoice) {
		sqlCondition << " AND sor.invoice=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->invoice.getValue(0));
	}
	if (query->check) {
		sqlCondition << " AND sor.check=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->check.getValue(0));
	}
	if (query->data) {
		sqlCondition << " AND `data` LIKE CONCAT('%',?,'%')";
		SQLPARAMS_PUSH(params, "s", std::string, query->data.getValue(""));
	}
	LOG_INFO << "Params size: " << params.size();
	return sqlCondition.str();
}

std::string SorDAO::queryOrderBuilder(const SaleOrderListQuery::Wrapper& query, SqlParams& params) {
	stringstream sqlOrder;
	sqlOrder << " ORDER BY ";
	if (query->timeSortOrder.get()) {
		sqlOrder << " time " << SORT_ORDER(query->timeSortOrder.getValue(false));
	}
	else if (query->numberSortOrder.get()) {
		sqlOrder << " number " << SORT_ORDER(query->numberSortOrder.getValue(false));
	}
	else if (query->totalSortOrder.get()) {
		sqlOrder << " total " << SORT_ORDER(query->totalSortOrder.getValue(false));
	}
	else if (query->actualSortOrder.get()) {
		sqlOrder << " actual " << SORT_ORDER(query->actualSortOrder.getValue(false));
	}
	else if (query->arrivalSortOrder.get()) {
		sqlOrder << " arrival " << SORT_ORDER(query->arrivalSortOrder.getValue(false));
	}
	/*else if (query->moneySortOrder.get()) {
		sqlOrder << " sor_money " << SORT_ORDER(query->moneySortOrder.getValue(false));
	}*/
	/*else if (query->costSortOrder.get()) {
		sqlOrder << " cost " << SORT_ORDER(query->costSortOrder.getValue(false));
	}*/
	else {
		sqlOrder << " NULL";
	}
	return sqlOrder.str();
}

uint64_t SorDAO::count(const SaleOrderListQuery::Wrapper& query) {
	string sql = "SELECT count(*) FROM sor ";
	SqlParams params;
	
	sql += queryConditionBuilder(query, params);

	return sqlSession->executeQueryNumerical(sql, params);
}

//获取原始数据
std::list<PtrSorDO> SorDAO::selectAll(const SaleOrderListQuery::Wrapper& query) {
	LOG_INFO << "Customer value: " << (query->customer ? query->customer.getValue("") : "NULL");
	SqlParams params;
	//获取基础信息
	std::string sql = R"(
	SELECT 
	sor.id `id`,
	sor.frame frame,
	sor.customer customer,
	sor.time `time`,
	sor.number `number`,
	sor.total total,
	sor.actual actual,
	sor.people people,
	sor.examine examine,
	sor.user `user`,
	sor.data `data`
	FROM sor
	)";

	std::string finalSql = sql + queryConditionBuilder(query, params) + queryOrderBuilder(query, params) + " LIMIT " + std::to_string(query->pageSize) + " OFFSET " + std::to_string((query->pageIndex - 1) * query->pageSize);     
	LOG_INFO << "Executing SQL: " << finalSql;

	//构建查询条件
	sql += queryConditionBuilder(query, params);
	//构建排序语句
	sql += queryOrderBuilder(query, params);
	//构建分页条件
	sql += " LIMIT " + std::to_string(query->pageSize) + " OFFSET " + std::to_string((query->pageIndex - 1) * query->pageSize);
	return sqlSession->executeQuery<PtrSorDO>(sql, SorMapper(), params);
}

//PtrSorDO SorDAO::selectById(const string& id) {
//	string sql = "SELECT";
//	return sqlSession->executeQueryOne<PtrSorDO>(sql, SorMapper(), "%s", id);
//}

//std::list<PtrSorDO> SorDAO::selectWithPage(const SaleOrderListQuery::Wrapper& query) {
//	SqlParams params;
//	//获取基础信息
//	std::string sql = R"(
//	SELECT 
//	sre.id `id`,
//	sre.frame frame,
//	sre.customer customer,
//	sre.time `time`,
//	sre.number `number`,
//	sre.total total,
//	sre.actual actual,
//	sre.money sre_money,
//	bill.money bill_money,
//	sre.cost cost,
//	sre.people people,
//	sre.examine examine,
//	sre.nucleus nucleus,
//	sre.cse cse,
//	sre.invoice invoice,
//	sre.check `check`,
//	sre.user `user`,
//	sre.data `data`
//	FROM sor
//	)";
//	//构建查询条件
//	sql += queryConditionBuilder(query, params);
//	//构建排序语句
//	sql += queryOrderBuilder(query, params);
//	//构建分页条件
//	sql += " LIMIT " + std::to_string(query->pageSize) + " OFFSET " + std::to_string((query->pageIndex - 1) * query->pageSize);
//	return sqlSession->executeQuery<PtrSorDO>(sql, SorMapper(), params);
//}

PtrSorDO SorDAO::selectById(const string& id) {
	string sql = R"(select frame,customer,`time`,number,total,actual,arrival,people
		FROM sor 
		WHERE id = ?)";//SQL错了，没连在一起，说明都没从表里找那得有+吧
	SqlParams params;
	SQLPARAMS_PUSH(params, "s", std::string, id);
	//你可以在每个阶段后面输出一下，看一下是哪里的pid字段转化出问题了，比如说
	cout << sql << endl;
	return sqlSession->executeQueryOne<PtrSorDO>(sql, SorMapper(), params);
}

