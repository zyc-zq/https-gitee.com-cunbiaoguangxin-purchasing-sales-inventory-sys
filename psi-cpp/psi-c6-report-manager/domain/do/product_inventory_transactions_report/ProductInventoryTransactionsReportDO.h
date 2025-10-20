/*
#pragma once
#ifndef _PRODUCTINVENTORYTRANSACTIONSREPORTDO_H
#define _PRODUCTINVENTORYTRANSACTIONSREPORTDO_H
#include "../DoInclude.h"

/*
* 销售明细表实体类
*/
class ProductInventoryTransactionsReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);
	//单据类型
	MYSQL_SYNTHESIZE(string, bill_type, BillType);
	//所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
	//供应商
	MYSQL_SYNTHESIZE(string, seller, Seller);
	//单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
	//单据编号
	MYSQL_SYNTHESIZE(string, number, Number);
	//单据金额
	MYSQL_SYNTHESIZE(double, amount_documents, Amount_documents);
	//实际金额
	MYSQL_SYNTHESIZE(double, actual_amount, Actual_amount);
	//单据付款
	MYSQL_SYNTHESIZE(double, bill_document, Bill_document);
	//应付款余额
	MYSQL_SYNTHESIZE(double, amount_payable, Amount_payable);
	//付款率
	MYSQL_SYNTHESIZE(double, rate_payment, Rate_payment);
	//核销状态
	MYSQL_SYNTHESIZE(string, verification_status, Verification_status);
	//备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
public:
	ProductInventoryTransactionsReportDO() : BaseDO("ProductInventoryTransactionsReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("bill_type", "s", bill_type);
		MYSQL_ADD_FIELD("frame", "s", frame);
		MYSQL_ADD_FIELD("seller", "s", seller);
		MYSQL_ADD_FIELD("time", "s", time);
		MYSQL_ADD_FIELD("number", "s", number);
		MYSQL_ADD_FIELD("amount_documents", "d", amount_documents);
		MYSQL_ADD_FIELD("actual_amount", "d", actual_amount);
		MYSQL_ADD_FIELD("bill_document", "d", bill_document);
		MYSQL_ADD_FIELD("amount_payable", "d", amount_payable);
		MYSQL_ADD_FIELD("rate_payment", "d", rate_payment);
		MYSQL_ADD_FIELD("verification_status", "s", verification_status);
		MYSQL_ADD_FIELD("data", "s", data);
	}
};

//给SalesDetailReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<ProductInventoryTransactionsReportDO> PtrSdrDO;

#endif // !_PRODUCTINVENTORYTRANSACTIONSREPORTDO_H
*/