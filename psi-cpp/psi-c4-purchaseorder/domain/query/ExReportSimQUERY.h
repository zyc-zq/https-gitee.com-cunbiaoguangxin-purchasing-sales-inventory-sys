#pragma once

#ifndef _EX_REPORT_SIM_QUERY_H_
#define _EX_REPORT_SIM_QUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 报表模拟查询条件ExReportSimQUERY字段说明
 * 用于报表导出场景的模拟查询参数，包含组织、供应商、时间等筛选条件
 */
class ExReportSimQUERY : public PageQuery
{
    DTO_INIT(ExReportSimQUERY, PageQuery);

    // 所属组织
    DTO_FIELD(String, frame);
    DTO_FIELD_INFO(frame) {
        info->description = ZH_WORDS_GETTER("bor.field.frame");
    }

    // 供应商
    DTO_FIELD(String, supplier);
    DTO_FIELD_INFO(supplier) {
        info->description = ZH_WORDS_GETTER("bor.field.supplier");
    }

    // 订单时间
    DTO_FIELD(String, time);
    DTO_FIELD_INFO(time) {
        info->description = ZH_WORDS_GETTER("bor.field.time");
    }

    // 订单编号
    DTO_FIELD(String, number);
    DTO_FIELD_INFO(number) {
        info->description = ZH_WORDS_GETTER("bor.field.number");
    }

    // 订单总额（修正为Float64类型）
    DTO_FIELD(Float64, total);
    DTO_FIELD_INFO(total) {
        info->description = ZH_WORDS_GETTER("bor.field.total");
    }

    // 实际金额（修正为Float64类型）
    DTO_FIELD(Float64, actual);
    DTO_FIELD_INFO(actual) {
        info->description = ZH_WORDS_GETTER("bor.field.actual");
    }

    // 实付金额（修正为Float64类型）
    DTO_FIELD(Float64, money);
    DTO_FIELD_INFO(money) {
        info->description = ZH_WORDS_GETTER("bor.field.money");
    }

    // 订单成本（修正为Float64类型）
    DTO_FIELD(Float64, cost);
    DTO_FIELD_INFO(cost) {
        info->description = ZH_WORDS_GETTER("bor.field.cost");
    }

    // 采购人员
    DTO_FIELD(String, people);
    DTO_FIELD_INFO(people) {
        info->description = ZH_WORDS_GETTER("bor.field.people");
    }

    // 审核状态[0:未审核|1:已审核]
    DTO_FIELD(Int8, examine);
    DTO_FIELD_INFO(examine) {
        info->description = ZH_WORDS_GETTER("bor.field.examine");
    }

    // 核销状态[0:未核销|1:部分核销|2:已核销]
    DTO_FIELD(Int8, nucleus);
    DTO_FIELD_INFO(nucleus) {
        info->description = ZH_WORDS_GETTER("bor.field.nucleus");
    }

    // 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
    DTO_FIELD(Int8, cse);
    DTO_FIELD_INFO(cse) {
        info->description = ZH_WORDS_GETTER("bor.field.cse");
    }

    // 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]
    DTO_FIELD(Int8, invoice);
    DTO_FIELD_INFO(invoice) {
        info->description = ZH_WORDS_GETTER("bor.field.invoice");
    }

    // 核对状态[0:未核对|1:已核对]
    DTO_FIELD(Int8, check);
    DTO_FIELD_INFO(check) {
        info->description = ZH_WORDS_GETTER("bor.field.check");
    }

    // 制单人
    DTO_FIELD(String, user);
    DTO_FIELD_INFO(user) {
        info->description = ZH_WORDS_GETTER("bor.field.user");
    }

    // 备注信息
    DTO_FIELD(String, data);
    DTO_FIELD_INFO(data) {
        info->description = ZH_WORDS_GETTER("bor.field.data");
    }

    // 关联单据
    DTO_FIELD(String, source);
    DTO_FIELD_INFO(source) {
        info->description = "关联单据";
    }

    // 结算账户
    DTO_FIELD(String, account);
    DTO_FIELD_INFO(account) {
        info->description = "结算账户";
    }

    // 物流信息
    DTO_FIELD(String, logistics);
    DTO_FIELD_INFO(logistics) {
        info->description = "物流信息";
    }

    // 单据附件
    DTO_FIELD(String, file);
    DTO_FIELD_INFO(file) {
        info->description = "单据附件";
    }

    // 扩展信息
    DTO_FIELD(String, more);
    DTO_FIELD_INFO(more) {
        info->description = "扩展信息";
    }

    // 关联PayloadDTO对象
    CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_EX_REPORT_SIM_QUERY_H_