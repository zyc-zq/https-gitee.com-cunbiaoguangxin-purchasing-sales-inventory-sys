#include "stdafx.h"
#include "SalesOrderTrackingReportDAO.h"
#include "SalesOrderTrackingReportMapper.h"

#include <sstream>

// 条件构建器：修正字段名、补充表别名、调整时间范围逻辑、移除错误排序条件
std::string SalesOrderTrackingReportDAO::queryConditionBuilder(const SalesOrderTrackingReportQuery::Wrapper& query, SqlParams& params)
{
    std::stringstream sqlCondition;
    sqlCondition << " WHERE 1=1";  // 占位条件，便于拼接 AND

    // 1. 客户筛选（关联主表 sor，支持非空判断）
    if (query && query->customer)
    {
        std::string customerVal = query->customer.getValue("");
        if (!customerVal.empty())
        {
            sqlCondition << " AND sor.customer = ?";
            SQLPARAMS_PUSH(params, "s", std::string, customerVal);
        }
    }

    // 2. 商品名称筛选（关联子表 sor_info，修正为模糊匹配更符合业务）
    if (query && query->goods)
    {
        std::string goodsVal = query->goods.getValue("");
        if (!goodsVal.empty())
        {
            sqlCondition << " AND sor_info.goods LIKE ?";
            SQLPARAMS_PUSH(params, "s", std::string, "%" + goodsVal + "%");  // 模糊匹配商品名
        }
    }

    // 3. 单据编号筛选（关联主表 sor，精确匹配）
    if (query && query->number)
    {
        std::string numberVal = query->number.getValue("");
        if (!numberVal.empty())
        {
            sqlCondition << " AND sor.number = ?";
            SQLPARAMS_PUSH(params, "s", std::string, numberVal);
        }
    }

    // 4. 入库状态筛选（关联主表 sor，修正为“非默认值”才筛选）（0:未出库|1:部分出库|2:已出库|3:关闭）
    if (query && query->state)
    {
        int stateVal = query->state.getValue(-1);  // 默认-1表示不筛选
        if (stateVal != -1)
        {
            if (stateVal == 0)
            {
                std::string stateValue = "未出库";
                sqlCondition << " AND sor.state = ?";
				SQLPARAMS_PUSH(params, "s", std::string, stateValue);
            }
            else if (stateVal == 1)
            {
                std::string stateValue = "部分出库";
				sqlCondition << " AND sor.state = ?";
				SQLPARAMS_PUSH(params, "s", std::string, stateValue);
            }
            else if (stateVal == 2)
            {
				std::string stateValue = "已出库";
				sqlCondition << " AND sor.state = ?";
				SQLPARAMS_PUSH(params, "s", std::string, stateValue);
            }
            else
            {
                std::string stateValue = "关闭";
                sqlCondition << " AND sor.state = ?";
                SQLPARAMS_PUSH(params, "s", std::string, stateValue);
            }
        }
    }

    // 5. 单据时间范围筛选（修正字段名为 s.time，调整为“大于等于/小于等于”逻辑）
    if (query && query->order_start_time)
    {
        std::string startTimeVal = query->order_start_time.getValue("");
        if (!startTimeVal.empty())
        {
            sqlCondition << " AND sor.time >= ?";  // 开始时间：大于等于
            SQLPARAMS_PUSH(params, "s", std::string, startTimeVal);
        }
    }
    if (query && query->order_end_time)
    {
        std::string endTimeVal = query->order_end_time.getValue("");
        if (!endTimeVal.empty())
        {
            sqlCondition << " AND sor.time <= ?";  // 结束时间：小于等于
            SQLPARAMS_PUSH(params, "s", std::string, endTimeVal);
        }
    }

    // 6. 到货日期范围筛选（修正字段名为 s.arrival，同时间范围逻辑）
    if (query && query->arrival_start)
    {
        std::string arrivalStartVal = query->arrival_start.getValue("");
        if (!arrivalStartVal.empty())
        {
            sqlCondition << " AND sor.arrival >= ?";
            SQLPARAMS_PUSH(params, "s", std::string, arrivalStartVal);
        }
    }
    if (query && query->arrival_end)
    {
        std::string arrivalEndVal = query->arrival_end.getValue("");
        if (!arrivalEndVal.empty())
        {
            sqlCondition << " AND sor.arrival <= ?";
            SQLPARAMS_PUSH(params, "s", std::string, arrivalEndVal);
        }
    }

    // 7. 仓库筛选（关联子表 sor_info，修正为字符串类型匹配）
    if (query && query->warehouse)
    {
        string warehouseVal = query->warehouse.getValue("");  // 默认表示不筛选
        if (!warehouseVal.empty())
        {
            sqlCondition << " AND sor_info.warehouse = ?";
            SQLPARAMS_PUSH(params, "s", std::string, warehouseVal);
        }
    }

    // 8. 排序逻辑（根据 sort_type 动态生成，移除错误的“AND sort_type=?”条件）
    if (query && query->sort_type)
    {
        int sortType = query->sort_type.getValue(0);  // 0=单据排序（默认），1=商品排序
        if (sortType == 0)
        {
            // 单据排序：按单据时间降序，再按订单ID降序
            sqlCondition << " ORDER BY sor.time DESC, sor.id DESC";
        }
        else if (sortType == 1)
        {
            // 商品排序：按商品名称升序，再按单据时间降序
            sqlCondition << " ORDER BY sor_info.goods ASC, sor.time DESC";
        }
        else
        {
            // 未知排序类型，用默认单据排序
            sqlCondition << " ORDER BY sor.time DESC, sor.id DESC";
        }
    }
    else
    {
        // 未指定排序类型，默认按单据时间降序，再按订单ID降序
        sqlCondition << " ORDER BY sor.time DESC, sor.id DESC";
    }

    return sqlCondition.str();
}

// 统计符合条件的记录数（修正为关联主表+子表，避免明细重复计数）
uint64_t SalesOrderTrackingReportDAO::count(const SalesOrderTrackingReportQuery::Wrapper& query)
{
    SqlParams params;
    // 必须关联 sor 和 sor_info，用 DISTINCT 去重（一个订单对应多条明细）
    std::string sql = "SELECT COUNT(DISTINCT s.id) "
        "FROM sor s "
        "INNER JOIN sor_info si ON s.id = si.pid ";
    sql += queryConditionBuilder(query, params);

    // 执行查询，返回数值结果
    return sqlSession->executeQueryNumerical(sql, params);
}

// 分页查询（补充完整字段、关联表、修正分页逻辑）
std::list<SalesOrderTrackingReportViewDO> SalesOrderTrackingReportDAO::selectWithPage(const SalesOrderTrackingReportQuery::Wrapper& query)
{
    if (!query)
    {
        return {};  // Query 为空，返回空列表
    }

    SqlParams params;
    // 1. 基础 SQL：关联表+完整字段（包含 DO 所需的所有字段，尤其是计算字段）
    std::string sql = "SELECT "
        "s.id, s.frame, s.customer, "
        "DATE_FORMAT(s.time, '%Y-%m-%d %H:%i:%s') AS time, "  // 格式化时间为字符串
        "s.number, si.goods, si.attr, "
        "si.warehouse, si.unit, si.price, si.nums, "
        "si.total, s.state, "
        "(si.nums - si.handle) AS unstocked_quantity, "  // 计算未入库数量
        "((si.nums - si.handle) * si.tpt / si.nums) AS unstocked_amount, "  // 计算未入库金额
        "DATE_FORMAT(s.arrival, '%Y-%m-%d') AS arrival, "  // 格式化到货日期
        "si.data AS data, "  // 备注信息（对应 DO 的 data 字段）
        /*"si.discount, si.dsc, si.tax, si.tat, si.tpt "*/
        "FROM sor s "
        "INNER JOIN sor_info si ON s.id = si.pid ";

    // 2. 拼接条件（包含筛选和排序）
    sql += queryConditionBuilder(query, params);

    // 3. 分页逻辑：修正页码计算（PageQuery 页码从1开始，处理默认值）
    int pageIndex = query->pageIndex ? query->pageIndex.getValue(1) : 1;
    int pageSize = query->pageSize ? query->pageSize.getValue(20) : 20;
    int offset = (pageIndex - 1) * pageSize;
    sql += " LIMIT ?, ?";
    SQLPARAMS_PUSH(params, "i", int, offset);     // 偏移量
    SQLPARAMS_PUSH(params, "i", int, pageSize);   // 每页条数

    // 4. 执行查询，用 Mapper 映射结果
    return sqlSession->executeQuery<SalesOrderTrackingReportViewDO>(sql, SalesOrderTrackingReportMapper(), params);
}

// 多条件查询所有数据（无分页）
std::list<SalesOrderTrackingReportViewDO> SalesOrderTrackingReportDAO::selectByCondition(const SalesOrderTrackingReportQuery::Wrapper& query)
{
    SqlParams params;
    // 1. 基础 SQL：与分页查询一致，但无 LIMIT
    std::string sql = "SELECT "
        "s.id, s.frame, s.customer, "
        "DATE_FORMAT(s.time, '%Y-%m-%d %H:%i:%s') AS time, "
        "s.number, si.goods, si.attr, "
        "si.warehouse, si.unit, si.price, si.nums, "
        "si.total, s.state, "
        "(si.nums - si.handle) AS unstocked_quantity, "
        "((si.nums - si.handle) * si.tpt / si.nums) AS unstocked_amount, "
        "DATE_FORMAT(s.arrival, '%Y-%m-%d') AS arrival, "
        "si.data AS data, "
        /*"si.discount, si.dsc, si.tax, si.tat, si.tpt "*/
        "FROM sor s "
        "INNER JOIN sor_info si ON s.id = si.pid ";

    // 2. 拼接条件（筛选+排序）
    sql += queryConditionBuilder(query, params);

    // 3. 执行查询
    return sqlSession->executeQuery<SalesOrderTrackingReportViewDO>(sql, SalesOrderTrackingReportMapper(), params);
}