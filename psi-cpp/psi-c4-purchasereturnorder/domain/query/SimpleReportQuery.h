#pragma once
#ifndef _EXREPORTSIMQUERY_QUERY_
#define _EXREPORTSIMQUERY_QUERY_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)


class ExReportSimQuery : public PageQuery
{
    DTO_INIT(ExReportSimQuery, PageQuery);
    // 所属组织
    DTO_FIELD(Int32, frame);
    DTO_FIELD_INFO(frame) {
        info->description = ZH_WORDS_GETTER("bre.field.frame");
    }

    // 供应商
    DTO_FIELD(Int32, supplier);
    DTO_FIELD_INFO(supplier) {
        info->description = ZH_WORDS_GETTER("bre.field.supplier");
    }

    // 单据时间
    DTO_FIELD(Int32, time);
    DTO_FIELD_INFO(time) {
        info->description = ZH_WORDS_GETTER("bre.field.time");
    }

    // 单据编号
    DTO_FIELD(String, number);
    DTO_FIELD_INFO(number) {
        info->description = ZH_WORDS_GETTER("bre.field.number");
    }

    // 单据金额
    DTO_FIELD(String, total);
    DTO_FIELD_INFO(total) {
        info->description = ZH_WORDS_GETTER("bre.field.total");
    }

    // 实际金额
    DTO_FIELD(String, actual);
    DTO_FIELD_INFO(actual) {
        info->description = ZH_WORDS_GETTER("bre.field.actual");
    }

    // 单据收款  是否需要多表联查？？？
    DTO_FIELD(String, money);
    DTO_FIELD_INFO(money) {
        info->description = ZH_WORDS_GETTER("bre.field.money");
    }

    // 核销金额  是否需要多表联查？？？  再别的表里吗？
    DTO_FIELD(String, money1);
    DTO_FIELD_INFO(money1) {
        info->description = ZH_WORDS_GETTER("bre.field.money1");
    }

    // 单据费用
    DTO_FIELD(String, cost);
    DTO_FIELD_INFO(cost) {
        info->description = ZH_WORDS_GETTER("bre.field.cost");
    }

    //关联人员
    DTO_FIELD(String, people);
    DTO_FIELD_INFO(people) {
        info->description = ZH_WORDS_GETTER("bre.field.people");
    }

    // 审核状态
    DTO_FIELD(String, examine);
    DTO_FIELD_INFO(examine) {
        info->description = ZH_WORDS_GETTER("bre.field.examine");
    }

    // 核销状态
    DTO_FIELD(String, nucleus);
    DTO_FIELD_INFO(nucleus) {
        info->description = ZH_WORDS_GETTER("bre.field.nucleus");
    }

    // 费用状态
    DTO_FIELD(String, cse);
    DTO_FIELD_INFO(cse) {
        info->description = ZH_WORDS_GETTER("bre.field.cse");
    }

    // 发票状态
    DTO_FIELD(String, invoice);
    DTO_FIELD_INFO(invoice) {
        info->description = ZH_WORDS_GETTER("bre.field.invoice");
    }

    // 核对状态
    DTO_FIELD(String, check);
    DTO_FIELD_INFO(check) {
        info->description = ZH_WORDS_GETTER("bre.field.check");
    }

    // 制单人
    DTO_FIELD(Int32, user);
    DTO_FIELD_INFO(user) {
        info->description = ZH_WORDS_GETTER("bre.field.user");
    }

    // 备注信息
    DTO_FIELD(String, data);
    DTO_FIELD_INFO(data) {
        info->description = ZH_WORDS_GETTER("bre.field.data");
    }
};



#include OATPP_CODEGEN_END(DTO)
#endif // !_SAMPLE_QUERY_

