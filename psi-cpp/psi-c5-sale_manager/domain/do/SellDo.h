#pragma once
#include "DoInclude.h"

/**
 * 销售单数据对象（SaleOrderDO）
 *
 * 对应数据库表：sell
 * 用于封装销售单的基础信息
 */
class SellDO : public BaseDO {
    // 字段定义（与数据库字段一一对应）

    // 销售单ID（主键）
    MYSQL_SYNTHESIZE(std::string, id, Id);
    // 关联单据
    MYSQL_SYNTHESIZE(std::string, source, Source);
    // 所属组织
    MYSQL_SYNTHESIZE(std::string, frame, Frame);
    // 客户
    MYSQL_SYNTHESIZE(std::string, customer, Customer);
    // 单据时间
    MYSQL_SYNTHESIZE(std::string, time, Time);
    // 单据编号
    MYSQL_SYNTHESIZE(std::string, number, Number);
    // 单据金额
    MYSQL_SYNTHESIZE(double, total, Total);
    // 实际金额
    MYSQL_SYNTHESIZE(double, actual, Actual);
    // 实收金额
    MYSQL_SYNTHESIZE(double, money, Money);
    // 单据费用
    MYSQL_SYNTHESIZE(double, cost, Cost);
    // 结算账户
    MYSQL_SYNTHESIZE(std::string, account, Account);
    // 关联人员
    MYSQL_SYNTHESIZE(std::string, people, People);
    // 物流信息
    MYSQL_SYNTHESIZE(std::string, logistics, Logistics);
    // 单据附件
    MYSQL_SYNTHESIZE(std::string, file, File);
    // 备注信息
    MYSQL_SYNTHESIZE(std::string, data, Data);
    // 扩展信息
    MYSQL_SYNTHESIZE(std::string, more, More);
    // 审核状态（0:未审核 | 1:已审核）
    MYSQL_SYNTHESIZE(char, examine, Examine);
    // 核销状态（0：未核销|1：部分核销|2：已核销）
    MYSQL_SYNTHESIZE(int, nucleus, Nucleus);
    // 费用状态（0：未结算|1：部分结算|2：已结算|3：无需结算）
    MYSQL_SYNTHESIZE(int, cse, Cse);
    // 发票状态（0：未开发票|1：部分开票|2：已开票|3：无需开具）
    MYSQL_SYNTHESIZE(int, invoice, Invoice);
    // 核对状态（0：未核对|1：已核对）
    MYSQL_SYNTHESIZE(int, check, Check);
    // 制单人
    MYSQL_SYNTHESIZE(std::string, user, User);

public:
    // 构造函数，绑定表名 sell
    SellDO() : BaseDO("sell") {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("source", "s", source);
        MYSQL_ADD_FIELD_NULLABLE("frame", "s", frame, false);
        MYSQL_ADD_FIELD_NULLABLE("customer", "s", customer, false);
        MYSQL_ADD_FIELD_NULLABLE("time", "dt", time, false);
        MYSQL_ADD_FIELD_NULLABLE("number", "s", number, false);
        MYSQL_ADD_FIELD_NULLABLE("total", "d", total, false);
        MYSQL_ADD_FIELD_NULLABLE("actual", "d", actual, false);
        MYSQL_ADD_FIELD("money", "d", money);
        MYSQL_ADD_FIELD("cost", "d", cost);
        MYSQL_ADD_FIELD("account", "s", account);
        MYSQL_ADD_FIELD("people", "s", people);
        MYSQL_ADD_FIELD("logistics", "s", logistics);
        MYSQL_ADD_FIELD("file", "s", file);
        MYSQL_ADD_FIELD("data", "s", this->data);
        MYSQL_ADD_FIELD("more", "s", more);
        MYSQL_ADD_FIELD_NULLABLE("examine", "ui", examine, false);
        MYSQL_ADD_FIELD_NULLABLE("nucleus", "ui", nucleus, false);
        MYSQL_ADD_FIELD_NULLABLE("cse", "ui", cse, false);
        MYSQL_ADD_FIELD_NULLABLE("invoice", "ui", invoice, false);
        MYSQL_ADD_FIELD_NULLABLE("check", "ui", check, false);
        MYSQL_ADD_FIELD_NULLABLE("user", "s", user, false);
    }
};

/**
 * 销售单视图对象（SaleOrderViewDO）
 * 可在视图中添加扩展字段（如商品名列表等）
 */
class SaleOrderViewDO : public SellDO {
    // 商品名称集合（前端展示用）
    MYSQL_SYNTHESIZE(std::vector<std::string>, goodsNames, GoodsNames);
};

typedef std::shared_ptr<SellDO> PtrSellDO;