#pragma once
#ifndef SUMMARY_DO_H
#define SUMMARY_DO_H

#include "../DoInclude.h"

class SummaryDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 关联业务单据ID（销售单/退货单ID）
    MYSQL_SYNTHESIZE(string, classId, ClassId);
    // 业务类型（"sell"=销售，"sre"=退货）
    MYSQL_SYNTHESIZE(string, type, Type);
    // 总成本（核心成本字段）
    MYSQL_SYNTHESIZE(double, bct, Bct);

public:
    SummaryDO() : BaseDO("summary")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("class", "s", classId);  // 关联业务单据
        MYSQL_ADD_FIELD("type", "s", type);      // 区分销售/退货
        MYSQL_ADD_FIELD("bct", "d", bct);        // 核心总成本字段
    }
};
typedef std::shared_ptr<SummaryDO> PtrSummaryDO;
#endif // SUMMARY_DO_H