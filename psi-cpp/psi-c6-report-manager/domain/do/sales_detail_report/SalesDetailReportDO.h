#pragma once
#ifndef _SAMPLE_DO_
#define _SAMPLE_DO_
#include "../DoInclude.h"

/*
* 销售明细表实体类
*/
class SalesDetailReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);
	//单据类型
	MYSQL_SYNTHESIZE(string, bill_type, BillType);
	//所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
	//客户
	MYSQL_SYNTHESIZE(string, customer, Customer);
	//单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
	//单据编号
	MYSQL_SYNTHESIZE(string, number, Number);
	//商品名称--
	MYSQL_SYNTHESIZE(string, goods, Goods);
	//辅助属性
	MYSQL_SYNTHESIZE(string, attr, Attr);
	//仓库
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);
	//单位(个)
	MYSQL_SYNTHESIZE(string, unit, Unit);
	//单价
	MYSQL_SYNTHESIZE(double, price, Price);
	//数量
	MYSQL_SYNTHESIZE(double, nums, Nums);
	//折扣额
	MYSQL_SYNTHESIZE(double, dsc, Dsc);
	//金额
	MYSQL_SYNTHESIZE(double, total, Total);
	//税额
	MYSQL_SYNTHESIZE(double, tat, Tat);
	//价额统计
	MYSQL_SYNTHESIZE(double, tpt, Tpt);
	//备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
public:
	SalesDetailReportDO() : BaseDO("SalesDetailReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("bill_type", "s", bill_type);
		MYSQL_ADD_FIELD("frame", "s", frame);
		MYSQL_ADD_FIELD("customer", "s", customer);
		MYSQL_ADD_FIELD("time", "s", time);
		MYSQL_ADD_FIELD("number", "s", number);
		MYSQL_ADD_FIELD("goods", "s", goods);
		MYSQL_ADD_FIELD("attr", "s", attr);
		MYSQL_ADD_FIELD("warehouse", "s", warehouse);
		MYSQL_ADD_FIELD("unit", "s", unit);
		MYSQL_ADD_FIELD("price", "d", price);
		MYSQL_ADD_FIELD("nums", "d", nums);
		MYSQL_ADD_FIELD("dsc", "d", dsc);
		MYSQL_ADD_FIELD("total", "d", total);
		MYSQL_ADD_FIELD("tat", "d", tat);
		MYSQL_ADD_FIELD("tpt", "d", tpt);
		MYSQL_ADD_FIELD("data", "s", data);
	}
};

//给SalesDetailReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<SalesDetailReportDO> PtrSdrDO;

#endif