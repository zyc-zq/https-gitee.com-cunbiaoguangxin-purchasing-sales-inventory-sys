#pragma once
#ifndef COST_DO_H
#define COST_DO_H

#include "../DoInclude.h"

class CostDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 关联业务单ID
    MYSQL_SYNTHESIZE(string, businessId, BusinessId);
    // 业务类型
    MYSQL_SYNTHESIZE(string, businessType, BusinessType);
    // 费用金额
    MYSQL_SYNTHESIZE(double, money, Money);

public:
    CostDO() : BaseDO("cost")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("business_id", "s", businessId);    // 关联业务单
        MYSQL_ADD_FIELD("business_type", "s", businessType); // 业务类型
        MYSQL_ADD_FIELD("money", "d", money);               // 费用金额
    }
};
typedef std::shared_ptr<CostDO> PtrCostDO;
#endif // COST_DO_H