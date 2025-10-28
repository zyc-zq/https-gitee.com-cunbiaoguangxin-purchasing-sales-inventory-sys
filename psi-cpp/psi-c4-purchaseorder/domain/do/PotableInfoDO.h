#pragma once
#ifndef _PURCHASEORDERDETAILSDO_H_
#define _PURCHASEORDERDETAILSDO_H_
#include "DoInclude.h"

//采购单详情数据库实体类
class PotableInfoDO :public BaseDO
{
public:
    // ID
    MYSQL_SYNTHESIZE(std::string, id, Id);
    // 所属ID
    MYSQL_SYNTHESIZE(std::string, pid, Pid);
    // 关联详情|BOR
    MYSQL_SYNTHESIZE(std::string, source, Source);
    // 所属商品
    MYSQL_SYNTHESIZE(std::string, goods, Goods);
    // 辅助属性
    MYSQL_SYNTHESIZE(std::string, attr, Attr);
    // 单位
    MYSQL_SYNTHESIZE(std::string, unit, Unit);
    // 仓库
    MYSQL_SYNTHESIZE(std::string, warehouse, Warehouse);
    // 批次号
    MYSQL_SYNTHESIZE(std::string, batch, Batch);
    // 生产日期
    MYSQL_SYNTHESIZE(std::string, mfd, Mfd);
    // 单价
    MYSQL_SYNTHESIZE(double, price, Price);
    // 数量
    MYSQL_SYNTHESIZE(double, nums, Nums);
    // 序列号
    MYSQL_SYNTHESIZE(std::string, serial, Serial);
    // 折扣率
    MYSQL_SYNTHESIZE(double, discount, Discount);
    // 折扣额
    MYSQL_SYNTHESIZE(double, dsc, Dsc);
    // 金额
    MYSQL_SYNTHESIZE(double, total, Total);
    // 税率
    MYSQL_SYNTHESIZE(double, tax, Tax);
    // 税额
    MYSQL_SYNTHESIZE(double, tat, Tat);
    // 价税合计
    MYSQL_SYNTHESIZE(double, tpt, Tpt);
    // 备注信息
    MYSQL_SYNTHESIZE(std::string, data, Data);
    // 退货数量
    MYSQL_SYNTHESIZE(double, retreat, Retreat);

public:
    PotableInfoDO() : BaseDO("PotableInfo") {
        MYSQL_ADD_FIELD("id", "s", id);
        MYSQL_ADD_FIELD("pid", "s", pid);
        MYSQL_ADD_FIELD("source", "s", source);
        MYSQL_ADD_FIELD("goods", "s", goods);
        MYSQL_ADD_FIELD("attr", "s", attr);
        MYSQL_ADD_FIELD("unit", "s", unit);
        MYSQL_ADD_FIELD("warehouse", "s", warehouse);
        MYSQL_ADD_FIELD("batch", "s", batch);
        MYSQL_ADD_FIELD("mfd", "s", mfd);
        MYSQL_ADD_FIELD("price", "d", price);
        MYSQL_ADD_FIELD("nums", "d", nums);
        MYSQL_ADD_FIELD("serial", "s", serial);
        MYSQL_ADD_FIELD("discount", "d", discount);
        MYSQL_ADD_FIELD("dsc", "d", dsc);
        MYSQL_ADD_FIELD("total", "d", total);
        MYSQL_ADD_FIELD("tax", "d", tax);
        MYSQL_ADD_FIELD("tat", "d", tat);
        MYSQL_ADD_FIELD("tpt", "d", tpt);
        MYSQL_ADD_FIELD("data", "s", data);
        MYSQL_ADD_FIELD("retreat", "d", retreat);
    }

 
    
    
};
// 定义智能指针别名
typedef std::shared_ptr<PotableInfoDO> PtrBuyInfoDo;
#endif // _PURCHASEORDERDETAILSDO_H_