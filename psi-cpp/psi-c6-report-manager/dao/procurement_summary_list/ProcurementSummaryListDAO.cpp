#include "stdafx.h"
#include "ProcurementSummaryListDAO.h"
#include "ProcurementSummaryListMapper.h"
#include <sstream>
#include <algorithm> 

using namespace std;

// 构建查询条件
string ProcurementSummaryListDAO::queryConditionBuilder(const ProcurementSummaryListQuery::Wrapper& query, SqlParams& params)
{
    stringstream sqlCondition;
    sqlCondition << " WHERE 1=1";

    // 1. 商品名称
    if (query->goods && !query->goods.getValue("").empty()) {
        sqlCondition << " AND g.`name` LIKE ?";
        SQLPARAMS_PUSH(params, "s", string, "%" + query->goods.getValue("") + "%");
    }

    // 2. 仓库
    if (query->warehouse && !query->warehouse.getValue("").empty()) {
        string warehouseNames = query->warehouse.getValue("");
        vector<string> names;
        stringstream ss(warehouseNames);
        string name;
        while (getline(ss, name, ',')) {
            if (!name.empty()) names.push_back(name);
        }
        if (!names.empty()) {
            sqlCondition << " AND w.`name` IN (";
            for (size_t i = 0; i < names.size(); ++i) {
                if (i > 0) sqlCondition << ", ";
                sqlCondition << "?";
                SQLPARAMS_PUSH(params, "s", string, names[i]);
            }
            sqlCondition << ")";
        }
    }

    // 3. 供应商
    if (query->supplier && !query->supplier.getValue("").empty()) {
        sqlCondition << " AND s.`name` = ?";
        SQLPARAMS_PUSH(params, "s", string, query->supplier.getValue(""));
    }

    // 4. 用户
    if (query->user && !query->user.getValue("").empty()) {
        sqlCondition << " AND u.`name` = ?";
        SQLPARAMS_PUSH(params, "s", string, query->user.getValue(""));
    }

    // 5. 关联人员
    if (query->people && !query->people.getValue("").empty()) {
        sqlCondition << " AND p.`name` = ?";
        SQLPARAMS_PUSH(params, "s", string, query->people.getValue(""));
    }

    // 6. 时间筛选
    if (query->startTime && !query->startTime.getValue("").empty()) {
        sqlCondition << " AND b.`time` >= ?";
        SQLPARAMS_PUSH(params, "s", string, query->startTime.getValue(""));
    }
    if (query->endTime && !query->endTime.getValue("").empty()) {
        sqlCondition << " AND b.`time` <= ?";
        SQLPARAMS_PUSH(params, "s", string, query->endTime.getValue(""));
    }

    return sqlCondition.str();
}

// 统计总条数
uint64_t ProcurementSummaryListDAO::count(const ProcurementSummaryListQuery::Wrapper& query)
{
    SqlParams params;
    stringstream sql;

    sql << "SELECT COUNT(DISTINCT bi.id) AS total "
        << "FROM buy_info bi "
        << "INNER JOIN buy b ON bi.pid = b.id "
        << "INNER JOIN goods g ON bi.goods = g.id "
        << "INNER JOIN warehouse w ON bi.warehouse = w.id "
        << "INNER JOIN supplier s ON b.supplier = s.id "
        << "INNER JOIN `user` u ON b.`user` = u.id "
        << "INNER JOIN people p ON b.people = p.id "
        << "LEFT JOIN bre_info bri ON bi.id = bri.source "
        << "LEFT JOIN bre br ON bri.pid = br.id AND br.source = b.id "
        << "LEFT JOIN attr at ON bi.attr = at.id "
        << queryConditionBuilder(query, params);

    //std::cout << "count_sql: " << sql.str() << std::endl;
    return sqlSession->executeQueryNumerical(sql.str(), params);
}

// 分页查询
list<ProcurementSummaryListViewDO> ProcurementSummaryListDAO::selectWithPage(const ProcurementSummaryListQuery::Wrapper& query)
{
    SqlParams params;
    stringstream sql;
    string firstColumn;
    string orderMethod = query->orderMethod ? query->orderMethod.getValue("") : "";

    if (query->supplier && !query->supplier.getValue("").empty()) {
        firstColumn = "s.`name` AS first_col, s.`name` AS supplier";
    }
    else if (query->user && !query->user.getValue("").empty()) {
        firstColumn = "u.`name` AS first_col, u.`name` AS `user`";
    }
    else if (query->people && !query->people.getValue("").empty()) {
        firstColumn = "p.`name` AS first_col, p.`name` AS `people`";
    }
    else if (orderMethod == "按供应商") {
        firstColumn = "s.`name` AS first_col, s.`name` AS supplier";
    }
    else if (orderMethod == "按用户") {
        firstColumn = "u.`name` AS first_col, u.`name` AS `user`";
    }
    else if (orderMethod == "按人员") {
        firstColumn = "p.`name` AS first_col, p.`name` AS `people`";
    }
    else {
        firstColumn = "'' AS first_col";
    }

    // 合并查询SQL
    sql << "SELECT ";
    if (!firstColumn.empty()) {
        sql << firstColumn << ", ";
    }
    // 分页明细字段（13个）
    sql << "g.`name` AS goods, "
        << "IFNULL(at.`name`, '') AS attr, "
        << "w.`name` AS warehouse, "
        << "bi.`unit` AS unit, "
        << "bi.price AS buy_price, "
        << "bi.nums AS buy_nums, "
        << "bi.total AS buy_amount, "
        << "IFNULL(bri.price, 0) AS bre_price, "
        << "IFNULL(bri.nums, 0) AS bre_nums, "
        << "IFNULL(bri.total, 0) AS bre_amount, "
        << "(bi.nums - IFNULL(bri.nums, 0)) AS total_nums, "
        << "(bi.total - IFNULL(bri.total, 0)) AS total_amount, "
        // 全量总金额
        << "total_stats.buy_total_amount, "
        << "total_stats.bre_total_amount, "
        << "total_stats.summary_amount "
        << "FROM buy_info bi "
        << "INNER JOIN buy b ON bi.pid = b.id "
        << "INNER JOIN goods g ON bi.goods = g.id "
        << "INNER JOIN warehouse w ON bi.warehouse = w.id "
        << "INNER JOIN supplier s ON b.supplier = s.id "
        << "INNER JOIN `user` u ON b.`user` = u.id "
        << "INNER JOIN people p ON b.people = p.id "
        << "LEFT JOIN bre_info bri ON bi.id = bri.source "
        << "LEFT JOIN bre br ON bri.pid = br.id AND br.source = b.id "
        << "LEFT JOIN attr at ON bi.attr = at.id "
        << "CROSS JOIN ( "
        << "SELECT "
        << "SUM(bi.total) AS buy_total_amount, "
        << "SUM(IFNULL(bri.total, 0)) AS bre_total_amount, "
        << "SUM(bi.total - IFNULL(bri.total, 0)) AS summary_amount "
        << "FROM buy_info bi "
        << "INNER JOIN buy b ON bi.pid = b.id "
        << "INNER JOIN supplier s ON b.supplier = s.id "
        << "INNER JOIN `user` u ON b.`user` = u.id "
        << "INNER JOIN people p ON b.people = p.id "
        << "LEFT JOIN bre_info bri ON bi.id = bri.source "
        << "LEFT JOIN bre br ON bri.pid = br.id AND br.source = b.id "
        << "LEFT JOIN attr at ON bi.attr = at.id "
        << queryConditionBuilder(query, params)
        << ") AS total_stats "
        << queryConditionBuilder(query, params)
        // 排序逻辑
        << " ORDER BY ";
    if (orderMethod == "按供应商") {
        sql << "s.`name` ASC, g.`name` ASC, bi.attr ASC, w.`name` ASC ";
    }
    else if (orderMethod == "按用户") {
        sql << "u.`name` ASC, g.`name` ASC, bi.attr ASC, w.`name` ASC ";
    }
    else if (orderMethod == "按人员") {
        sql << "p.`name` ASC, g.`name` ASC, bi.attr ASC, w.`name` ASC ";
    }
    else {
        sql << "g.`name` ASC, bi.attr ASC, w.`name` ASC ";
    }
    // 分页条件
    oatpp::data::mapping::type::UInt64 pageIndex = (query->pageIndex < 1) ? static_cast<oatpp::data::mapping::type::UInt64>(1) : query->pageIndex;
    oatpp::data::mapping::type::UInt64 pageSize = (query->pageSize < 1) ? static_cast<oatpp::data::mapping::type::UInt64>(10) : query->pageSize;
    int offset = (pageIndex - 1) * pageSize;
    sql << " LIMIT " << offset << "," << pageSize;

    //std::cout << "select_sql: " << sql.str() << std::endl;
    // 一次查询返回所有16个字段
    return sqlSession->executeQuery<ProcurementSummaryListViewDO>(
        sql.str(),
        ProcurementSummaryListMapper(),
        params
    );
}