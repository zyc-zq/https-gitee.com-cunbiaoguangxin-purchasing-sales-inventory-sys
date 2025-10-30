#include "GoodsSummaryReportDAO.h"
#include "stdafx.h"
#include "GoodsSummaryReportMapper.h"
/*
@author: WEI伦
@date: 2025/10/26
*/

std::list<PtrGoodSummaryReportViewDO> GoodsSummaryReportDAO::selectWithPage(const GoodsSummaryReportQuery::Wrapper& query) {
	stringstream sql;
	sql << R"(
		SELECT
			goods.name,
			warehouse.name as warehouse,
			goods.number,
			goods.spec,
			goods.unit,

			-- 汇总
			IFNULL(buy_info.uns, 0) + IFNULL(sre_info.uns, 0) + IFNULL(entry_info.uns, 0) + IFNULL(swap_enter_info.uns, 0)
			- IFNULL(bre_info.uns, 0) - IFNULL(sell_info.uns, 0) - IFNULL(extry_info.uns, 0) - IFNULL(swap_out_info.uns, 0) as sum_uns,
			IFNULL(buy_info.bct, 0) + IFNULL(sre_info.bct, 0) + IFNULL(entry_info.bct, 0) + IFNULL(swap_enter_info.bct, 0)
			- IFNULL(bre_info.bct, 0) - IFNULL(sell_info.bct, 0) - IFNULL(extry_info.bct, 0) - IFNULL(swap_out_info.bct, 0) as sum_bct,
			0 as sum_uct,

			-- 期初数据（通过room_info计算期初库存）
			IFNULL(room_state.uct, 0) as state_uct,
			IFNULL(room_state.uns, 0) as state_uns,
			IFNULL(room_state.bct, 0) as state_bct,

			-- 采购单数据
			IFNULL(buy_info.uct, 0) as buy_uct,
			IFNULL(buy_info.uns, 0) as buy_uns,
			IFNULL(buy_info.bct, 0) as buy_bct,

			-- 采购退货单据
			IFNULL(bre_info.uct, 0) as bre_uct,
			IFNULL(bre_info.uns, 0) as bre_uns,
			IFNULL(bre_info.bct, 0) as bre_bct,

			-- 销售单据
			IFNULL(sell_info.uct, 0) as sell_uct,
			IFNULL(sell_info.uns, 0) as sell_uns,
			IFNULL(sell_info.bct, 0) as sell_bct,

			-- 销售退货单据
			IFNULL(sre_info.uct, 0) as sre_uct,
			IFNULL(sre_info.uns, 0) as sre_uns,
			IFNULL(sre_info.bct, 0) as sre_bct,

			-- 调拨出
			IFNULL(swap_out_info.uct, 0) as swap_out_uct,
			IFNULL(swap_out_info.uns, 0) as swap_out_uns,
			IFNULL(swap_out_info.bct, 0) as swap_out_bct,

			-- 调拨入
			IFNULL(swap_enter_info.uct, 0) as swap_enter_uct,
			IFNULL(swap_enter_info.uns, 0) as swap_enter_uns,
			IFNULL(swap_enter_info.bct, 0) as swap_enter_bct,

			-- 其它入
			IFNULL(entry_info.uct, 0) as entry_uct,
			IFNULL(entry_info.uns, 0) as entry_uns,
			IFNULL(entry_info.bct, 0) as entry_bct,

			-- 其它出
			IFNULL(extry_info.uct, 0) as extry_uct,
			IFNULL(extry_info.uns, 0) as extry_uns,
			IFNULL(extry_info.bct, 0) as extry_bct
		FROM goods
		LEFT JOIN room ON goods.id = room.goods
		LEFT JOIN warehouse ON room.warehouse = warehouse.id
		LEFT JOIN (
			SELECT goods, warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM buy_info
			GROUP BY goods, warehouse
		) buy_info ON goods.id = buy_info.goods AND room.warehouse = buy_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM bre_info
			GROUP BY goods, warehouse
		) bre_info ON goods.id = bre_info.goods AND room.warehouse = bre_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM sell_info
			GROUP BY goods, warehouse
		) sell_info ON goods.id = sell_info.goods AND room.warehouse = sell_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM sre_info
			GROUP BY goods, warehouse
		) sre_info ON goods.id = sre_info.goods AND room.warehouse = sre_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM swap_info
			GROUP BY goods, warehouse
		) swap_out_info ON goods.id = swap_out_info.goods AND room.warehouse = swap_out_info.warehouse
		LEFT JOIN (
			SELECT goods, storehouse as warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM swap_info
			GROUP BY goods, storehouse
		) swap_enter_info ON goods.id = swap_enter_info.goods AND room.warehouse = swap_enter_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM entry_info
			GROUP BY goods, warehouse
		) entry_info ON goods.id = entry_info.goods AND room.warehouse = entry_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse, IFNULL(SUM(price * nums) / NULLIF(SUM(nums), 0), 0) as uct, SUM(nums) as uns, SUM(price * nums) as bct
			FROM extry_info
			GROUP BY goods, warehouse
		) extry_info ON goods.id = extry_info.goods AND room.warehouse = extry_info.warehouse
		LEFT JOIN (
			SELECT room.goods, room.warehouse,
				   IFNULL(SUM(CASE WHEN room_info.direction = 1 THEN room_info.price * room_info.nums ELSE 0 END) /
						NULLIF(SUM(CASE WHEN room_info.direction = 1 THEN room_info.nums ELSE 0 END), 0), 0) as uct,
				   SUM(CASE WHEN room_info.direction = 1 THEN room_info.nums ELSE 0 END) -
				   SUM(CASE WHEN room_info.direction = 0 THEN room_info.nums ELSE 0 END) as uns,
				   SUM(CASE WHEN room_info.direction = 1 THEN room_info.price * room_info.nums ELSE 0 END) -
				   SUM(CASE WHEN room_info.direction = 0 THEN room_info.price * room_info.nums ELSE 0 END) as bct
			FROM room_info
			INNER JOIN room ON room_info.pid = room.id
			{OPENING_BALANCE_TIME_CONDITION}
			GROUP BY room.goods, room.warehouse
		) room_state ON goods.id = room_state.goods AND room.warehouse = room_state.warehouse
			)";

	//构建查询条件
	SqlParams params;
	string whereClause = queryConditionBuilder(query, params);
	sql << whereClause;
	// 添加分页
	if (query->pageIndex && query->pageSize) {
		int pageIndex = query->pageIndex.getValue(1);
		int pageSize = query->pageSize.getValue(20);
		int offset = (pageIndex - 1) * pageSize;

		sql << " LIMIT ?, ?";
		SQLPARAMS_PUSH(params, "i", int, offset);
		SQLPARAMS_PUSH(params, "i", int, pageSize);
	}

	// 替换期初余额时间条件占位符
	string finalSql = sql.str();
	string openingTimeCondition = buildOpeningBalanceTimeCondition(query, params);

	// 替换占位符
	size_t pos = finalSql.find("{OPENING_BALANCE_TIME_CONDITION}");
	if (pos != string::npos) {
		finalSql.replace(pos, strlen("{OPENING_BALANCE_TIME_CONDITION}"), openingTimeCondition);
	}



	// 执行查询结果
	return sqlSession->executeQuery<PtrGoodSummaryReportViewDO>(finalSql, GoodsSummaryReportMapper(), params);
}

std::string GoodsSummaryReportDAO::queryConditionBuilder(const GoodsSummaryReportQuery::Wrapper& query, SqlParams& params) {
	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";

	// 商品名称筛选
	if (query->goods && !query->goods.getValue("").empty()) {
		sqlCondition << " AND goods.name LIKE ?";
		std::string goodsParam = "%" + query->goods.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, goodsParam);
	}

	//// 仓库筛选
	//if (query->warehouse && !query->warehouse.get()->empty()) {
	//	sqlCondition << " AND warehouse.name IN (";
	//	auto warehouseList = query->warehouse.get();
	//	for (size_t i = 0; i < warehouseList->size(); ++i) {
	//		if (i > 0) sqlCondition << ",";
	//		sqlCondition << "?";
	//		SQLPARAMS_PUSH(params, "s", std::string, warehouseList[i]);
	//	}
	//	sqlCondition << ")";
	//}

	// 添加时间条件
	addBusinessTimeConditions(query, params, sqlCondition);

	return sqlCondition.str();
}

// 添加业务数据时间条件
void GoodsSummaryReportDAO::addBusinessTimeConditions(const GoodsSummaryReportQuery::Wrapper& query, SqlParams& params, stringstream& sqlCondition) {
	if (!query->startTime && !query->endTime) {
		return; // 没有时间条件，直接返回
	}

	stringstream timeCondition;
	timeCondition << " AND goods.id IN (";

	// 构建所有业务数据联合查询
	timeCondition << "SELECT goods FROM (";

	// 采购单 (buy)
	timeCondition << "SELECT DISTINCT bi.goods FROM buy_info bi INNER JOIN buy b ON bi.pid = b.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE b.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND b.time <= ?";
		} else {
			timeCondition << " WHERE b.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << " UNION ";

	// 采购退货单 (bre)
	timeCondition << "SELECT DISTINCT bri.goods FROM bre_info bri INNER JOIN bre br ON bri.pid = br.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE br.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND br.time <= ?";
		} else {
			timeCondition << " WHERE br.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << " UNION ";

	// 销售订单 (sor)
	timeCondition << "SELECT DISTINCT soi.goods FROM sor_info soi INNER JOIN sor so ON soi.pid = so.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE so.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND so.time <= ?";
		} else {
			timeCondition << " WHERE so.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << " UNION ";

	// 销售单 (sell)
	timeCondition << "SELECT DISTINCT si.goods FROM sell_info si INNER JOIN sell se ON si.pid = se.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE se.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND se.time <= ?";
		} else {
			timeCondition << " WHERE se.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << " UNION ";

	// 销售退货单 (sre)
	timeCondition << "SELECT DISTINCT sri.goods FROM sre_info sri INNER JOIN sre sr ON sri.pid = sr.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE sr.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND sr.time <= ?";
		} else {
			timeCondition << " WHERE sr.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << " UNION ";

	// 调拨单 (swap)
	timeCondition << "SELECT DISTINCT swi.goods FROM swap_info swi INNER JOIN swap sw ON swi.pid = sw.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE sw.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND sw.time <= ?";
		} else {
			timeCondition << " WHERE sw.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << " UNION ";

	// 其它入库单 (entry)
	timeCondition << "SELECT DISTINCT ei.goods FROM entry_info ei INNER JOIN entry en ON ei.pid = en.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE en.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND en.time <= ?";
		} else {
			timeCondition << " WHERE en.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << " UNION ";

	// 其它出库单 (extry)
	timeCondition << "SELECT DISTINCT exi.goods FROM extry_info exi INNER JOIN extry ex ON exi.pid = ex.id";
	if (query->startTime && !query->startTime.getValue("").empty()) {
		timeCondition << " WHERE ex.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	}
	if (query->endTime && !query->endTime.getValue("").empty()) {
		if (query->startTime && !query->startTime.getValue("").empty()) {
			timeCondition << " AND ex.time <= ?";
		} else {
			timeCondition << " WHERE ex.time <= ?";
		}
		SQLPARAMS_PUSH(params, "s", std::string, query->endTime.getValue(""));
	}

	timeCondition << ") AS all_business_goods)";

	sqlCondition << timeCondition.str();
}

// 构建期初余额时间条件（暂时不支持）
std::string GoodsSummaryReportDAO::buildOpeningBalanceTimeCondition(const GoodsSummaryReportQuery::Wrapper& query, SqlParams& params) {
	stringstream condition;

	// 期初余额时间条件：room_info.time < startTime
	// 注意：如果要计算期初余额，必须指定开始时间，否则期初余额为0
	if (query->startTime && !query->startTime.getValue("").empty()) {
		condition << " WHERE room_info.time < ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->startTime.getValue(""));
	} else {
		condition << " WHERE 1=0"; // 如果没有指定开始时间，显示期初余额为0
	}

	return condition.str();
}

uint64_t GoodsSummaryReportDAO::getCount(const GoodsSummaryReportQuery::Wrapper& query)
{
	SqlParams params;
	stringstream sql;
	sql << R"(
		SELECT COUNT(*)
		FROM goods
		LEFT JOIN room ON goods.id = room.goods
		LEFT JOIN warehouse ON room.warehouse = warehouse.id
		LEFT JOIN (
			SELECT goods, warehouse FROM buy_info GROUP BY goods, warehouse
		) buy_info ON goods.id = buy_info.goods AND room.warehouse = buy_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse FROM bre_info GROUP BY goods, warehouse
		) bre_info ON goods.id = bre_info.goods AND room.warehouse = bre_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse FROM sell_info GROUP BY goods, warehouse
		) sell_info ON goods.id = sell_info.goods AND room.warehouse = sell_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse FROM sre_info GROUP BY goods, warehouse
		) sre_info ON goods.id = sre_info.goods AND room.warehouse = sre_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse FROM swap_info GROUP BY goods, warehouse
		) swap_out_info ON goods.id = swap_out_info.goods AND room.warehouse = swap_out_info.warehouse
		LEFT JOIN (
			SELECT goods, storehouse as warehouse FROM swap_info GROUP BY goods, storehouse
		) swap_enter_info ON goods.id = swap_enter_info.goods AND room.warehouse = swap_enter_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse FROM entry_info GROUP BY goods, warehouse
		) entry_info ON goods.id = entry_info.goods AND room.warehouse = entry_info.warehouse
		LEFT JOIN (
			SELECT goods, warehouse FROM extry_info GROUP BY goods, warehouse
		) extry_info ON goods.id = extry_info.goods AND room.warehouse = extry_info.warehouse
		LEFT JOIN (
			SELECT room.goods, room.warehouse,
				   IFNULL(SUM(CASE WHEN room_info.direction = 1 THEN room_info.price * room_info.nums ELSE 0 END) /
						NULLIF(SUM(CASE WHEN room_info.direction = 1 THEN room_info.nums ELSE 0 END), 0), 0) as uct,
				   SUM(CASE WHEN room_info.direction = 1 THEN room_info.nums ELSE 0 END) -
				   SUM(CASE WHEN room_info.direction = 0 THEN room_info.nums ELSE 0 END) as uns,
				   SUM(CASE WHEN room_info.direction = 1 THEN room_info.price * room_info.nums ELSE 0 END) -
				   SUM(CASE WHEN room_info.direction = 0 THEN room_info.price * room_info.nums ELSE 0 END) as bct
			FROM room_info
			INNER JOIN room ON room_info.pid = room.id
			{OPENING_BALANCE_TIME_CONDITION}
			GROUP BY room.goods, room.warehouse
		) room_state ON goods.id = room_state.goods AND room.warehouse = room_state.warehouse
			)";

	// 添加查询条件
	sql << queryConditionBuilder(query, params);

	// 替换期初余额时间条件占位符
	string finalCountSql = sql.str();
	string openingTimeCondition = buildOpeningBalanceTimeCondition(query, params);

	// 替换占位符
	size_t pos = finalCountSql.find("{OPENING_BALANCE_TIME_CONDITION}");
	if (pos != string::npos) {
		finalCountSql.replace(pos, strlen("{OPENING_BALANCE_TIME_CONDITION}"), openingTimeCondition);
	}
	// 返回查询结果
	return sqlSession->executeQueryNumerical(finalCountSql, params);
}