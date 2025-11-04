#pragma once

#ifndef _SELLINFODO_H_
#define _SELLINFODO_H_

#include "DoInclude.h"

class SellInfoDO: public BaseDO
{
public:
    // 主键字段
    MYSQL_SYNTHESIZE(std::string, id, Id);                   // varchar(32) 主键

    // 关联字段
    MYSQL_SYNTHESIZE(std::string, pid, Pid);                // 所属ID varchar(32)
    MYSQL_SYNTHESIZE(std::string, source, Source);          // 关联详情|SOR varchar(32)
    MYSQL_SYNTHESIZE(std::string, goods, Goods);            // 所属商品 varchar(32)

    // 字符串字段
    MYSQL_SYNTHESIZE(std::string, attr, Attr);              // 辅助属性 varchar(64)
    MYSQL_SYNTHESIZE(std::string, unit, Unit);              // 单位 varchar(32)
    MYSQL_SYNTHESIZE(std::string, warehouse, Warehouse);    // 仓库 varchar(32)
    MYSQL_SYNTHESIZE(std::string, batch, Batch);            // 批次号 varchar(32)
    MYSQL_SYNTHESIZE(std::string, mfd, Mfd);                // 生产日期 date
    MYSQL_SYNTHESIZE(std::string, serial, Serial);          // 序列号 text
    MYSQL_SYNTHESIZE(std::string, data, Data);              // 备注信息 varchar(256)

    // 金额相关字段
    MYSQL_SYNTHESIZE(double, price, Price);                 // 单价 decimal(12,4)
    MYSQL_SYNTHESIZE(double, nums, Nums);                   // 数量 decimal(12,4)
    MYSQL_SYNTHESIZE(double, discount, Discount);           // 折扣率 decimal(5,2)
    MYSQL_SYNTHESIZE(double, dsc, Dsc);                     // 折扣额 decimal(12,4)
    MYSQL_SYNTHESIZE(double, total, Total);                 // 金额 decimal(12,4)
    MYSQL_SYNTHESIZE(double, tax, Tax);                     // 税率 decimal(5,2)
    MYSQL_SYNTHESIZE(double, tat, Tat);                     // 税额 decimal(12,4)
    MYSQL_SYNTHESIZE(double, tpt, Tpt);                     // 价税合计 decimal(12,4)
    MYSQL_SYNTHESIZE(double, retreat, Retreat);             // 退货数量 decimal(12,4)

public:
    SellInfoDO() : BaseDO("sell_info")  // 修改表名为 sell_info
    {
        // 严格按照表中字段顺序注册

        // 主键字段
        MYSQL_ADD_FIELD_PK("id", "s", id);                      // varchar -> "s"

        // 关联字段
        MYSQL_ADD_FIELD("pid", "s", pid);                       // varchar -> "s"
        MYSQL_ADD_FIELD("source", "s", source);                 // varchar -> "s"
        MYSQL_ADD_FIELD("goods", "s", goods);                   // varchar -> "s"

        // 字符串字段
        MYSQL_ADD_FIELD("attr", "s", attr);                     // varchar -> "s"
        MYSQL_ADD_FIELD("unit", "s", unit);                     // varchar -> "s"
        MYSQL_ADD_FIELD("warehouse", "s", warehouse);           // varchar -> "s"
        MYSQL_ADD_FIELD("batch", "s", batch);                   // varchar -> "s"
        MYSQL_ADD_FIELD("mfd", "dt", mfd);                      // date -> "dt"
        MYSQL_ADD_FIELD("serial", "s", serial);                 // text -> "s"
        MYSQL_ADD_FIELD("data", "s", this->data);                     // varchar -> "s"

        // 金额相关字段
        MYSQL_ADD_FIELD("price", "d", price);                   // decimal -> "d"
        MYSQL_ADD_FIELD("nums", "d", nums);                     // decimal -> "d"
        MYSQL_ADD_FIELD("discount", "d", discount);             // decimal -> "d"
        MYSQL_ADD_FIELD("dsc", "d", dsc);                       // decimal -> "d"
        MYSQL_ADD_FIELD("total", "d", total);                   // decimal -> "d"
        MYSQL_ADD_FIELD("tax", "d", tax);                       // decimal -> "d"
        MYSQL_ADD_FIELD("tat", "d", tat);                       // decimal -> "d"
        MYSQL_ADD_FIELD("tpt", "d", tpt);                       // decimal -> "d"
        MYSQL_ADD_FIELD("retreat", "d", retreat);               // decimal -> "d"
    }
};

typedef std::shared_ptr<SellInfoDO> PtrSellInfoDO;

#endif // !_SELLINFODO_H_