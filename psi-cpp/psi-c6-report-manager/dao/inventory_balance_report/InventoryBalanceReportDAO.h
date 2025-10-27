#pragma once
#ifndef INVENTORY_BALANCE_REPORT_DAO_H
#define INVENTORY_BALANCE_REPORT_DAO_H

#include "BaseDAO.h"
#include "../../domain/do/inventory_balance_report/InventoryBalanceReportDO.h"
#include "../../domain/query/inventory_balance_report/InventoryBalanceReportQuery.h"

/**
 * 库存余额报表数据库操作实现
 */
class InventoryBalanceReportDAO : public BaseDAO
{
private:
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    InventoryBalanceReportDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const InventoryBalanceReportQuery::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据查询数据对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const InventoryBalanceReportQuery::Wrapper& query, SqlParams& params);
public:
	//统计数据条数
	//uint64_t count(const InventoryBalanceReportQuery::Wrapper& query);
	// 分页查询数据
	std::list<InventoryBalanceReportViewDOPtr> selectWithPage(const InventoryBalanceReportQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize);
};

#endif // !INVENTORY_BALANCE_REPORT_DAO_H