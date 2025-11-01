#pragma once

#ifndef _SELLINFODO_H_
#define _SELLINFODO_H_

#include "DoInclude.h"

class SellInfoDO: public BaseDO
{
public:
    // 按照表中字段顺序定义

    // 主键字段
    MYSQL_SYNTHESIZE(string, id, Id);                          // 自增主键

    // 关联字段
    MYSQL_SYNTHESIZE(string, pid, Pid);                       // 所属ID
    MYSQL_SYNTHESIZE(string, source, Source);                 // 关联详情|SOR
    MYSQL_SYNTHESIZE(string, goods, Goods);                   // 所属商品

    // 字符串字段
    MYSQL_SYNTHESIZE(string, attr, Attr);                       // 辅助属性
    MYSQL_SYNTHESIZE(string, unit, Unit);                       // 单位

    // 数值字段
    MYSQL_SYNTHESIZE(string, warehouse, Warehouse);             // 仓库
    MYSQL_SYNTHESIZE(string, batch, Batch);                     // 批次号
    MYSQL_SYNTHESIZE(int, mfd, Mfd);                            // 生产日期（时间戳）

    // 金额相关字段
    MYSQL_SYNTHESIZE(double, price, Price);                     // 单价
    MYSQL_SYNTHESIZE(double, nums, Nums);                       // 数量
    MYSQL_SYNTHESIZE(string, serial, Serial);                   // 序列号
    MYSQL_SYNTHESIZE(double, discount, Discount);               // 折扣率
    MYSQL_SYNTHESIZE(double, dsc, Dsc);                         // 折扣额
    MYSQL_SYNTHESIZE(double, total, Total);                     // 金额
    MYSQL_SYNTHESIZE(double, tax, Tax);                         // 税率
    MYSQL_SYNTHESIZE(double, tat, Tat);                         // 税额
    MYSQL_SYNTHESIZE(double, tpt, Tpt);                         // 价税合计
    MYSQL_SYNTHESIZE(string, data, Data);                       // 备注信息
    MYSQL_SYNTHESIZE(double, retreat, Retreat);                 // 退货数量

public:
    SellInfoDO() : BaseDO("sell_info")
    {
        // 严格按照表中字段顺序注册

        // 主键字段
        MYSQL_ADD_FIELD_PK("id", "s", id);                     

        // 关联字段
        MYSQL_ADD_FIELD("pid", "s", pid);                       
        MYSQL_ADD_FIELD("source", "s", source);                 
        MYSQL_ADD_FIELD("goods", "s", goods);                  

        // 字符串字段
        MYSQL_ADD_FIELD("attr", "s", attr);                     
        MYSQL_ADD_FIELD("unit", "s", unit);                     

        // 数值字段
        MYSQL_ADD_FIELD("warehouse", "s", warehouse);           
        MYSQL_ADD_FIELD("batch", "s", batch);                   
        MYSQL_ADD_FIELD("mfd", "i", mfd);                       

        // 金额相关字段
        MYSQL_ADD_FIELD("price", "d", price);                   // decimal -> "d"
        MYSQL_ADD_FIELD("nums", "d", nums);                     // decimal -> "d"
        MYSQL_ADD_FIELD("serial", "s", serial);                 // text -> "s"
        MYSQL_ADD_FIELD("discount", "d", discount);             // decimal -> "d"
        MYSQL_ADD_FIELD("dsc", "d", dsc);                       // decimal -> "d"
        MYSQL_ADD_FIELD("total", "d", total);                   // decimal -> "d"
        MYSQL_ADD_FIELD("tax", "d", tax);                       // decimal -> "d"
        MYSQL_ADD_FIELD("tat", "d", tat);                       // decimal -> "d"
        MYSQL_ADD_FIELD("tpt", "d", tpt);                       // decimal -> "d"
        MYSQL_ADD_FIELD("data", "s", data);                     // varchar -> "s"
        MYSQL_ADD_FIELD("retreat", "d", retreat);               // decimal -> "d"
    }
};

typedef std::shared_ptr<SellInfoDO> PtrSellInfoDO;

#endif // !_SELLINFODO_H_