#pragma once

#ifndef _SOR_DO_
#define _SOR_DO_
#include "DoInclude.h"

/*
	销售订单DO （对应数据库的sor表）
*/
class SorDO : public BaseDO
{
	// ID
	MYSQL_SYNTHESIZE(string, id, Id);
	//组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
	// 客户
	MYSQL_SYNTHESIZE(string, customer, Customer);
	// 单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
	// 单据编号
	MYSQL_SYNTHESIZE(string, number, Number);
	// 单据金额
	MYSQL_SYNTHESIZE(int, total, Total);
	// 实际金额
	MYSQL_SYNTHESIZE(int, actual, Actual);
	// 关联人员
	MYSQL_SYNTHESIZE(string, people, People);
	// 到货日期
	MYSQL_SYNTHESIZE(string, arrival, Arrival);
	// 物流信息
	MYSQL_SYNTHESIZE(string, logistics, Logistics);
	// 单据附件
	MYSQL_SYNTHESIZE(string, file, File);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
	// 扩展信息
	MYSQL_SYNTHESIZE(string, more, More);
	// 审核状态[0:未审核 | 1:已审核]
	MYSQL_SYNTHESIZE(int8_t, examine, Examine);
	// 出库状态[0:未出库 | 1:部分出库 | 2:已出库 | 3:关闭]
	MYSQL_SYNTHESIZE(int8_t, state, State);
	// 制单人
	MYSQL_SYNTHESIZE(string, user, User);

public:
	SorDO() :BaseDO("sor")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD_PK("frame", "s", frame);
		MYSQL_ADD_FIELD_PK("customer", "s", customer);
		MYSQL_ADD_FIELD_PK("time", "d", time);
		MYSQL_ADD_FIELD_PK("number", "s", number);
		MYSQL_ADD_FIELD_PK("total", "i", total);
		MYSQL_ADD_FIELD_PK("actual", "i", actual);
		MYSQL_ADD_FIELD_PK("people", "s", people);
		MYSQL_ADD_FIELD_PK("arrival", "d", arrival);
		MYSQL_ADD_FIELD_PK("logistics", "s", logistics);
		MYSQL_ADD_FIELD_PK("file", "s", file);
		MYSQL_ADD_FIELD_PK("data", "s", data);
		MYSQL_ADD_FIELD_PK("more", "s", more);
		MYSQL_ADD_FIELD_PK("examine", "s", examine);
		MYSQL_ADD_FIELD_PK("state", "i", state);
		MYSQL_ADD_FIELD_PK("user", "i", user);

	}
};
typedef std::shared_ptr<SorDO> PtrSorDO;

#endif // !_SOR_DO_
