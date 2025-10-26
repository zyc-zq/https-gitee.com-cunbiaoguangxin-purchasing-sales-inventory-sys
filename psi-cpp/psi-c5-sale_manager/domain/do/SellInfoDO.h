#pragma once

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class SellInfoDO
{
public:
    // 主键字段
    CC_SYNTHESIZE(uint64_t, id_, Id);                          // 自增主键

    // 关联字段
    CC_SYNTHESIZE(uint64_t, pid_, Pid);                       // 所属ID
    CC_SYNTHESIZE(uint64_t, source_, Source);                 // 关联详情|SOR
    CC_SYNTHESIZE(uint64_t, goods_, Goods);                   // 所属商品
    CC_SYNTHESIZE(uint64_t, warehouse_, Warehouse);           // 仓库

    // 字符串字段
    CC_SYNTHESIZE(std::string, attr_, Attr);                  // 辅助属性
    CC_SYNTHESIZE(std::string, unit_, Unit);                  // 单位
    CC_SYNTHESIZE(std::string, batch_, Batch);                // 批次号
    CC_SYNTHESIZE(std::string, serial_, Serial);              // 序列号
    CC_SYNTHESIZE(std::string, data_, Data);                  // 备注信息

    // 数值字段
    CC_SYNTHESIZE(uint64_t, mfd_, Mfd);                       // 生产日期（时间戳）

    // 金额相关字段
    CC_SYNTHESIZE(double, price_, Price);                     // 单价
    CC_SYNTHESIZE(double, nums_, Nums);                       // 数量
    CC_SYNTHESIZE(double, discount_, Discount);               // 折扣率
    CC_SYNTHESIZE(double, dsc_, Dsc);                         // 折扣额
    CC_SYNTHESIZE(double, total_, Total);                     // 金额
    CC_SYNTHESIZE(double, tax_, Tax);                         // 税率
    CC_SYNTHESIZE(double, tat_, Tat);                         // 税额
    CC_SYNTHESIZE(double, tpt_, Tpt);                         // 价税合计
    CC_SYNTHESIZE(double, retreat_, Retreat);                 // 退货数量

public:
    SellInfoDO() {
        id_ = 0;
        pid_ = 0;
        source_ = 0;
        goods_ = 0;
        warehouse_ = 0;
        attr_ = "";
        unit_ = "";
        batch_ = "0";
        serial_ = "";
        data_ = "";
        mfd_ = 0;
        price_ = 0.0;
        nums_ = 0.0;
        discount_ = 0.0;
        dsc_ = 0.0;
        total_ = 0.0;
        tax_ = 0.0;
        tat_ = 0.0;
        tpt_ = 0.0;
        retreat_ = 0.0;
    }
};

#include OATPP_CODEGEN_END(DTO)