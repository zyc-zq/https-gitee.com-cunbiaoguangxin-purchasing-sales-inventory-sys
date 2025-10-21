#pragma once
#ifndef _SAMPLE_DO2_
#define _SAMPLE_DO2_
#include "../DoInclude.h"

/*
* 其他收支明细表实体类
*/
class OtherIncomeExpenseDetailsReportDO : public BaseDO
{
	//编号
	MYSQL_SYNTHESIZE(string, id, Id);

public:
	OtherIncomeExpenseDetailsReportDO() : BaseDO("OtherIncomeExpenseDetailsReportDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};

//给OtherIncomeExpenseDetailsReportDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<OtherIncomeExpenseDetailsReportDO> PtrOiedrDO;

/*
其他收支明细表视图对象
*/
class OtherIncomeExpenseDetailsReportViewDO : public OtherIncomeExpenseDetailsReportDO
{
	//单据类型（ice其他收入表和oce其他支出表,自定义字段名type） 0其他收入单 1其他支出单
	MYSQL_SYNTHESIZE(int, type, Type);
	//所属组织（ice.frame、oce.frame）
	MYSQL_SYNTHESIZE(string, frame, Frame);
	//往来单位（ice.customer（收入单客户）、oce.supplier（支出单供应商）自定义字段名contact_unit）
	MYSQL_SYNTHESIZE(string, contact_unit, ContactUnit);
	//单据时间（ice.time、oce.time）
	MYSQL_SYNTHESIZE(string, time, Time);
	//单据编号（ice.number、oce.number）
	MYSQL_SYNTHESIZE(string, number, Number);
	//总收入（ice.total（总收入）、oce.total（总支出））
	MYSQL_SYNTHESIZE(double, ice_total, IceTotal);
	//总支出
	MYSQL_SYNTHESIZE(double, oce_total, OceTotal);
	////实收实付（ice.money（实收）、oce.money（实付））
	//MYSQL_SYNTHESIZE(string, money, Money);
	//结算账户（ice.account、oce.account）
	MYSQL_SYNTHESIZE(string, account, Account);
	//备注信息（ice.data、oce.data）
	MYSQL_SYNTHESIZE(string, data, Data);
};

//给OtherIncomeExpenseDetailsReportViewDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<OtherIncomeExpenseDetailsReportViewDO> PtrOiedrViewDO;

/*
其他收支明细表info视图对象
*/
class OtherIncomeExpenseDetailsReportInfoViewDO : public OtherIncomeExpenseDetailsReportDO
{
	//收支类别（ice_info.iet、oce_info.iet） 有所有已有的收支类别供选择
	MYSQL_SYNTHESIZE(int, iet, Iet);
	//备注信息（ice_info.data、oce_info.data）
	MYSQL_SYNTHESIZE(string, data, Data);
};

//给OtherIncomeExpenseDetailsReportInfoViewDO智能指针设定一个别名，方便使用
typedef std::shared_ptr<OtherIncomeExpenseDetailsReportInfoViewDO> PtrOiedrInfoViewDO;

#endif