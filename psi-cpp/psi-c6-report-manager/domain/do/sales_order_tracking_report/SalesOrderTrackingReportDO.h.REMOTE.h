#pragma once
#ifndef _SAMPLE_DO_
#define _SAMPLE_DO_
#include "../DoInclude.h"

/*
* 销售订单跟踪表实体类
*/
class SalesOrderTrackingReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);

public:
	SalesOrderTrackingReportDO() : BaseDO("SalesOrderTrackingReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};

//给SalesOrderTrackingReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<SalesOrderTrackingReportDO> PtrSotrDO;

/*
销售订单跟踪表视图对象
*/
class SalesOrderTrackingReportViewDO : public SalesOrderTrackingReportDO
{
	//所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
	//客户
	MYSQL_SYNTHESIZE(string, customer, Customer);
	//单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
	//单据编号
	MYSQL_SYNTHESIZE(string, number, Number);

	//金额
	MYSQL_SYNTHESIZE(double, total, Total);
	//入库状态 0未入库 1部分入库 2已入库
	MYSQL_SYNTHESIZE(string, state, State);
	////未入库数量
	//MYSQL_SYNTHESIZE(string, unstocked_quantity, Unstocked_quantity);
	////未入库金额
	//MYSQL_SYNTHESIZE(string, unstocked_amount, Unstocked_amount);
	//到货日期
	MYSQL_SYNTHESIZE(string, arrival, Arrival);
	//备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
};

//给SalesOrderTrackingReportViewDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<SalesOrderTrackingReportViewDO> PtrSotrViewDO;

/*
销售订单跟踪表info视图对象
*/
class SalesOrderTrackingReportInfoViewDO : public SalesOrderTrackingReportDO
{
	//商品名称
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
	//金额
	MYSQL_SYNTHESIZE(double, total, Total);

	////入库状态
	//MYSQL_SYNTHESIZE(string, state, State);
	////未入库数量
	//MYSQL_SYNTHESIZE(string, unstocked_quantity, Unstocked_quantity);
	////未入库金额
	//MYSQL_SYNTHESIZE(string, unstocked_amount, Unstocked_amount);
	////到货日期
	//MYSQL_SYNTHESIZE(string, arrival, Arrival);

	//备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
};

//给SalesOrderTrackingReportInfoViewDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<SalesOrderTrackingReportInfoViewDO> PtrSotrInfoViewDO;

#endif