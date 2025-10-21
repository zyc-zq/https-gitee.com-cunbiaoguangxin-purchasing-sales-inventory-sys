#pragma once
#ifndef _PURCHASE_PAYMENTS_REPORT_DO_
#define _PURCHASE_PAYMENTS_REPORT_DO_
#include "../DoInclude.h"

/*
* 商品收发明细表实体类
*/
class PurchasePaymentsReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);

public:
	PurchasePaymentsReportDO() : BaseDO("PurchasePaymentsReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};

//给PurchasePaymentsReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<PurchasePaymentsReportDO> PtrPprDO;

/*
商品收发明细表视图对象
*/
class PurchasePaymentsReportViewDO : public PurchasePaymentsReportDO
{
	//商品名称
	MYSQL_SYNTHESIZE(string, goods, Goods);
	//仓库信息
	MYSQL_SYNTHESIZE(string, warehouse_information, Warehouse_information);
	//起始日期
	MYSQL_SYNTHESIZE(string, start_date, Start_date);
	//结束日期
	MYSQL_SYNTHESIZE(string, nd_date, End_date);
	//单据类型
	MYSQL_SYNTHESIZE(string, bill_type, Bill_type);
};

typedef std::shared_ptr<ProcurementReportViewDO> PtrPprViewDO;

/*
商品收发明细表info视图对象
*/
class PurchasePaymentsReportInfoViewDO : public PurchasePaymentsReportDO
{
	//单据类型
	MYSQL_SYNTHESIZE(string, bill_type, Bill_type);
	//所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
	//往来单位
	MYSQL_SYNTHESIZE(string, associated_companies, Associated_companies);
	//单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
	//单据编号
	MYSQL_SYNTHESIZE(string, number, Number);
	//商品名称
	MYSQL_SYNTHESIZE(string, goods, Goods);
	//辅助属性
	MYSQL_SYNTHESIZE(string, attr, Attr);
	//仓库
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);
	//单位
	MYSQL_SYNTHESIZE(string, unit, Unit);
	//成本
	MYSQL_SYNTHESIZE(double, cost, Cost);
	//数量
	MYSQL_SYNTHESIZE(int, quantity, Quantity);
	//总成本
	MYSQL_SYNTHESIZE(double, tatal_cost, Tatal_cost);
	//入库
	MYSQL_SYNTHESIZE(string, stock_receipt, Stock_receipt);
	//出库
	MYSQL_SYNTHESIZE(string, stock_issue, Stock_issue);
	//汇总
	MYSQL_SYNTHESIZE(string, summary, Summary);
};

typedef std::shared_ptr<PurchasePaymentsReportInfoViewDO> PtrPprInfoViewDO;

#endif