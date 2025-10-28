#pragma once

#ifndef _OTHERINCOMEEXPENSEDETAILSREPORTDAO_H_
#define _OTHERINCOMEEXPENSEDETAILSREPORTDAO_H_
#include "BaseDAO.h"
#include "../../domain/do/other_income_expense_details_report/OtherIncomeExpenseDetailsReportDO.h"
#include "../../domain/query/other_income_expense_details_report/OtherIncomeExpenseDetailsReportQuery.h"

/**
 * 其他收支明细表数据库操作实现
 */
class OtherIncomeExpenseDetailsReportDAO : public BaseDAO
{
private:
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    OtherIncomeExpenseDetailsReportDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const OtherIncomeExpenseDetailsReportQuery::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据OtherIncomeExpenseDetailsReportQuery对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query, SqlParams& params);
public:
	// 统计数据条数
	uint64_t count(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query);
	// 分页查询数据
	std::list<OtherIncomeExpenseDetailsReportViewDO> selectWithPage(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query);
	// 通过单据类型、单据编号、开始单据时间、结束单据时间、收支类别、结算账户、备注信息查询数据
	std::list<OtherIncomeExpenseDetailsReportViewDO> selectByCondition(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query);
};
#endif // !_OTHERINCOMEEXPENSEDETAILSREPORTDAO_H_
