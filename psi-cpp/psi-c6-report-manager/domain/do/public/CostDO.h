#pragma once
#include"../DoInclude.h"
class CostDO :BaseDO
{
	//唯一标识
    MYSQL_SYNTHESIZE(string, id, Id);
	//单据类型
	MYSQL_SYNTHESIZE(string, type, Type);
	//所属类
	MYSQL_SYNTHESIZE(string, class, Class);
	//单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
	//所属收支
	MYSQL_SYNTHESIZE(string, iet, Iet);
	//金额
	MYSQL_SYNTHESIZE(double,money, Money);
	//备注
	MYSQL_SYNTHESIZE(string, data, Data);
	//结算金额
	MYSQL_SYNTHESIZE(double, settle, Settle);
	//结算状态
	MYSQL_SYNTHESIZE(int, state, State);
public:
	CostDO() :BaseDO("Cost")
    {
		MYSQL_ADD_FIELD_PK("id", "s", Id);
		MYSQL_ADD_FIELD("type", "s", Type);
		MYSQL_ADD_FIELD("class", "s", Class);
		MYSQL_ADD_FIELD("datetime", "dt",DateTime);
		MYSQL_ADD_FIELD("iet", "s", Iet);
		MYSQL_ADD_FIELD("money", "d", Money);
		MYSQL_ADD_FIELD("data", "s", Data);
		MYSQL_ADD_FIELD("settle", "d", Settle);
		MYSQL_ADD_FIELD("state", "i", State);
    }
};

typedef std::shared_ptr<CostDO> PtrCostDO;