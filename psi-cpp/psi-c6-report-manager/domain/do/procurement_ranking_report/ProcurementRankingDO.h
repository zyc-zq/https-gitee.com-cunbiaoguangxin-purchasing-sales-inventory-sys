#pragma once
#ifndef _PROCUREMENT_RANKING_DO_H_
#define _PROCUREMENT_RANKING_DO_H_

#include "../DoInclude.h"

/**
 * 采购排名报表数据对象
 * 映射数据库视图procurement_ranking_view，用于采购排行统计查询
 * 采用按需映射设计，只包含DTO展示所需的核心字段，提升查询性能
 * 数据来源：goods表 + bor_info表 + SQL聚合计算
 */
class ProcurementRankingDO :public BaseDO
{
private:
	// ==================== 商品基础信息字段 ====================
	// 来自goods表，用于商品识别和分类展示
	MYSQL_SYNTHESIZE(string, name, Name);    // 商品名称
	MYSQL_SYNTHESIZE(string, number, Number); // 商品编号
	MYSQL_SYNTHESIZE(string, spec, Spec);    // 规格型号

	// ==================== 采购排行统计字段 ====================
	// 来自bor_info表的聚合统计结果，用于排行展示和分析
	MYSQL_SYNTHESIZE(string, attr, Attr);    // 辅助属性（如颜色、尺寸等）
	MYSQL_SYNTHESIZE(string, unit, Unit);    // 计量单位
	MYSQL_SYNTHESIZE(double, nums, Nums);    // 采购总数量（汇总）
	MYSQL_SYNTHESIZE(double, dsc, Dsc);      // 总折扣额（汇总）
	MYSQL_SYNTHESIZE(double, tat, Tat);      // 总税额（汇总）
	MYSQL_SYNTHESIZE(double, tpt, Tpt);      // 价税合计（汇总，含税总金额）
	MYSQL_SYNTHESIZE(double, bct, Bct);      // 总成本（汇总，采购成本总和）
	MYSQL_SYNTHESIZE(double, uct, Uct);      // 单位成本（平均成本，通过计算得出）

public:
	/**
	 * 构造函数，初始化数据库字段映射
	 * 映射到procurement_ranking_view视图，该视图包含预计算的商品采购统计数据
	 */
	ProcurementRankingDO() : BaseDO("procurement_ranking_view")
	{
		// ==================== 商品基础信息字段映射 ====================
		// 对应视图中的商品信息字段
		MYSQL_ADD_FIELD("name", "s", name);                              // 商品名称（字符串类型）
		MYSQL_ADD_FIELD("number", "s", number);                          // 商品编号（字符串类型）
		MYSQL_ADD_FIELD_NULLABLE("spec", "s", spec, true);               // 规格型号（可空字段）

		// ==================== 采购统计字段映射 ====================
		// 对应视图中的统计计算字段
		MYSQL_ADD_FIELD_NULLABLE("attr", "s", attr, true);               // 辅助属性（可空字段）
		MYSQL_ADD_FIELD("unit", "s", unit);                              // 计量单位（字符串类型）
		MYSQL_ADD_FIELD("nums", "d", nums);                              // 采购总数量（双精度浮点数）
		MYSQL_ADD_FIELD("dsc", "d", dsc);                                // 总折扣额（双精度浮点数）
		MYSQL_ADD_FIELD("tat", "d", tat);                                // 总税额（双精度浮点数）
		MYSQL_ADD_FIELD("tpt", "d", tpt);                                // 价税合计（双精度浮点数）
		MYSQL_ADD_FIELD("bct", "d", bct);                                // 总成本（双精度浮点数）
		MYSQL_ADD_FIELD("uct", "d", uct);                                // 单位成本（双精度浮点数）
	}
};

// 定义智能指针类型
typedef std::shared_ptr<ProcurementRankingDO> PtrProcurementRankingDO;

/**
 * 采购排名报表视图对象
 * 继承自ProcurementRankingDO，添加排名和统计相关的扩展字段
 * 用于更高级的排行分析和统计功能，如排名位置、供应商数量统计等
 */
class ProcurementRankingViewDO : public ProcurementRankingDO {
private:
	// ==================== 排名相关扩展字段 ====================
	// 通过SQL计算得出的统计和排名信息
	MYSQL_SYNTHESIZE(int, ranking, Ranking);                          // 排名位置（按采购金额或数量排序）
	MYSQL_SYNTHESIZE(int, totalSupplierCount, TotalSupplierCount);    // 供应商总数统计
	MYSQL_SYNTHESIZE(int, totalOrderCount, TotalOrderCount);          // 订单总数统计
	MYSQL_SYNTHESIZE(datetime, firstPurchaseTime, FirstPurchaseTime); // 首次采购时间
	MYSQL_SYNTHESIZE(datetime, lastPurchaseTime, LastPurchaseTime);   // 最后采购时间

public:
	/**
	 * 构造函数，初始化扩展字段映射
	 * 继承基础字段映射，添加排名和统计分析所需的计算字段
	 */
	ProcurementRankingViewDO() : ProcurementRankingDO()
	{
		// ==================== 扩展字段映射 ====================
		// 这些字段通常通过SQL窗口函数或子查询计算得出
		MYSQL_ADD_FIELD("ranking", "i", ranking);                              // 排名（整数类型）
		MYSQL_ADD_FIELD_NULLABLE("total_supplier_count", "i", totalSupplierCount, true);    // 供应商总数（可空）
		MYSQL_ADD_FIELD_NULLABLE("total_order_count", "i", totalOrderCount, true);          // 订单总数（可空）
		MYSQL_ADD_FIELD_NULLABLE("first_purchase_time", "dt", firstPurchaseTime, true);     // 首次采购时间（可空日期时间）
		MYSQL_ADD_FIELD_NULLABLE("last_purchase_time", "dt", lastPurchaseTime, true);       // 最后采购时间（可空日期时间）
	}
};

// 定义智能指针类型
typedef std::shared_ptr<ProcurementRankingViewDO> PtrProcurementRankingViewDO;

#endif // !_PROCUREMENT_RANKING_DO_H_