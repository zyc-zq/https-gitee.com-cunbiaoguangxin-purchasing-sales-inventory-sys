#pragma once
#ifndef SELL_DO_H
#define SELL_DO_H

#include "../DoInclude.h"

class SellDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 所属组织ID（数据权限控制）
    MYSQL_SYNTHESIZE(string, frameId, FrameId);
    // 客户ID
    MYSQL_SYNTHESIZE(string, customerId, CustomerId);
    // 单据编号
    MYSQL_SYNTHESIZE(string, number, Number);
    // 单据总金额
    MYSQL_SYNTHESIZE(double, total, Total);
    // 实际收入金额（利润计算基数）
    MYSQL_SYNTHESIZE(double, actual, Actual);
    // 销售费用
    MYSQL_SYNTHESIZE(double, cost, Cost);
    // 单据时间
    MYSQL_SYNTHESIZE(string, time, Time);
    // 制单人ID
    MYSQL_SYNTHESIZE(string, userId, UserId);
    // 审核状态（1=已审核）
    MYSQL_SYNTHESIZE(int, examine, Examine);
    // 备注信息
    MYSQL_SYNTHESIZE(string, data, Data);

public:
    SellDO() : BaseDO("sell")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("frame_id", "s", frameId);      // 组织权限控制
        MYSQL_ADD_FIELD("customer_id", "s", customerId); // 客户关联
        MYSQL_ADD_FIELD("number", "s", number);
        MYSQL_ADD_FIELD("total", "d", total);
        MYSQL_ADD_FIELD("actual", "d", actual);         // 核心收入字段
        MYSQL_ADD_FIELD("cost", "d", cost);             // 销售费用
        MYSQL_ADD_FIELD("time", "s", time);             // 时间范围筛选
        MYSQL_ADD_FIELD("user_id", "s", userId);        // 制单人关联
        MYSQL_ADD_FIELD("examine", "i", examine);       // 审核状态筛选
        MYSQL_ADD_FIELD("data", "s", data);
    }
};
typedef std::shared_ptr<SellDO> PtrSellDO;
#endif // SELL_DO_H