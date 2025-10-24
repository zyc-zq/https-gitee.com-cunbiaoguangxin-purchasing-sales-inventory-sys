#pragma once
#ifndef _POTABLE_DO_
#define _POTABLE_DO_
#include "./DoInclude.h"

//采购单数据库实体类
class PotableDo :public BaseDO
{
	//id
	MYSQL_SYNTHESIZE(string, id,Id);
	//所属组织
	MYSQL_SYNTHESIZE(string, frame,Frame);

	//单据编号
	MYSQL_SYNTHESIZE(string, number,Number);


	//供应商
	MYSQL_SYNTHESIZE(string, supplier,Supplier);

	//制单人
	MYSQL_SYNTHESIZE(string, user,User);

	//单据时间
	MYSQL_SYNTHESIZE(string, time,Time);

	//单据金额
	MYSQL_SYNTHESIZE(double, total,Total);


	//实际金额
	MYSQL_SYNTHESIZE(double, actual,Actual);

	//实付金额
	MYSQL_SYNTHESIZE(double, money,Money);

	//单据费用
	MYSQL_SYNTHESIZE(double, cost,Cost);


	//关联人员
	MYSQL_SYNTHESIZE(string, people,People);

	//审核状态(0:未审核,1:已审核)
	MYSQL_SYNTHESIZE(int, examine,Examine);

	//核销状态(0:未核销,1:部分核销,2：已核销)
	MYSQL_SYNTHESIZE(int, nucleus,Nucleus);

	//费用状态(0:未结算,1:部分核算,2：已结算,3:无需核算)
	MYSQL_SYNTHESIZE(int, cse,Cse);


	//发票状态(0:未开票,1:部分开票,2：已开票,3:无需开票)
	MYSQL_SYNTHESIZE(int, invoice,Invoice);

	//核对状态(0:未核对,1:已核对)
	MYSQL_SYNTHESIZE(int, check,Check);

	//备注信息
	MYSQL_SYNTHESIZE(string, data,Data);

public:
	PotableDo():BaseDO("potable")
	{
		MYSQL_ADD_FIELD("frame", "s", frame);
		MYSQL_ADD_FIELD("number", "s", number);
		MYSQL_ADD_FIELD("supplier", "s", supplier);
		MYSQL_ADD_FIELD("user", "s", user);
		MYSQL_ADD_FIELD("time", "s", time);
		MYSQL_ADD_FIELD("total", "d", total);
		MYSQL_ADD_FIELD("actual", "d", actual);
		MYSQL_ADD_FIELD("money", "d", money);
		MYSQL_ADD_FIELD("cost", "d", cost);
		MYSQL_ADD_FIELD("people", "s", people);
		MYSQL_ADD_FIELD("examine", "i", examine);
		MYSQL_ADD_FIELD("nucleus", "i", nucleus);
		MYSQL_ADD_FIELD("cse", "i", cse);
		MYSQL_ADD_FIELD("invoice", "i", invoice);
		MYSQL_ADD_FIELD("check", "i", check);
		MYSQL_ADD_FIELD("data", "s", data);
	}

};

#endif