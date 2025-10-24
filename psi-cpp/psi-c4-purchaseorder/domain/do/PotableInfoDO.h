#pragma once
#ifndef _POTABLE_INFO_DO_
#define _POTABLE_INFO_DO_
#include "./DoInclude.h"

//采购单数据库实体类
class PotableInfoDo :public BaseDO
{
	//商品名称
	MYSQL_SYNTHESIZE(string, name, Name);
	//辅助属性
	MYSQL_SYNTHESIZE(string,attr,Attr);

	//单位
	MYSQL_SYNTHESIZE(string,unit, Unit);


	//仓库
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);

	//单价
	MYSQL_SYNTHESIZE(double, price, Price);

	//数量
	MYSQL_SYNTHESIZE(double,nums,Nums);

	//折扣率
	MYSQL_SYNTHESIZE(double, discount, Discount);


	//折扣额
	MYSQL_SYNTHESIZE(double, dsc, Dsc);

	//金额
	MYSQL_SYNTHESIZE(double, total, Total);

	//备注信息
	MYSQL_SYNTHESIZE(string, data, Data);

public:
	PotableInfoDo() :BaseDO("potableInfo")
	{
		MYSQL_ADD_FIELD("name", "s", name);
		MYSQL_ADD_FIELD("attr", "s", attr);
		MYSQL_ADD_FIELD("unit", "s", unit);
		MYSQL_ADD_FIELD("warehouse", "s", warehouse);
		MYSQL_ADD_FIELD("price", "d", price);
		MYSQL_ADD_FIELD("nums", "d", nums);
		MYSQL_ADD_FIELD("discount", "d", discount);
		MYSQL_ADD_FIELD("dsc", "d", dsc);
		MYSQL_ADD_FIELD("total", "d", total);
		MYSQL_ADD_FIELD("data", "s", data);
	}

};
#endif
