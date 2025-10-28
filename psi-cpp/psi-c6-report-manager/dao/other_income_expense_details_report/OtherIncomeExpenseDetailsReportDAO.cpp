#include "stdafx.h"
#include "OtherIncomeExpenseDetailsReportDAO.h"
#include "OtherIncomeExpenseDetailsReportMapper.h"

#include <sstream>

using namespace std;

// 私有方法：构建查询条件（修复时间范围、字段类型、表字段匹配问题）
std::string OtherIncomeExpenseDetailsReportDAO::queryConditionBuilder(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query, SqlParams& params)
{
    stringstream sqlCondition;
    sqlCondition << " WHERE 1=1";

    // 1. 单据类型（0=收入单ice，1=支出单oce，通过子查询关联主表，避免直接查不存在的type字段）
    if (query && query->type) {
        int type = query->type.getValue(0);
        if (type == 0) {
            // 收入单：关联ice主表ID
            sqlCondition << " AND main.id IN (SELECT id FROM ice)";
        }
        else if (type == 1) {
            // 支出单：关联oce主表ID
            sqlCondition << " AND main.id IN (SELECT id FROM oce)";
        }
    }

    // 2. 单据编号（匹配主表number字段）
    if (query && query->number) {
        string number = query->number.getValue("");
        if (!number.empty()) {
            sqlCondition << " AND main.number = ?";
            SQLPARAMS_PUSH(params, "s", std::string, number);
        }
    }

    // 3. 单据时间范围（修复原“等于”逻辑为“范围”，匹配主表time字段）
    if (query && query->start_time) {
        string startTime = query->start_time.getValue("");
        if (!startTime.empty()) {
            sqlCondition << " AND main.time >= ?";
            SQLPARAMS_PUSH(params, "s", std::string, startTime);
        }
    }
    if (query && query->end_time) {
        string endTime = query->end_time.getValue("");
        if (!endTime.empty()) {
            sqlCondition << " AND main.time <= ?";
            SQLPARAMS_PUSH(params, "s", std::string, endTime);
        }
    }

    // 4. 收支类别（匹配详情表iet字段，字符串类型，修复原int类型错误）
    if (query && query->iet) {
        string iet = query->iet.getValue("");
        if (!iet.empty()) {
            sqlCondition << " AND detail.iet = ?";
            SQLPARAMS_PUSH(params, "s", std::string, iet);
        }
    }

    // 5. 结算账户（匹配主表account字段）
    if (query && query->account) {
        string account = query->account.getValue("");
        if (!account.empty()) {
            sqlCondition << " AND main.account = ?";
            SQLPARAMS_PUSH(params, "s", std::string, account);
        }
    }

    // 6. 备注信息（模糊匹配主表或详情表的data字段）
    if (query && query->data) {
        string data = query->data.getValue("");
        if (!data.empty()) {
            sqlCondition << " AND (main.data LIKE CONCAT('%', ?, '%') OR detail.data LIKE CONCAT('%', ?, '%'))";
            SQLPARAMS_PUSH(params, "s", std::string, data); // 主表备注参数
            SQLPARAMS_PUSH(params, "s", std::string, data); // 详情表备注参数
        }
    }

    return sqlCondition.str();
}

// 1. 统计符合条件的总条数（修复表关联和统计逻辑）
uint64_t OtherIncomeExpenseDetailsReportDAO::count(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query)
{
    SqlParams params;
    // 核心：通过UNION ALL合并收入单、支出单的主表+详情表关联数据，统一统计
    string sql = R"(
        SELECT COUNT(*) 
        FROM (
            -- 收入单：ice（主表） + ice_info（详情表）
            SELECT ice.id AS main_id, ice_info.id AS detail_id 
            FROM ice 
            LEFT JOIN ice_info ON ice.id = ice_info.pid 
            UNION ALL
            -- 支出单：oce（主表） + oce_info（详情表）
            SELECT oce.id AS main_id, oce_info.id AS detail_id 
            FROM oce 
            LEFT JOIN oce_info ON oce.id = oce_info.pid
        ) AS union_data
        -- 关联主表（动态匹配ice/oce）和详情表（动态匹配ice_info/oce_info）
        LEFT JOIN (SELECT * FROM ice UNION ALL SELECT * FROM oce) AS main ON union_data.main_id = main.id
        LEFT JOIN (SELECT * FROM ice_info UNION ALL SELECT * FROM oce_info) AS detail ON union_data.detail_id = detail.id
    )";

    // 拼接查询条件
    sql += queryConditionBuilder(query, params);

    // 执行统计查询
    return sqlSession->executeQueryNumerical(sql, params);
}

// 2. 分页查询收支明细（修复字段缺失、表关联、分页参数问题）
std::list<OtherIncomeExpenseDetailsReportViewDO> OtherIncomeExpenseDetailsReportDAO::selectWithPage(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query)
{
    SqlParams params;
    // 核心SQL：合并收入/支出数据，按DO字段顺序返回（严格匹配Mapper的11个字段）
    string sql = R"(
        SELECT 
            -- 1.id（主表ID）、2.type（0=收入，1=支出）、3.frame（所属组织）
            main.id, 
            CASE WHEN main.id IN (SELECT id FROM ice) THEN 0 ELSE 1 END AS type, 
            main.frame,
            -- 4.contact_unit（客户/供应商）、5.time（单据时间）、6.number（单据编号）
            IFNULL(main.customer, main.supplier), 
            main.time, 
            main.number,
            -- 7.iet（收支类别）、8.ice_total（收入金额）、9.oce_total（支出金额）
            detail.iet, 
            IFNULL((SELECT total FROM ice WHERE id = main.id), 0), 
            IFNULL((SELECT total FROM oce WHERE id = main.id), 0),
            -- 10.account（结算账户）、11.data（主表备注，优先取主表）
            main.account, 
            main.data
        FROM (
            -- 合并收入单、支出单的主表+详情表关联关系
            SELECT ice.id AS main_id, ice_info.id AS detail_id 
            FROM ice 
            LEFT JOIN ice_info ON ice.id = ice_info.pid 
            UNION ALL
            SELECT oce.id AS main_id, oce_info.id AS detail_id 
            FROM oce 
            LEFT JOIN oce_info ON oce.id = oce_info.pid
        ) AS union_data
        -- 关联统一主表（ice+oce）和统一详情表（ice_info+oce_info）
        LEFT JOIN (SELECT * FROM ice UNION ALL SELECT * FROM oce) AS main ON union_data.main_id = main.id
        LEFT JOIN (SELECT * FROM ice_info UNION ALL SELECT * FROM oce_info) AS detail ON union_data.detail_id = detail.id
    )";

    // 拼接查询条件
    sql += queryConditionBuilder(query, params);

	// 拼接排序：按单据时间倒序,主表ID倒序
    sql += " ORDER BY main.time DESC, main.id DESC ";

    // 拼接分页：使用参数化避免SQL注入（原字符串拼接有注入风险）
    // 校验分页参数（避免页码/页大小为0导致的SQL错误）
    int pageIndex = query->pageIndex < 1 ? 1 : query->pageIndex;
    int pageSize = query->pageSize < 1 ? 10 : query->pageSize;
    int offset = (pageIndex - 1) * pageSize;
    sql += " LIMIT ?, ?";
    SQLPARAMS_PUSH(params, "i", int, offset);
    SQLPARAMS_PUSH(params, "i", int, pageSize);

    // 执行查询（使用正确的Mapper映射）
    return sqlSession->executeQuery<OtherIncomeExpenseDetailsReportViewDO>(sql, OtherIncomeExpenseDetailsReportMapper(), params);
}


// 3. 按多条件组合查询（复用分页查询的SQL逻辑，去除分页限制）
std::list<OtherIncomeExpenseDetailsReportViewDO> OtherIncomeExpenseDetailsReportDAO::selectByCondition(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query)
{
    SqlParams params;
    // 复用分页查询的核心SQL，去除LIMIT分页
    string sql = R"(
        SELECT 
            main.id, 
            CASE WHEN main.id IN (SELECT id FROM ice) THEN 0 ELSE 1 END AS type, 
            main.frame,
            IFNULL(main.customer, main.supplier), 
            main.time, 
            main.number,
            detail.iet, 
            IFNULL((SELECT total FROM ice WHERE id = main.id), 0), 
            IFNULL((SELECT total FROM oce WHERE id = main.id), 0),
            main.account, 
            main.data
        FROM (
            SELECT ice.id AS main_id, ice_info.id AS detail_id 
            FROM ice 
            LEFT JOIN ice_info ON ice.id = ice_info.pid 
            UNION ALL
            SELECT oce.id AS main_id, oce_info.id AS detail_id 
            FROM oce 
            LEFT JOIN oce_info ON oce.id = oce_info.pid
        ) AS union_data
        LEFT JOIN (SELECT * FROM ice UNION ALL SELECT * FROM oce) AS main ON union_data.main_id = main.id
        LEFT JOIN (SELECT * FROM ice_info UNION ALL SELECT * FROM oce_info) AS detail ON union_data.detail_id = detail.id
    )";

    // 拼接条件
    sql += queryConditionBuilder(query, params);

    // 拼接排序按单据时间倒序, 主表ID倒序
    sql += " ORDER BY main.time DESC, main.id DESC";

    // 执行查询
    return sqlSession->executeQuery<OtherIncomeExpenseDetailsReportViewDO>(sql, OtherIncomeExpenseDetailsReportMapper(), params);
}
