#pragma once

#ifndef _SALESORDERTRACKINGREPORTDAO_H_
#define _SALESORDERTRACKINGREPORTDAO_H_
#include "BaseDAO.h"
#include "../../domain/do/sales_order_tracking_report/SalesOrderTrackingReportDO.h"
#include "../../domain/query/sales_order_tracking_report/SalesOrderTrackingReportQuery.h"

/**
 * 销售订单跟踪表数据库操作实现
 */
class SalesOrderTrackingReportDAO : public BaseDAO
{
private:
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    SalesOrderTrackingReportDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const SalesOrderTrackingReportQuery::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据SalesOrderTrackingReportQuery对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const SalesOrderTrackingReportQuery::Wrapper& query, SqlParams& params);
public:
	// 统计数据条数
	uint64_t count(const SalesOrderTrackingReportQuery::Wrapper& query);
	// 分页查询数据
	std::list<SalesOrderTrackingReportViewDO> selectWithPage(const SalesOrderTrackingReportQuery::Wrapper& query);
	//通过客户、商品名称、单据编号、入库状态、单据时间范围、到货日期范围、仓库信息、排序方式查询所有数据
	std::list<SalesOrderTrackingReportViewDO> selectByCondition(const SalesOrderTrackingReportQuery::Wrapper& query);

};
#endif // !_SALESORDERTRACKINGREPORTDAO_H_
