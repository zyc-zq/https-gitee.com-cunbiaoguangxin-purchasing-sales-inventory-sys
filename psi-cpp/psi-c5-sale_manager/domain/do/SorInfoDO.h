#pragma once

#ifndef _SORINFO_DO_
#define _SORINFO_DO_
#include "DoInclude.h"

/*
	销售订单详情DO （对应数据库的sor_info表）
*/
class SorInfoDO : public BaseDO
{

	MYSQL_SYNTHESIZE(string, id, Id);
	MYSQL_SYNTHESIZE(string, pid, Pid);
	MYSQL_SYNTHESIZE(string, goods, Goods);
	MYSQL_SYNTHESIZE(string, attr, Attr);
	MYSQL_SYNTHESIZE(string, unit, Unit);
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);
	MYSQL_SYNTHESIZE(double, price, Price);
	MYSQL_SYNTHESIZE(int, nums, Nums);
	MYSQL_SYNTHESIZE(double, discount, Discount);
	MYSQL_SYNTHESIZE(double, dsc, Dsc);
	MYSQL_SYNTHESIZE(double, total, Total);
	MYSQL_SYNTHESIZE(double, tax, Tax);
	MYSQL_SYNTHESIZE(double, tat, Tat);
	MYSQL_SYNTHESIZE(double, tpt, Tpt);
	MYSQL_SYNTHESIZE(string, data, Data);
	MYSQL_SYNTHESIZE(double, handle, Handle);
	// 商品信息扩展，用于报表显示
	MYSQL_SYNTHESIZE(string, goodsName, GoodsName);
	MYSQL_SYNTHESIZE(string, spec, Spec);

public:
	SorInfoDO() :BaseDO("sor_info")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD_PK("pid", "s", pid);
		MYSQL_ADD_FIELD_PK("goods", "s", goods);
		MYSQL_ADD_FIELD_PK("attr", "s", attr);
		MYSQL_ADD_FIELD_PK("unit", "s", unit);
		MYSQL_ADD_FIELD_PK("warehouse", "s", warehouse);
		MYSQL_ADD_FIELD_PK("price", "i", price);
		MYSQL_ADD_FIELD_PK("nums", "i", nums);
		MYSQL_ADD_FIELD_PK("discount", "i", discount);
		MYSQL_ADD_FIELD_PK("dsc", "i", dsc);
		MYSQL_ADD_FIELD_PK("total", "i", total);
		MYSQL_ADD_FIELD_PK("tax", "i", tax);
		MYSQL_ADD_FIELD_PK("tat", "i", tat);
		MYSQL_ADD_FIELD_PK("tpt", "i", tpt);
		MYSQL_ADD_FIELD_PK("data", "s", this->data);
		MYSQL_ADD_FIELD_PK("handle", "i", handle);
		MYSQL_ADD_FIELD_PK("goodsName", "s", goodsName);
		MYSQL_ADD_FIELD_PK("spec", "s", spec);	}
};
typedef std::shared_ptr<SorInfoDO> PtrSorInfoDO;

#endif 
