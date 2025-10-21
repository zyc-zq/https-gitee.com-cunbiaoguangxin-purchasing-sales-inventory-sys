#pragma once
#ifndef _PROCUREMENT_RANKING_DO_H_
#define _PROCUREMENT_RANKING_DO_H_

#include "../DoInclude.h"

/**
 * 采购排名报表数据对象
 */
class ProcurementRankingDO :public BaseDO
{
private:
	// 商品基础信息字段（来自goods表）
	MYSQL_SYNTHESIZE(string, id, Id);
	MYSQL_SYNTHESIZE(string, name, Name);
	MYSQL_SYNTHESIZE(string, py, Py);
	MYSQL_SYNTHESIZE(string, number, Number);
	MYSQL_SYNTHESIZE(string, spec, Spec);
	MYSQL_SYNTHESIZE(string, category, Category);
	MYSQL_SYNTHESIZE(string, brand, Brand);
	MYSQL_SYNTHESIZE(string, unit, Unit);
	MYSQL_SYNTHESIZE(double, buy, Buy);
	MYSQL_SYNTHESIZE(double, sell, Sell);
	MYSQL_SYNTHESIZE(string, code, Code);
	MYSQL_SYNTHESIZE(string, location, Location);
	MYSQL_SYNTHESIZE(double, stock, Stock);
	MYSQL_SYNTHESIZE(int, type, Type);
	MYSQL_SYNTHESIZE(string, data, Data);
	MYSQL_SYNTHESIZE(string, imgs, Imgs);
	MYSQL_SYNTHESIZE(string, details, Details);
	MYSQL_SYNTHESIZE(string, units, Units);
	MYSQL_SYNTHESIZE(string, strategy, Strategy);
	MYSQL_SYNTHESIZE(int, serial, Serial);
	MYSQL_SYNTHESIZE(int, batch, Batch);
	MYSQL_SYNTHESIZE(int, validity, Validity);
	MYSQL_SYNTHESIZE(int, protect, Protect);
	MYSQL_SYNTHESIZE(int, threshold, Threshold);
	MYSQL_SYNTHESIZE(string, more, More);

	// 采购统计字段（来自bor_info表）
	MYSQL_SYNTHESIZE(string, attr, Attr);
	MYSQL_SYNTHESIZE(string, unit, Unit);
	MYSQL_SYNTHESIZE(double, nums, Nums);
	MYSQL_SYNTHESIZE(double, dsc, Dsc);
	MYSQL_SYNTHESIZE(double, tat, Tat);
	MYSQL_SYNTHESIZE(double, tpt, Tpt);
	MYSQL_SYNTHESIZE(double, bct, Bct);
	MYSQL_SYNTHESIZE(double, uct, Uct);

public:
	ProcurementRankingDO() : BaseDO("procurement_ranking_view")
	{
		// 商品基础信息字段映射
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("name", "s", name);
		MYSQL_ADD_FIELD("py", "s", py);
		MYSQL_ADD_FIELD("number", "s", number);
		MYSQL_ADD_FIELD_NULLABLE("spec", "s", spec, true);
		MYSQL_ADD_FIELD("category", "s", category);
		MYSQL_ADD_FIELD_NULLABLE("brand", "s", brand, true);
		MYSQL_ADD_FIELD("unit", "s", unit);
		MYSQL_ADD_FIELD("buy", "d", buy);
		MYSQL_ADD_FIELD("sell", "d", sell);
		MYSQL_ADD_FIELD_NULLABLE("code", "s", code, true);
		MYSQL_ADD_FIELD_NULLABLE("location", "s", location, true);
		MYSQL_ADD_FIELD("stock", "d", stock);
		MYSQL_ADD_FIELD("type", "i", type);
		MYSQL_ADD_FIELD_NULLABLE("data", "s", data, true);
		MYSQL_ADD_FIELD_NULLABLE("imgs", "s", imgs, true);
		MYSQL_ADD_FIELD_NULLABLE("details", "s", details, true);
		MYSQL_ADD_FIELD_NULLABLE("units", "s", units, true);
		MYSQL_ADD_FIELD_NULLABLE("strategy", "s", strategy, true);
		MYSQL_ADD_FIELD("serial", "i", serial);
		MYSQL_ADD_FIELD("batch", "i", batch);
		MYSQL_ADD_FIELD("validity", "i", validity);
		MYSQL_ADD_FIELD("protect", "i", protect);
		MYSQL_ADD_FIELD("threshold", "i", threshold);
		MYSQL_ADD_FIELD("more", "s", more);

		// 采购统计字段映射
		MYSQL_ADD_FIELD_NULLABLE("attr", "s", attr, true);
		MYSQL_ADD_FIELD("unit", "s", unit);
		MYSQL_ADD_FIELD("nums", "d", nums);
		MYSQL_ADD_FIELD("dsc", "d", dsc);
		MYSQL_ADD_FIELD("tat", "d", tat);
		MYSQL_ADD_FIELD("tpt", "d", tpt);
		MYSQL_ADD_FIELD("bct", "d", bct);
		MYSQL_ADD_FIELD("uct", "d", uct);
	}
};

// 定义智能指针类型
typedef std::shared_ptr<ProcurementRankingDO> PtrProcurementRankingDO;

/**
 * 采购排名报表视图对象
 */
class ProcurementRankingViewDO : public ProcurementRankingDO {
private:
	// 排名相关扩展字段
	MYSQL_SYNTHESIZE(int, ranking, Ranking);
	MYSQL_SYNTHESIZE(int, totalSupplierCount, TotalSupplierCount);
	MYSQL_SYNTHESIZE(int, totalOrderCount, TotalOrderCount);
	MYSQL_SYNTHESIZE(datetime, firstPurchaseTime, FirstPurchaseTime);
	MYSQL_SYNTHESIZE(datetime, lastPurchaseTime, LastPurchaseTime);

public:
	ProcurementRankingViewDO() : ProcurementRankingDO()
	{
		// 扩展字段映射（这些字段通常通过SQL计算得出）
		MYSQL_ADD_FIELD("ranking", "i", ranking);
		MYSQL_ADD_FIELD_NULLABLE("total_supplier_count", "i", totalSupplierCount, true);
		MYSQL_ADD_FIELD_NULLABLE("total_order_count", "i", totalOrderCount, true);
		MYSQL_ADD_FIELD_NULLABLE("first_purchase_time", "dt", firstPurchaseTime, true);
		MYSQL_ADD_FIELD_NULLABLE("last_purchase_time", "dt", lastPurchaseTime, true);
	}
};

// 定义智能指针类型
typedef std::shared_ptr<ProcurementRankingViewDO> PtrProcurementRankingViewDO;

#endif // !_PROCUREMENT_RANKING_DO_H_