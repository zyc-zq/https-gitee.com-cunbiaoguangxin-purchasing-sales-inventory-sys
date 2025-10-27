#pragma once

#include "InventoryBalanceReportDAO.h"
#include <sstream>
#include <iomanip>
#include <ctime>
#include <iostream>
#include "InventoryBalanceReportMapper.h"

// -----------------------------
// queryConditionBuilder
std::string InventoryBalanceReportDAO::queryConditionBuilder(const InventoryBalanceReportQuery::Wrapper& query, SqlParams& params)
{
	std::stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";

	// 商品名称筛选
	if (query->goods) {
		sqlCondition << " AND g.`name` LIKE ?";
		std::string goodsLike = "%" + query->goods.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, goodsLike);
	}

	// 仓库筛选（支持多仓库）
	if (query->warehouse && !query->warehouse->empty()) {
		sqlCondition << " AND s.`warehouse` IN (";
		auto warehouseList = query->warehouse;
		for (size_t i = 0; i < warehouseList->size(); ++i) {
			if (i > 0) sqlCondition << ",";
			sqlCondition << "?";
			SQLPARAMS_PUSH(params, "s", std::string, warehouseList[i]);
		}
		sqlCondition << ")";
	}

	// 时间筛选（查询指定时间点的库存）
	if (query->time) {
		sqlCondition << " AND s.`time` <= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->time.getValue("") + " 23:59:59");
	}

	return sqlCondition.str();
}

// -----------------------------
// selectWithPage：查询库存余额数据
std::list<InventoryBalanceReportViewDOPtr>
InventoryBalanceReportDAO::selectWithPage(const InventoryBalanceReportQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
{
	SqlParams params;

	// 构建 SQL 语句 - 计算每个商品的库存结余
	std::string sql =
		"SELECT "
		" g.name AS name, "                    // 商品名称
		" g.number AS number, "                // 商品编号
		" g.spec AS spec, "                    // 规格型号
		" g.unit AS unit, "                    // 单位
		" w.name AS warehouse, "               // 仓库名称
		" AVG(s.uct) AS price, "               // 平均单位成本
		" SUM(CASE WHEN s.direction = 1 THEN s.nums ELSE -s.nums END) AS nums, "  // 结余数量 = 入库 - 出库
		" SUM(CASE WHEN s.direction = 1 THEN s.bct ELSE -s.bct END) AS total_cost "  // 总成本 = 入库成本 - 出库成本
		"FROM summary s "
		"LEFT JOIN goods g ON g.id = s.goods "  // 关联商品表获取商品信息
		"LEFT JOIN warehouse w ON w.id = s.warehouse ";  // 关联仓库表获取仓库名称

	// 构建查询条件
	sql += queryConditionBuilder(query, params);

	// 分组和排序
	sql += " GROUP BY s.goods, s.warehouse ";
	sql += " HAVING nums > 0 ";  // 只显示有库存的商品
	sql += " ORDER BY g.name ASC, w.name ASC ";

	// 构建分页语句
	if (pageSize > 0) {
		sql += " LIMIT " + std::to_string(((pageIndex - 1) * pageSize)) + "," + std::to_string(pageSize);
	}

	return sqlSession->executeQuery<InventoryBalanceReportViewDOPtr>(sql, InventoryBalanceReportWrapperPtr(), params);
}