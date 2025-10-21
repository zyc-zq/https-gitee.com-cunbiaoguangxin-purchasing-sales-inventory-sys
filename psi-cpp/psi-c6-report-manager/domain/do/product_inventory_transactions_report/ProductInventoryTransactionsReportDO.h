#pragma once
#ifndef _PRODUCT_INVENTORY_TRANSACTIONS_REPORT_DO_
#define _PRODUCT_INVENTORY_TRANSACTIONS_REPORT_DO_
#include "../DoInclude.h"

/*
* 采购付款表实体类
*/
class ProductInventoryTransactionsReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);

public:
	ProductInventoryTransactionsReportDO() : BaseDO("ProductInventoryTransactionsReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};

//给ProductInventoryTransactionsReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<ProductInventoryTransactionsReportDO> PtrPitrDO;

/*
采购付款表视图对象
*/
class ProductInventoryTransactionsReportViewDO : public ProductInventoryTransactionsReportDO
{
	//供应商
	MYSQL_SYNTHESIZE(string, seller, Seller);
	//单据编号
	MYSQL_SYNTHESIZE(string, number, Number);
	//起始日期
	MYSQL_SYNTHESIZE(string, start_date, Start_date);
	//结束日期
	MYSQL_SYNTHESIZE(string, nd_date, End_date);
	//核销状态
	MYSQL_SYNTHESIZE(string, verification_status, Verification_status);
	//单据类型
	MYSQL_SYNTHESIZE(string, bill_type, Bill_type);
};

typedef std::shared_ptr<ProductInventoryTransactionsReportViewDO> PtrPitrViewDO;

/*
采购付款表info视图对象
*/
class ProductInventoryTransactionsReportInfoViewDO : public ProductInventoryTransactionsReportDO
{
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
};

typedef std::shared_ptr<ProductInventoryTransactionsReportInfoViewDO> PtrPprInfoViewDO;

#endif // !_PRODUCT_INVENTORY_TRANSACTIONS_REPORT_DO_