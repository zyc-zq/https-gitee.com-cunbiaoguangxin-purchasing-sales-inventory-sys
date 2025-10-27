#include "ProcurementDetailReportDAO.h"
#include <sstream>
#include <iomanip>
#include <ctime>
#include <iostream>
#include "ProcurementDetailReportMapper.h"


// -----------------------------
// queryConditionBuilder
std::string ProcurementDetailReportDAO::queryConditionBuilder(const ProcurementDetailReportQuery::Wrapper& query, SqlParams& params)
{
	std::stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";

	if (query->customer) {
		sqlCondition << " AND `customer` = ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
	}
	if (query->goods) {
		sqlCondition << " AND `goods` = ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->goods.getValue(""));
	}
	if (query->number) {
		sqlCondition << " AND `number` LIKE ?";
		std::string numLike = "%" + query->number.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, numLike);
	}
	if (query->warehouse) {
		sqlCondition << " AND `warehouse` = ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->warehouse.getValue(""));
	}

	if (query->start_date) {
		sqlCondition << " AND `time` >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
	}
	if (query->end_date) {
		sqlCondition << " AND `time` <= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
	}

	if (query->bill_type) {
		sqlCondition << " AND `bill_type` = ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->bill_type.getValue(""));
	}
	if (query->data) {
		sqlCondition << " AND `data` LIKE ?";
		std::string dataLike = "%" + query->data.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, dataLike);
	}

	return sqlCondition.str();
}

// -----------------------------
// selectWithPage：完整查询（JOIN bor + bor_info），分页，基于 bor.time 排序
std::list<ProcurementDetailReportViewDOPtr>
ProcurementDetailReportDAO::selectWithPage(const ProcurementDetailReportQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
{
	SqlParams params;
	// 构建 SQL 语句
	std::string sql =
		"SELECT "
		" bor.id AS id, bor.source AS source, bor.frame AS frame, bor.supplier AS supplier, "
		" DATE_FORMAT(bor.time, '%Y-%m-%d') AS time, bor.number AS number, "
		" bor_info.goods AS goods, bor_info.attr AS attr, bor_info.unit AS unit, bor_info.warehouse AS warehouse, "
		" bor_info.nums AS nums, bor_info.dsc AS dsc, bor_info.total AS total, bor_info.tat AS tat, bor_info.tpt AS tpt, bor_info.data AS data "
		"FROM bor "
		"JOIN bor_info ON bor_info.pid = bor.id ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 构建排序语句
	sql += " ORDER BY bor.time DESC, bor.id DESC ";
	// 构建分页语句
	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

	return sqlSession->executeQuery<ProcurementDetailReportViewDOPtr>(sql, ProcurementDetailReportWrapperPtr(), params);
}
