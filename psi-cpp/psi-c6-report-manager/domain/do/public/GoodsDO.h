#pragma once
#ifndef GOODS_DO_H
#define GOODS_DO_H

#include "../DoInclude.h"

class GoodsDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 商品名称
    MYSQL_SYNTHESIZE(string, name, Name);
    // 规格型号
    MYSQL_SYNTHESIZE(string, spec, Spec);
    // 单位
    MYSQL_SYNTHESIZE(string, unit, Unit);

public:
    GoodsDO() : BaseDO("goods")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("name", "s", name);  // 商品名称
        MYSQL_ADD_FIELD("spec", "s", spec);  // 规格型号
        MYSQL_ADD_FIELD("unit", "s", unit);  // 单位
    }
};
typedef std::shared_ptr<GoodsDO> PtrGoodsDO;
#endif // GOODS_DO_H