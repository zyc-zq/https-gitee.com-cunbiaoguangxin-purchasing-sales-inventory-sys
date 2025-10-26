#pragma once
#ifndef SELL_BILL_DO_H
#define SELL_BILL_DO_H

#include "../DoInclude.h"

class SellBillDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 关联销售单ID
    MYSQL_SYNTHESIZE(string, sellId, SellId);
    // 核销金额
    MYSQL_SYNTHESIZE(double, money, Money);
    // 核销状态
    MYSQL_SYNTHESIZE(int, writeOff, WriteOff);

public:
    SellBillDO() : BaseDO("sell_bill")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("sell_id", "s", sellId);     // 关联销售单
        MYSQL_ADD_FIELD("money", "d", money);        // 核销金额
        MYSQL_ADD_FIELD("write_off", "i", writeOff); // 核销状态
    }
};
};
typedef std::shared_ptr<SellBillDO> PtrSellBillDO;
#endif // SELL_BILL_DO_H