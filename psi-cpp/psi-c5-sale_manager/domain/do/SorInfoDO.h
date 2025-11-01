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
	MYSQL_SYNTHESIZE(int, handle, Handle);


public:
	SorInfoDO() :BaseDO("sor_info")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD_PK("pid", "s", pid);
		MYSQL_ADD_FIELD_PK("goods", "s", goods);
		MYSQL_ADD_FIELD_PK("attr", "s", attr);
		MYSQL_ADD_FIELD_PK("unit", "s", unit);
		MYSQL_ADD_FIELD_PK("warehouse", "s", warehouse);
		MYSQL_ADD_FIELD_PK("price", "d", price);
		MYSQL_ADD_FIELD_PK("nums", "i", nums);
		MYSQL_ADD_FIELD_PK("discount", "d", discount);
		MYSQL_ADD_FIELD_PK("dsc", "d", dsc);
		MYSQL_ADD_FIELD_PK("total", "d", total);
		MYSQL_ADD_FIELD_PK("tax", "d", tax);
		MYSQL_ADD_FIELD_PK("tat", "d", tat);
		MYSQL_ADD_FIELD_PK("tpt", "d", tpt);
		MYSQL_ADD_FIELD_PK("data", "s", data);
		MYSQL_ADD_FIELD_PK("handle", "i", handle);

	}
};
typedef std::shared_ptr<SorInfoDO> PtrSorInfoDO;

#endif // !_SOR_DO_
