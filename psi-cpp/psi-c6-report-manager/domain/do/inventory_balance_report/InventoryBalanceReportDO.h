#pragma once

#ifndef INVENTORY_BALANCE_REPORT_DO_H
#define INVENTORY_BALANCE_REPORT_DO_H

#include "../DoInclude.h"

/**
 * 商品库存余额报表视图类    ---DO类用于数据库映射，进行了之前DTO嵌套的扁平化处理
 */
class InventoryBalanceReportViewDO : public BaseDO
{
	// 商品名称
	MYSQL_SYNTHESIZE(string, name, Name);
	// 商品编号
	MYSQL_SYNTHESIZE(string, number, Number);
	// 规格型号
	MYSQL_SYNTHESIZE(string, spec, Spec);
	// 单位
	MYSQL_SYNTHESIZE(string, unit, Unit);
	// 所属仓库
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);
	// 成本价（单价）
	MYSQL_SYNTHESIZE(double, price, Price);
	// 数量
	MYSQL_SYNTHESIZE(double, nums, Nums);
	// 总成本
	MYSQL_SYNTHESIZE(double, total_cost, TotalCost);

public:
	// 构造函数
	InventoryBalanceReportViewDO() : BaseDO(std::string("")) {}
};

// 定义一个智能指针别名方便使用
typedef std::shared_ptr<InventoryBalanceReportViewDO> InventoryBalanceReportViewDOPtr;

#endif // INVENTORY_BALANCE_REPORT_DO_H