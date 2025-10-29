#include "SalesSummaryReportDAO.h"
#include "stdafx.h"
#include "SalesSummaryReportMapper.h"
#include <sstream>
#include <vector>

std::list<SalesSummaryReportViewDO> SalesSummaryReportDAO::selectWithPage(const SalesSummaryReportQuery::Wrapper& query){
    // 构建基础SQL
    stringstream sql;
    sql << R"(
        SELECT 
            COALESCE(si.goods, sri.goods) as goods,
            COALESCE(si.attr, sri.attr) as attr,
            COALESCE(si.warehouse, sri.warehouse) as warehouse,
            COALESCE(si.unit, sri.unit) as unit,
            COALESCE(si.price, 0) as sell_price,
            COALESCE(si.nums, 0) as sell_nums,
            COALESCE(si.total, 0) as sell_total,
            COALESCE(sri.price, 0) as return_price,
            COALESCE(sri.nums, 0) as return_nums,
            COALESCE(sri.total, 0) as return_total,
            (COALESCE(si.nums, 0) - COALESCE(sri.nums, 0)) as total_nums,
            (COALESCE(si.total, 0) - COALESCE(sri.total, 0)) as total_amount
        FROM (
    )";

    // 构建子查询
    SqlParams params;
    sql << buildSalesSubQuery(query, params);
    sql << " UNION ALL ";
    sql << buildReturnSubQuery(query, params);

    sql << R"(
        ) AS combined_data
        WHERE total_nums != 0 OR total_amount != 0
    )";

    // 添加最终筛选条件
    string finalCondition = buildFinalCondition(query, params);
    if (!finalCondition.empty()) {
        sql << " AND " << finalCondition;
    }

    sql << " ORDER BY goods ASC, warehouse ASC";

    // 添加分页
    if (query->pageIndex && query->pageSize) {
        int pageIndex = query->pageIndex.getValue(1);
        int pageSize = query->pageSize.getValue(20);
        int offset = (pageIndex - 1) * pageSize;

        sql << " LIMIT ?, ?"; 
        SQLPARAMS_PUSH(params, "i", int, offset);
        SQLPARAMS_PUSH(params, "i", int, pageSize);
    }

    std::list<SalesSummaryReportViewDO> a;

    // 执行查询
    return sqlSession->executeQuery<SalesSummaryReportViewDO>(sql.str(), SalesSummaryReportMapper(), params);
    //return a;
}

std::string SalesSummaryReportDAO::buildSalesSubQuery(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params) {
    stringstream subQuery;
    subQuery << R"(
        SELECT 
            si.goods, si.attr, si.warehouse, si.unit, si.price, si.nums, si.total,
            sri.price as return_price, sri.nums as return_nums, sri.total as return_total
        FROM sell_info si
        INNER JOIN sell s ON si.pid = s.id
        LEFT JOIN sre_info sri ON sri.source = s.id
        LEFT JOIN sre sr ON sri.pid = sr.id
        WHERE 1=1
    )";

    // 添加销售子查询的条件
    string salesCondition = buildSalesCondition(query, params);
    if (!salesCondition.empty()) {
        subQuery << " AND " << salesCondition;
    }

    return subQuery.str();
}

std::string SalesSummaryReportDAO::buildReturnSubQuery(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params) {
    stringstream subQuery;
    subQuery << R"(
        SELECT 
            sri.goods,  
            sri.attr, sri.warehouse, sri.unit, 
            0 as price, 0 as nums, 0 as total,
            sri.price, sri.nums, sri.total
        FROM sre_info sri
        INNER JOIN sre sr ON sri.pid = sr.id
        WHERE sri.source IS NULL
    )";

    // 添加退货子查询的条件
    string returnCondition = buildReturnCondition(query, params);
    if (!returnCondition.empty()) {
        subQuery << " AND " << returnCondition;
    }

    return subQuery.str();
}

std::string SalesSummaryReportDAO::buildSalesCondition(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params) {
    stringstream condition;

    // 时间条件（销售表）
    if (query->start_date && !query->start_date.getValue("").empty()) {
        condition << " AND s.time >= ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
    }

    if (query->end_date && !query->end_date.getValue("").empty()) {
        condition << " AND s.time <= ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
    }

    // 根据查询方式添加不同条件
    if (query->according) {
        int queryType = query->according.getValue(0);

        switch (queryType) {
        case 1: // 按客户查询
            if (query->customer && !query->customer.getValue("").empty()) {
                condition << " AND s.customer = ?";
                SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
            }
            break;
        case 2: // 按用户查询
            if (query->user && !query->user.getValue("").empty()) {
                condition << " AND s.user = ?";
                SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
            }
            break;
        case 3: // 按关联人员查询
            if (query->related && !query->related.getValue("").empty()) {
                condition << " AND s.people = ?";
                SQLPARAMS_PUSH(params, "s", std::string, query->related.getValue(""));
            }
            break;
        }
    }

    return condition.str();
}

std::string SalesSummaryReportDAO::buildReturnCondition(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params) {
    stringstream condition;

    // 时间条件（退货表）
    if (query->start_date && !query->start_date.getValue("").empty()) {
        condition << " AND sr.time >= ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
    }

    if (query->end_date && !query->end_date.getValue("").empty()) {
        condition << " AND sr.time <= ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
    }

    // 根据查询方式添加不同条件
    if (query->according) {
        int queryType = query->according.getValue(0);

        switch (queryType) {
        case 1: // 按客户查询
            if (query->customer && !query->customer.getValue("").empty()) {
                condition << " AND sr.customer = ?";
                SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
            }
            break;
        case 2: // 按用户查询
            if (query->user && !query->user.getValue("").empty()) {
                condition << " AND sr.user = ?";
                SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
            }
            break;
        case 3: // 按关联人员查询
            if (query->related && !query->related.getValue("").empty()) {
                condition << " AND sr.people = ?";
                SQLPARAMS_PUSH(params, "s", std::string, query->related.getValue(""));
            }
            break;
        }
    }

    return condition.str();
}

std::string SalesSummaryReportDAO::buildFinalCondition(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params) {
    stringstream condition;

    // 商品名称条件（模糊查询）
    if (query->goods && !query->goods.getValue("").empty()) {
        condition << " goods LIKE ?";
        std::string goodsParam = "%" + query->goods.getValue("") + "%";
        SQLPARAMS_PUSH(params, "s", std::string, goodsParam);
    }

    // 仓库条件
    if (query->warehouse && !query->warehouse.getValue("").empty()) {
        if (!condition.str().empty()) condition << " AND ";
        condition << " warehouse = ?";
        SQLPARAMS_PUSH(params, "s", std::string, query->warehouse.getValue(""));
    }

    return condition.str();
}

uint64_t SalesSummaryReportDAO::getCount(const SalesSummaryReportQuery::Wrapper& query) {
    SqlParams params;

    stringstream sql;
    sql << "SELECT COUNT(*) FROM (";
    sql << buildSalesSubQuery(query, params);
    sql << " UNION ALL ";
    sql << buildReturnSubQuery(query, params);
    sql << ") AS combined_data";

    string finalCondition = buildFinalCondition(query, params);
    if (!finalCondition.empty()) {
        sql << " WHERE " << finalCondition;
    }

    return sqlSession->executeQueryNumerical(sql.str(), params);
}
