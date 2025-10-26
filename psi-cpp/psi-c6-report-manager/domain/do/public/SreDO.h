#pragma once
#ifndef SRE_DO_H
#define SRE_DO_H

#include "../DoInclude.h"

class SreDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 关联原销售单ID
    MYSQL_SYNTHESIZE(string, sellId, SellId);
    // 所属组织ID
    MYSQL_SYNTHESIZE(string, frameId, FrameId);
    // 客户ID
    MYSQL_SYNTHESIZE(string, customerId, CustomerId);
    // 退货单编号
    MYSQL_SYNTHESIZE(string, number, Number);
    // 退货总金额（负值）
    MYSQL_SYNTHESIZE(double, total, Total);
    // 实际冲减金额（负值）
    MYSQL_SYNTHESIZE(double, actual, Actual);
    // 退货费用（负值）
    MYSQL_SYNTHESIZE(double, cost, Cost);
    // 退货时间
    MYSQL_SYNTHESIZE(string, time, Time);
    // 审核状态
    MYSQL_SYNTHESIZE(int, examine, Examine);

public:
    SreDO() : BaseDO("sre")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("sell_id", "s", sellId);        // 关联原销售单
        MYSQL_ADD_FIELD("frame_id", "s", frameId);      // 组织权限控制
        MYSQL_ADD_FIELD("customer_id", "s", customerId);
        MYSQL_ADD_FIELD("number", "s", number);
        MYSQL_ADD_FIELD("total", "d", total);           // 负值冲减
        MYSQL_ADD_FIELD("actual", "d", actual);         // 核心冲减字段
        MYSQL_ADD_FIELD("cost", "d", cost);             // 冲减费用
        MYSQL_ADD_FIELD("time", "s", time);             // 时间范围筛选
        MYSQL_ADD_FIELD("examine", "i", examine);       // 审核状态筛选
    }
};
typedef std::shared_ptr<SreDO> PtrSreDO;
#endif // SRE_DO_H