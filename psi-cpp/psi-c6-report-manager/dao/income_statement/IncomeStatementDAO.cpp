//#include "IncomeStatementDAO.h"
//#include <sstream>
//#include <iomanip>
//#include <ctime>
//#include <iostream>
//#include "IncomeStatementMapper.h"
//
//
//uint64_t IncomeStatementDAO::count(const IncomeStatementQuery::Wrapper& query)
//{
//	SqlParams params;
//	std::string sql =
//		"SELECT COUNT(DISTINCT sell.id) "
//		"FROM sell "
//		"LEFT JOIN sell_info ON sell_info.pid = sell.id ";
//
//	sql += queryConditionBuilder(query, params);
//
//	std::cout << "[DEBUG] count SQL:\n" << sql << std::endl;
//	std::cout << "[DEBUG] SqlParams (safe dump): total = " << params.size() << std::endl;
//
//	uint64_t result = 0;
//	try {
//		result = sqlSession->executeQueryNumerical(sql, params);
//	}
//	catch (const std::exception& ex) {
//		std::cerr << "[ERROR] executeQueryNumerical threw: " << ex.what() << std::endl;
//	}
//	catch (...) {
//		std::cerr << "[ERROR] executeQueryNumerical threw unknown exception" << std::endl;
//	}
//	return result;
//}
//
//
//
//
//std::string SalesIncomeStatementDAO::queryConditionBuilder(const SalesIncomeStatementQuery::Wrapper& query, SqlParams& params)
//{
//	std::stringstream sqlCondition;
//	sqlCondition << " WHERE 1=1";
//
//	if (query->customer) {
//		sqlCondition << " AND sell.customer = ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
//	}
//	if (query->bill_number) {
//		sqlCondition << " AND sell.number LIKE ?";
//		std::string numLike = "%" + query->bill_number.getValue("") + "%";
//		SQLPARAMS_PUSH(params, "s", std::string, numLike);
//	}
//	if (query->bill_preparer) {
//		sqlCondition << " AND sell.user = ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->bill_preparer.getValue(""));
//	}
//	if (query->relevant_personnel) {
//		sqlCondition << " AND sell.people = ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->relevant_personnel.getValue(""));
//	}
//	if (query->bill_type) {
//		sqlCondition << " AND sell.source = ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->bill_type.getValue(""));
//	}
//
//	if (query->start_date) {
//		sqlCondition << " AND sell.time >= ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
//	}
//	if (query->end_date) {
//		sqlCondition << " AND sell.time <= ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
//	}
//
//	return sqlCondition.str();
//}
//
//
//
//// -----------------------------
//// selectWithPage：完整查询（JOIN sell + 关联表），分页，基于 sell.time 排序
//std::list<SalesIncomeStatementViewDOPtr>
//SalesIncomeStatementDAO::selectWithPage(const SalesIncomeStatementQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
//{
//
//	SqlParams params;
//	// 构建 SQL 语句
//	std::string sql =
//		"SELECT "
//		" sell.id AS id, '销售单' AS bill_type, sell.frame AS belonging_organization, "
//		" c.name AS customer, DATE_FORMAT(sell.time, '%Y-%m-%d') AS bill_time, sell.number AS bill_number, "
//		" sell.total AS bill_amount, (sell.total - sell.actual) AS discount_amount, sell.actual AS actual_amount, "
//		" (SELECT COALESCE(SUM(su.bct), 0) FROM summary su WHERE su.class = sell.id AND su.type = 'SELL' AND su.direction = 0) AS cost, "
//		" (sell.actual - (SELECT COALESCE(SUM(su.bct), 0) FROM summary su WHERE su.class = sell.id AND su.type = 'SELL' AND su.direction = 0)) AS gross_profit, "
//		" CASE WHEN sell.actual > 0 THEN ((sell.actual - (SELECT COALESCE(SUM(su.bct), 0) FROM summary su WHERE su.class = sell.id AND su.type = 'SELL' AND su.direction = 0)) / sell.actual * 100) ELSE 0 END AS gross_profit_margin, "
//		" sell.cost AS bill_fee, "
//		" (sell.actual - (SELECT COALESCE(SUM(su.bct), 0) FROM summary su WHERE su.class = sell.id AND su.type = 'SELL' AND su.direction = 0) - sell.cost) AS net_profit, "
//		" CASE WHEN sell.actual > 0 THEN ((sell.actual - (SELECT COALESCE(SUM(su.bct), 0) FROM summary su WHERE su.class = sell.id AND su.type = 'SELL' AND su.direction = 0) - sell.cost) / sell.actual * 100) ELSE 0 END AS net_profit_margin, "
//		" (SELECT COALESCE(SUM(money), 0) FROM sell_bill WHERE pid = sell.id) AS write_off_amount, "
//		" CASE WHEN sell.nucleus = 0 THEN '未核销' WHEN sell.nucleus = 1 THEN '部分核销' WHEN sell.nucleus = 2 THEN '已核销' END AS write_off_status, "
//		" u.name AS bill_preparer, p.name AS relevant_personnel, sell.data AS remark_information "
//		"FROM sell "
//		"LEFT JOIN customer c ON sell.customer = c.id "
//		"LEFT JOIN user u ON sell.user = u.id "
//		"LEFT JOIN people p ON sell.people = p.id ";
//
//	// 构建查询条件
//	sql += queryConditionBuilder(query, params);
//	// 构建排序语句
//	sql += " ORDER BY sell.time DESC, sell.id DESC ";
//	// 构建分页语句
//	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);
//
//	return sqlSession->executeQuery<SalesIncomeStatementViewDOPtr>(sql, SalesIncomeStatementWrapperPtr(), params);
//}
#include "IncomeStatementDAO.h"
#include <sstream>
#include <iomanip>
#include <ctime>
#include <iostream>
#include "IncomeStatementMapper.h"

uint64_t IncomeStatementDAO::count(const IncomeStatementQuery::Wrapper& query)
{
    // 利润表是固定行数的统计报表，不需要分页计数，返回固定行数
    return 6; // 根据您的示例有6行数据
}

std::string IncomeStatementDAO::queryConditionBuilder(const IncomeStatementQuery::Wrapper& query, SqlParams& params)
{
    std::stringstream sqlCondition;

    // 利润表需要日期范围参数
    if (query->start_date) {
        SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
    }
    if (query->end_date) {
        SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
    }

    // 由于利润表是固定结构的统计，不需要WHERE条件
    return "";
}

std::list<IncomeStatementViewDOPtr>
IncomeStatementDAO::selectWithPage(const IncomeStatementQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
{
    SqlParams params;

    // 构建利润表SQL查询
    std::string sql =
        "WITH sales_income AS ( "
        "    SELECT "
        "        COALESCE(SUM(sell.actual), 0) - COALESCE(SUM(sre.actual), 0) AS net_sales_income "
        "    FROM sell "
        "    LEFT JOIN sre ON 1=1 "
        "    WHERE sell.examine = 1 AND sre.examine = 1 "
        "    AND sell.time BETWEEN ? AND ? "
        "    AND sre.time BETWEEN ? AND ? "
        "), "
        "sales_cost AS ( "
        "    SELECT "
        "        COALESCE(SUM(CASE WHEN ri.class = 'sell' AND ri.direction = 0 THEN ri.price * ri.nums ELSE 0 END), 0) "
        "        - COALESCE(SUM(CASE WHEN ri.class = 'sre' AND ri.direction = 1 THEN ri.price * ri.nums ELSE 0 END), 0) "
        "        AS net_sales_cost "
        "    FROM room_info ri "
        "    WHERE ri.time BETWEEN ? AND ? "
        "), "
        "business_cost AS ( "
        "    SELECT "
        "        COALESCE(SUM(cost.money), 0) AS total_business_cost "
        "    FROM cost "
        "    WHERE cost.iet IN (SELECT id FROM iet WHERE type = 1) "
        "    AND cost.time BETWEEN ? AND ? "
        ") "
        "SELECT "
        "    '1' AS serial_number, "
        "    '主营业务' AS item, "
        "    NULL AS amount "
        "UNION ALL "
        "SELECT "
        "    '2' AS serial_number, "
        "    '| -销售收入' AS item, "
        "    net_sales_income AS amount "
        "FROM sales_income "
        "UNION ALL "
        "SELECT "
        "    '3' AS serial_number, "
        "    '| -业务成本' AS item, "
        "    total_business_cost AS amount "
        "FROM business_cost "
        "UNION ALL "
        "SELECT "
        "    '4' AS serial_number, "
        "    '| -销售成本' AS item, "
        "    net_sales_cost AS amount "
        "FROM sales_cost "
        "UNION ALL "
        "SELECT "
        "    '5' AS serial_number, "
        "    '' AS item, "
        "    NULL AS amount "
        "UNION ALL "
        "SELECT "
        "    '6' AS serial_number, "
        "    '利润' AS item, "
        "    (net_sales_income - net_sales_cost - total_business_cost) AS amount "
        "FROM sales_income, sales_cost, business_cost ";

    // 添加日期参数（每个CTE都需要日期范围）
    for (int i = 0; i < 6; i++) {
        if (query->start_date) {
            SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
        }
        if (query->end_date) {
            SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
        }
    }

    std::cout << "[DEBUG] IncomeStatement SQL:\n" << sql << std::endl;
    std::cout << "[DEBUG] SqlParams count: " << params.size() << std::endl;

    return sqlSession->executeQuery<IncomeStatementViewDOPtr>(sql, IncomeStatementWrapperPtr(), params);
}