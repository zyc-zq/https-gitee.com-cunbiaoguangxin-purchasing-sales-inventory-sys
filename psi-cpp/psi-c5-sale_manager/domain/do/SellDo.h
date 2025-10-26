#pragma once
#include "DoInclude.h"

/**
 * 销售单数据对象（SaleOrderDO）
 *
 * 对应数据库表：sell
 * 用于封装销售单的基础信息
 */
class SaleOrderDO : public BaseDO {
    // 字段定义（与数据库字段一一对应）

    // 销售单ID（主键）
    MYSQL_SYNTHESIZE(std::string, id, Id);
    // 所属组织
    MYSQL_SYNTHESIZE(std::string, frame, Frame);
    // 客户
    MYSQL_SYNTHESIZE(std::string, customer, Customer);
    // 单据时间
    MYSQL_SYNTHESIZE(std::string, time, Time);
    // 单据编号
    MYSQL_SYNTHESIZE(std::string, number, Number);
    // 单据总金额
    MYSQL_SYNTHESIZE(double, total, Total);
    // 实际金额
    MYSQL_SYNTHESIZE(double, actual, Actual);
    // 关联人员
    MYSQL_SYNTHESIZE(std::string, people, People);
    // 到货日期
    MYSQL_SYNTHESIZE(std::string, arrival, Arrival);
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
    // 单据状态（0:未完成 | 1:已完成 | 2:已关闭）
    MYSQL_SYNTHESIZE(char, state, State);
    // 制单人
    MYSQL_SYNTHESIZE(std::string, user, User);

public:
    // 构造函数，绑定表名 sell
    SaleOrderDO() : BaseDO("sell") {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("frame", "s", frame);
        MYSQL_ADD_FIELD("customer", "s", customer);
        MYSQL_ADD_FIELD_NULLABLE("time", "dt", time, false);
        MYSQL_ADD_FIELD("number", "s", number);
        MYSQL_ADD_FIELD_NULLABLE("total", "d", total, false);
        MYSQL_ADD_FIELD_NULLABLE("actual", "d", actual, false);
        MYSQL_ADD_FIELD("people", "s", people);
        MYSQL_ADD_FIELD_NULLABLE("arrival", "dt", arrival, false);
        MYSQL_ADD_FIELD("logistics", "s", logistics);
        MYSQL_ADD_FIELD("file", "s", file);
        MYSQL_ADD_FIELD("data", "s", data);
        MYSQL_ADD_FIELD("more", "s", more);
        MYSQL_ADD_FIELD_NULLABLE("examine", "c", examine, false);
        MYSQL_ADD_FIELD_NULLABLE("state", "c", state, false);
        MYSQL_ADD_FIELD("user", "s", user);
    }
};

/**
 * 销售单视图对象（SaleOrderViewDO）
 * 可在视图中添加扩展字段（如商品名列表等）
 */
class SaleOrderViewDO : public SaleOrderDO {
    // 商品名称集合（前端展示用）
    MYSQL_SYNTHESIZE(std::vector<std::string>, goodsNames, GoodsNames);
};