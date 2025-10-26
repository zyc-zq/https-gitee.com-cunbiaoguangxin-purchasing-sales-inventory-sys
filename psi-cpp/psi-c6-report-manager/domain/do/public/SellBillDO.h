#pragma once
#ifndef _SELLBILLDO_H_
#define _SELLBILLDO_H_
#include "../DoInclude.h"

/**
 * 销售单核销详情DO
 */
class SellBillDO :public BaseDO
{
	// 核销记录唯一标识
    MYSQL_SYNTHESIZE(string, id, Id);
	// 所属销售单ID（关联sell.id）
	MYSQL_SYNTHESIZE(string, pid, Pid);
	// 核销类型（如全额核销、部分核销、预收款核销）
	MYSQL_SYNTHESIZE(string, type, Type);
	// 关联单据ID（如收款单、预收款单）
	MYSQL_SYNTHESIZE(string, source, Source);
	// 核销时间
	MYSQL_SYNTHESIZE(string, time, Time);
	// 核销金额（本次收款核销金额）
    MYSQL_SYNTHESIZE(double, money, Money);
    // 核销状态
    MYSQL_SYNTHESIZE(int, writeOff, WriteOff);

public:
	SellBillDO("sell_bill") : BaseDO("sell_bill")
    {
		// 主键字段（非空+主键）
        MYSQL_ADD_FIELD_PK("id", "s", id);
		// 建表时所有字段均为 NOT NULL（__NULL_ABLE__=false）
		MYSQL_ADD_FIELD_NULLABLE("pid", "s", pid, false);
		MYSQL_ADD_FIELD_NULLABLE("type", "s", type, false);
		MYSQL_ADD_FIELD_NULLABLE("source", "s", source, false);
		MYSQL_ADD_FIELD_NULLABLE("time", "dt", time, false);
		MYSQL_ADD_FIELD_NULLABLE("money", "d", money, false);
    }
};

// 定义一个智能指针别名方便使用
typedef std::shared_ptr<SellBillDO> PtrSellBillDO;

#endif // !_SELLBILLDO_H_