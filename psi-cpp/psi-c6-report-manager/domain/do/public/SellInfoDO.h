#pragma once
#ifndef _SELLINFODO_H_
#define _SELLINFODO_H_
#include "../DoInclude.h"

/**
 * 销售单详情DO
 */
class SellInfoDO :public BaseDO
{
	// 销售明细唯一标识
	MYSQL_SYNTHESIZE(string, id, Id);
	// 所属销售单ID（关联sell.id）
	MYSQL_SYNTHESIZE(string, pid, Pid);
	// 关联详情ID（SOR，如订单明细）
	MYSQL_SYNTHESIZE(string, source, Source);
	// 商品ID
	MYSQL_SYNTHESIZE(string, goods, Goods);
	// 商品辅助属性（颜色、尺寸等）
	MYSQL_SYNTHESIZE(string, attr, Attr);
	// 计量单位ID
	MYSQL_SYNTHESIZE(string, unit, Unit);
	// 发货仓库ID
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);
	// 商品批次号
	MYSQL_SYNTHESIZE(string, batch, Batch);
	// 生产日期
	MYSQL_SYNTHESIZE(string, mfd, Mfd);
	// 商品单价（不含税）
	MYSQL_SYNTHESIZE(double, price, Price);
	// 销售数量（支持小数）
	MYSQL_SYNTHESIZE(double, nums, Nums);
	// 商品序列号列表（多个用逗号分隔）
	MYSQL_SYNTHESIZE(string, serial, Serial);
	// 折扣率（百分比，如90.00=9折）
	MYSQL_SYNTHESIZE(double, discount, Discount);
	// 折扣额（单价×数量×折扣率）
	MYSQL_SYNTHESIZE(double, dsc, Dsc);
	// 金额（不含税，单价×数量-折扣额）
	MYSQL_SYNTHESIZE(double, total, Total);
	// 税率（百分比，如13.00=13%）
	MYSQL_SYNTHESIZE(double, tax, Tax);
	// 税额（金额×税率）
	MYSQL_SYNTHESIZE(double, tat, Tat);
	// 价税合计（金额+税额）
	MYSQL_SYNTHESIZE(double, tpt, Tpt);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
	// 退货数量
	MYSQL_SYNTHESIZE(double, retreat, Retreat);
public:
	SellInfoDO("sell_info") : BaseDO("sell_info")
	{
		// 主键字段（非空+主键）
		MYSQL_ADD_FIELD_PK("id", "s", id);
		// 建表时 NOT NULL 的字段（__NULL_ABLE__=false）
		MYSQL_ADD_FIELD_NULLABLE("pid", "s", pid, false);
		MYSQL_ADD_FIELD_NULLABLE("goods", "s", goods, false);
		MYSQL_ADD_FIELD_NULLABLE("unit", "s", unit, false);
		MYSQL_ADD_FIELD_NULLABLE("price", "d", price, false);
		MYSQL_ADD_FIELD_NULLABLE("nums", "d", nums, false);
		MYSQL_ADD_FIELD_NULLABLE("discount", "d", discount, false);
		MYSQL_ADD_FIELD_NULLABLE("dsc", "d", dsc, false);
		MYSQL_ADD_FIELD_NULLABLE("total", "d", total, false);
		MYSQL_ADD_FIELD_NULLABLE("tax", "d", tax, false);
		MYSQL_ADD_FIELD_NULLABLE("tat", "d", tat, false);
		MYSQL_ADD_FIELD_NULLABLE("tpt", "d", tpt, false);
		// 建表时允许为NULL的字段（__NULL_ABLE__=true）
		MYSQL_ADD_FIELD_NULLABLE("source", "s", source, true);
		MYSQL_ADD_FIELD_NULLABLE("attr", "s", attr, true);
		MYSQL_ADD_FIELD_NULLABLE("warehouse", "s", warehouse, true);
		MYSQL_ADD_FIELD_NULLABLE("batch", "s", batch, true);
		MYSQL_ADD_FIELD_NULLABLE("mfd", "dt", mfd, true);
		MYSQL_ADD_FIELD_NULLABLE("serial", "s", serial, true);
		MYSQL_ADD_FIELD_NULLABLE("data", "s", data, true);
		MYSQL_ADD_FIELD_NULLABLE("retreat", "d", retreat, true);
	}
};

// 定义一个智能指针别名方便使用
typedef std::shared_ptr<SellInfoDO> PtrSellInfoDO;

#endif // !_SELLINFODO_H_