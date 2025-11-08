#pragma once
#ifndef _SELLDO_H_
#define _SELLDO_H_
#include "../DoInclude.h"

/**
 * 销售单DO
 */
class SellDO :public BaseDO
{
	// 销售单唯一标识
    MYSQL_SYNTHESIZE(string, id, Id);
	// 关联单据（SOR）
	MYSQL_SYNTHESIZE(string, source, Source);
	// 所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
    // 客户ID
	MYSQL_SYNTHESIZE(string, customer, Customer);
	// 单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
    // 单据编号
    MYSQL_SYNTHESIZE(string, number, Number);
	// 单据金额（未扣减折扣、税费前）
    MYSQL_SYNTHESIZE(double, total, Total);
	// 实际金额（扣减折扣后）
    MYSQL_SYNTHESIZE(double, actual, Actual);
	// 实收金额（客户实际支付）
	MYSQL_SYNTHESIZE(double, money, Money);
	// 单据费用（额外费用如运费、手续费）
    MYSQL_SYNTHESIZE(double, cost, Cost);
	// 结算账户ID
	MYSQL_SYNTHESIZE(string, account, Account);
	// 关联人员ID（如销售员）
	MYSQL_SYNTHESIZE(string, people, People);
	// 物流信息（JSON格式）
	MYSQL_SYNTHESIZE(string, logistics, Logistics);
	// 单据附件（附件ID列表）
	MYSQL_SYNTHESIZE(string, file, File);
    // 备注信息
    MYSQL_SYNTHESIZE(string, data, Data);
	// 扩展信息（JSON格式）
	MYSQL_SYNTHESIZE(string, more, More);
	// 审核状态[0:未审核|1:已审核]
	MYSQL_SYNTHESIZE(int, examine, Examine);
	// 核销状态[0:未核销|1:部分核销|2:已核销]
	MYSQL_SYNTHESIZE(int, nucleus, Nucleus);
	// 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
	MYSQL_SYNTHESIZE(int, cse, Cse);
	// 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]
	MYSQL_SYNTHESIZE(int, invoice, Invoice);
	// 核对状态[0:未核对|1:已核对]
	MYSQL_SYNTHESIZE(int, check, Check);
	// 制单人ID
	MYSQL_SYNTHESIZE(string, user, User);

public:
	SellDO("sell") : BaseDO("sell")
    {
		// 主键字段（非空+主键）
        MYSQL_ADD_FIELD_PK("id", "s", id);
		// 建表时 NOT NULL 的字段（__NULL_ABLE__=false）
		MYSQL_ADD_FIELD_NULLABLE("frame", "s", frame, false);
		MYSQL_ADD_FIELD_NULLABLE("customer", "s", customer, false);
		MYSQL_ADD_FIELD_NULLABLE("time", "dt", time, false);
		MYSQL_ADD_FIELD_NULLABLE("number", "s", number, false);
		MYSQL_ADD_FIELD_NULLABLE("total", "d", total, false);
		MYSQL_ADD_FIELD_NULLABLE("actual", "d", actual, false);
		MYSQL_ADD_FIELD_NULLABLE("money", "d", money, false);
		MYSQL_ADD_FIELD_NULLABLE("cost", "d", cost, false);
		MYSQL_ADD_FIELD_NULLABLE("examine", "i", examine, false);
		MYSQL_ADD_FIELD_NULLABLE("nucleus", "i", nucleus, false);
		MYSQL_ADD_FIELD_NULLABLE("cse", "i", cse, false);
		MYSQL_ADD_FIELD_NULLABLE("invoice", "i", invoice, false);
		MYSQL_ADD_FIELD_NULLABLE("check", "i", check, false);
		MYSQL_ADD_FIELD_NULLABLE("user", "s", user, false);
		// 建表时允许为NULL的字段（__NULL_ABLE__=true）
		MYSQL_ADD_FIELD_NULLABLE("source", "s", source, true);
		MYSQL_ADD_FIELD_NULLABLE("account", "s", account, true);
		MYSQL_ADD_FIELD_NULLABLE("people", "s", people, true);
		MYSQL_ADD_FIELD_NULLABLE("logistics", "s", logistics, true);
		MYSQL_ADD_FIELD_NULLABLE("file", "s", file, true);
		MYSQL_ADD_FIELD_NULLABLE("data", "s", data, true);
		MYSQL_ADD_FIELD_NULLABLE("more", "s", more, true);
    }
};

// 定义一个智能指针别名方便使用
typedef std::shared_ptr<SellDO> PtrSellDO;

#endif // !_SELLDO_H_