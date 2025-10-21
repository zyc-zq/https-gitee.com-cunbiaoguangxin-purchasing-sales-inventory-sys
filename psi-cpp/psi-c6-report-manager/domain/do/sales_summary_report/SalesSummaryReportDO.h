#pragma once
#ifndef _SAMPLE_DO_
#define _SAMPLE_DO_
#include "../DoInclude.h"

/*
* 销售汇总表实体类
*/
class SalesSummaryReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);

public:
	SalesSummaryReportDO() : BaseDO("SalesSummaryReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};

//给SalesSummaryReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<SalesSummaryReportDO> PtrSsrDO;

/*
销售汇总表视图对象
*/
class SalesSummaryReportViewDO : public SalesSummaryReportDO
{
	//商品名称
	MYSQL_SYNTHESIZE(string, goods, Goods);
	//辅助属性
	MYSQL_SYNTHESIZE(string, attr, Attr);
	//仓库
	MYSQL_SYNTHESIZE(string, warehousr, Warehouse);
	//单位
	MYSQL_SYNTHESIZE(string, unit, Unit);
	//销售单单价
	MYSQL_SYNTHESIZE(string, saleprice, SalePrice);
	//销售单数量
	MYSQL_SYNTHESIZE(string, saleamount, SaleAmount);
	//销售单金额
	MYSQL_SYNTHESIZE(string, salesum, SaleSum);
	//销售单退货单单价
	MYSQL_SYNTHESIZE(string, returnprice, ReturnPrice);
	//销售退货单数量		 
	MYSQL_SYNTHESIZE(string, returnamount, ReturnAmount);
	//销售退货单金额		
	MYSQL_SYNTHESIZE(string, returnsum, ReturnSum);
	//汇总数量
	MYSQL_SYNTHESIZE(string, summaryamount, SummaryAmount);
	//汇总金额
	MYSQL_SYNTHESIZE(string, summarysum, SummarySum);
};

typedef std::shared_ptr<SalesSummaryReportViewDO> PtrSsrViewDO;


#endif#pragma once
