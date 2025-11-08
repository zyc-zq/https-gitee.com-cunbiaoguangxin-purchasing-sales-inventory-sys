//#include "SalesIncomeStatementDAO.h"
//#include <sstream>
//#include <iomanip>
//#include <ctime>
//#include <iostream>
//#include "SalesIncomeStatementMapper.h"
//
//
//uint64_t SalesIncomeStatementDAO::count(const SalesIncomeStatementQuery::Wrapper& query)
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
#include "SalesIncomeStatementDAO.h"
#include <sstream>
#include <iomanip>
#include <ctime>
#include <iostream>
#include "SalesIncomeStatementMapper.h"

uint64_t SalesIncomeStatementDAO::count(const SalesIncomeStatementQuery::Wrapper& query)
{
    SqlParams params;
    std::string sql =
        "SELECT COUNT(DISTINCT main.id) "
        "FROM ( "
        "    SELECT s.id, s.time "
        "    FROM sell s "
        "    WHERE s.examine = 1 ";

    sql += queryConditionBuilder(query, params);

    sql +=
        "    UNION ALL "
        "    SELECT sr.id, sr.time "
        "    FROM sre sr "
        "    WHERE sr.examine = 1 ";

    sql += queryConditionBuilder(query, params);
    sql += ") as main";

    std::cout << "[DEBUG] count SQL:\n" << sql << std::endl;
    std::cout << "[DEBUG] SqlParams (safe dump): total = " << params.size() << std::endl;

    uint64_t result = 0;
    try {
        result = sqlSession->executeQueryNumerical(sql, params);
    }
    catch (const std::exception& ex) {
        std::cerr << "[ERROR] executeQueryNumerical threw: " << ex.what() << std::endl;
    }
    catch (...) {
        std::cerr << "[ERROR] executeQueryNumerical threw unknown exception" << std::endl;
    }
    return result;
}

std::string SalesIncomeStatementDAO::queryConditionBuilder(const SalesIncomeStatementQuery::Wrapper& query, SqlParams& params)
{
    std::stringstream sqlCondition;

    // 客户筛选
    if (query->customer) {
        sqlCondition << " AND customer = ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
    }

    // 单据编号筛选
    if (query->bill_number) {
        sqlCondition << " AND number LIKE ?";
        std::string numLike = "%" + query->bill_number.getValue("") + "%";
        SQLPARAMS_PUSH(params, "s", std::string, numLike);
    }

    // 制单人筛选
    if (query->bill_preparer) {
        sqlCondition << " AND user IN (SELECT id FROM user WHERE name LIKE ?)";
        std::string preparerLike = "%" + query->bill_preparer.getValue("") + "%";
        SQLPARAMS_PUSH(params, "s", std::string, preparerLike);
    }

    // 关联人员筛选
    if (query->relevant_personnel) {
        sqlCondition << " AND people LIKE ?";
        std::string peopleLike = "%" + query->relevant_personnel.getValue("") + "%";
        SQLPARAMS_PUSH(params, "s", std::string, peopleLike);
    }

    // 单据类型筛选
    if (query->bill_type) {
        std::string billType = query->bill_type.getValue("");
        if (billType == "销售单") {
            sqlCondition << " AND 1=1"; // 对于销售单，不需要额外条件
        }
        else if (billType == "销售退货单") {
            sqlCondition << " AND 1=1"; // 对于销售退货单，不需要额外条件
        }
    }

    // 开始日期筛选
    if (query->start_date) {
        sqlCondition << " AND time >= ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
    }

    // 结束日期筛选
    if (query->end_date) {
        sqlCondition << " AND time <= ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
    }

    return sqlCondition.str();
}

std::list<SalesIncomeStatementViewDOPtr>
SalesIncomeStatementDAO::selectWithPage(const SalesIncomeStatementQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
{
    SqlParams params;

    // 构建完整的销售利润表SQL查询
    std::string sql =
        "SELECT "
        "    main.bill_type, "
        "    main.belonging_organization, "
        "    main.customer, "
        "    main.bill_time, "
        "    main.bill_number, "
        "    main.bill_amount, "
        "    main.discount_amount, "
        "    main.actual_amount, "
        "    COALESCE(cost_data.cost, 0) as cost, "
        "    (main.actual_amount - COALESCE(cost_data.cost, 0)) as gross_profit, "
        "    CASE "
        "        WHEN main.actual_amount > 0 THEN "
        "            ROUND((main.actual_amount - COALESCE(cost_data.cost, 0)) / main.actual_amount * 100, 2) "
        "        ELSE 0 "
        "    END as gross_profit_margin, "
        "    main.bill_fee, "
        "    (main.actual_amount - COALESCE(cost_data.cost, 0) - main.bill_fee) as net_profit, "
        "    CASE "
        "        WHEN main.actual_amount > 0 THEN "
        "            ROUND((main.actual_amount - COALESCE(cost_data.cost, 0) - main.bill_fee) / main.actual_amount * 100, 2) "
        "        ELSE 0 "
        "    END as net_profit_margin, "
        "    COALESCE(write_off_data.write_off_amount, 0) as write_off_amount, "
        "    main.write_off_status, "
        "    main.bill_preparer, "
        "    main.relevant_personne, "
        "    main.remark_information, "
        "    main.source_id "
        "FROM ( "
        "    -- 销售单数据 "
        "    SELECT "
        "        '销售单' as bill_type, "
        "        f.name as belonging_organization, "
        "        c.name as customer, "
        "        DATE_FORMAT(s.time, '%Y-%m-%d %H:%i:%s') as bill_time, "
        "        s.number as bill_number, "
        "        s.total as bill_amount, "
        "        (s.total - s.actual) as discount_amount, "
        "        s.actual as actual_amount, "
        "        s.cost as bill_fee, "
        "        s.people as relevant_personne, "
        "        s.data as remark_information, "
        "        CASE s.nucleus "
        "            WHEN 0 THEN '未核销' "
        "            WHEN 1 THEN '部分核销'  "
        "            WHEN 2 THEN '已核销' "
        "        END as write_off_status, "
        "        u.name as bill_preparer, "
        "        s.id as source_id, "
        "        'sell' as source_table, "
        "        s.time as sort_time "
        "    FROM sell s "
        "    LEFT JOIN frame f ON s.frame = f.id "
        "    LEFT JOIN customer c ON s.customer = c.id "
        "    LEFT JOIN user u ON s.user = u.id "
        "    WHERE s.examine = 1 ";  // 只查询已审核单据

    // 添加销售单查询条件
    sql += queryConditionBuilder(query, params);

    sql +=
        "    UNION ALL "
        "    -- 销售退货单数据 "
        "    SELECT "
        "        '销售退货单' as bill_type, "
        "        f.name as belonging_organization, "
        "        c.name as customer, "
        "        DATE_FORMAT(s.time, '%Y-%m-%d %H:%i:%s') as bill_time, "
        "        s.number as bill_number, "
        "        s.total as bill_amount, "
        "        (s.total - s.actual) as discount_amount, "
        "        s.actual as actual_amount, "
        "        s.cost as bill_fee, "
        "        s.people as relevant_personne, "
        "        s.data as remark_information, "
        "        CASE s.nucleus "
        "            WHEN 0 THEN '未核销' "
        "            WHEN 1 THEN '部分核销'  "
        "            WHEN 2 THEN '已核销' "
        "        END as write_off_status, "
        "        u.name as bill_preparer, "
        "        s.id as source_id, "
        "        'sre' as source_table, "
        "        s.time as sort_time "
        "    FROM sre s "
        "    LEFT JOIN frame f ON s.frame = f.id "
        "    LEFT JOIN customer c ON s.customer = c.id "
        "    LEFT JOIN user u ON s.user = u.id "
        "    WHERE s.examine = 1 ";  // 只查询已审核单据

    // 添加销售退货单查询条件
    sql += queryConditionBuilder(query, params);
    sql += ") as main ";

    // 关联成本数据
    sql +=
        "LEFT JOIN ( "
        "    -- 销售单成本 "
        "    SELECT "
        "        si.pid as source_id, "
        "        'sell' as source_table, "
        "        SUM(si.nums * COALESCE((SELECT price FROM batch_info WHERE id = si.batch), g.buy)) as cost "
        "    FROM sell_info si "
        "    LEFT JOIN goods g ON si.goods = g.id "
        "    GROUP BY si.pid "
        "    UNION ALL "
        "    -- 销售退货单成本  "
        "    SELECT "
        "        sri.pid as source_id, "
        "        'sre' as source_table, "
        "        SUM(sri.nums * COALESCE((SELECT price FROM batch_info WHERE id = sri.batch), g.buy)) as cost "
        "    FROM sre_info sri "
        "    LEFT JOIN goods g ON sri.goods = g.id "
        "    GROUP BY sri.pid "
        ") as cost_data ON main.source_id = cost_data.source_id AND main.source_table = cost_data.source_table ";

    // 关联核销数据
    sql +=
        "LEFT JOIN ( "
        "    -- 销售单核销 "
        "    SELECT "
        "        pid as source_id, "
        "        'sell' as source_table, "
        "        SUM(money) as write_off_amount "
        "    FROM sell_bill "
        "    GROUP BY pid "
        "    UNION ALL "
        "    -- 销售退货单核销 "
        "    SELECT "
        "        pid as source_id, "
        "        'sre' as source_table, "
        "        SUM(money) as write_off_amount "
        "    FROM sre_bill "
        "    GROUP BY pid "
        ") as write_off_data ON main.source_id = write_off_data.source_id AND main.source_table = write_off_data.source_table ";

    // 构建排序语句
    sql += " ORDER BY main.sort_time DESC, main.source_id DESC ";

    // 构建分页语句
    sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

    std::cout << "[DEBUG] selectWithPage SQL:\n" << sql << std::endl;
    std::cout << "[DEBUG] SqlParams (safe dump): total = " << params.size() << std::endl;

    return sqlSession->executeQuery<SalesIncomeStatementViewDOPtr>(sql, SalesIncomeStatementWrapperPtr(), params);
}