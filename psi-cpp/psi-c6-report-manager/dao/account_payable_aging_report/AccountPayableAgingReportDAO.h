#pragma once
#ifndef ACCOUNT_PAYABLE_AGING_REPORT_DAO_H
#define ACCOUNT_PAYABLE_AGING_REPORT_DAO_H

#include "BaseDAO.h"
#include "../../domain/do/account_payable_aging_report/AccountPayableAgingReportDO.h"
#include "../../domain/query/account_payable_aging_report/AccountPayableAgingReportQuery.h"

/**
 * 应付款明细表数据库操作实现
 */
class AccountPayableAgingReportDAO : public BaseDAO
{
private:
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    AccountPayableAgingReportDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const AccountPayableAgingReportQuery::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据查询数据对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const AccountPayableAgingReportQuery::Wrapper& query, SqlParams& params);
public:
	//统计数据条数
	//uint64_t count(const AccountPayableAgingReportQuery::Wrapper& query);
	// 分页查询数据
	std::list<AccountPayableAgingReportViewDOPtr> selectWithPage(const AccountPayableAgingReportQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize);
};

#endif // !ACCOUNT_PAYABLE_AGING_REPORT_DAO_H