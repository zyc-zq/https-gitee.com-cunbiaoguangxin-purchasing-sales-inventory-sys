#pragma once

#include "AccountPayableAgingReportDAO.h"
#include <sstream>
#include <iomanip>
#include <ctime>
#include <iostream>
#include "AccountPayableAgingReportMapper.h"

// -----------------------------
// queryConditionBuilder
std::string AccountPayableAgingReportDAO::queryConditionBuilder(const AccountPayableAgingReportQuery::Wrapper& query, SqlParams& params)
{
	std::stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";

	// 供应商筛选
	if (query->supplier) {
		sqlCondition << " AND `supplier` = ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->supplier.getValue(""));
	}

	// 时间范围筛选
	if (query->start_date) {
		sqlCondition << " AND `time` >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
	}
	if (query->end_date) {
		sqlCondition << " AND `time` <= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
	}

	// 类型筛选：0=全部供应商 1=仅欠款供应商
	if (query->type) {

		// 显示欠款供应商（核销状态不为2的）
		if(query->type.getValue(0) == 1)sqlCondition << " AND `nucleus` != 2";
		// 否则显示全部供应商
	}

	return sqlCondition.str();
}

// -----------------------------
// selectWithPage：完整查询（JOIN omy + omy_info），分页，基于 omy.time 排序
std::list<AccountPayableAgingReportViewDOPtr>
AccountPayableAgingReportDAO::selectWithPage(const AccountPayableAgingReportQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
{
	SqlParams params;
	// 构建 SQL 语句
	std::string sql =
		"SELECT "
		" omy.supplier AS customer_name, "           // 供应商作为客户名称
		" '付款单' AS category, "                    // 单据类型固定为付款单
		" omy.frame AS frame, "                      // 所属组织
		" DATE_FORMAT(omy.time, '%Y-%m-%d') AS time, "  // 单据时间
		" omy.number AS number, "                    // 单据编号
		" 0 AS cw, "                                 // 增加应收款（需要根据业务逻辑确定）
		" omy_info.money AS pia, "                   // 增加预付款（结算金额）
		" (0 - IFNULL(omy_info.money, 0)) AS balance, " // 应收款余额（需要根据业务逻辑确定）
		" omy.data AS data "                         // 备注信息
		"FROM omy "
		"LEFT JOIN omy_info ON omy_info.pid = omy.id ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 构建排序语句
	sql += " ORDER BY omy.time DESC, omy.id DESC ";
	// 构建分页语句
	if (pageSize > 0) {
		sql += " LIMIT " + std::to_string(((pageIndex - 1) * pageSize)) + "," + std::to_string(pageSize);
	}

	return sqlSession->executeQuery<AccountPayableAgingReportViewDOPtr>(sql, AccountPayableAgingReportWrapperPtr(), params);
}