#pragma once
#ifndef _SAMPLE_DO_
#define _SAMPLE_DO_
#include "../DoInclude.h"

/*
* 销售明细表实体类
*/
class ProcurementDetailReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);

public:
	ProcurementDetailReportDO() : BaseDO("SalesDetailReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};

//给SalesDetailReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<ProcurementDetailReportDO> PtrSdrDO;

/*
销售明细表视图对象
*/
class ProcurementReportViewDO : public ProcurementDetailReportDO
{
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
};

typedef std::shared_ptr<ProcurementReportViewDO> PtrSdrViewDO;

/*
销售明细表info视图对象
*/
class ProcurementDetailReportInfoViewDO : public ProcurementDetailReportDO
{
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
};

typedef std::shared_ptr<ProcurementDetailReportInfoViewDO> PtrSdrInfoViewDO;

#endif