#pragma once
#ifndef _ACCOUNTPAYABLEAGINGREPORTDTO_H
#define _ACCOUNTPAYABLEAGINGREPORTDTO_H
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
应付账款明细表 — 单条记录 DTO
*/
class AccountPayableAgingReportDTO : public oatpp::DTO
{
    DTO_INIT(AccountPayableAgingReportDTO, DTO);

    // 编号ID
    DTO_FIELD(String, id);
    DTO_FIELD_INFO(id) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.id");
    }
    // 供应商名称
    DTO_FIELD(String, name);
    DTO_FIELD_INFO(name) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.name");
    }
    // 拼音
    DTO_FIELD(String, py);
    DTO_FIELD_INFO(py) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.py");
    }
    // 单据编号
    DTO_FIELD(String, number);
    DTO_FIELD_INFO(number) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.number");
    }
    // 所属组织（frame）- 使用整型
    DTO_FIELD(String, frame);
    DTO_FIELD_INFO(frame) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.frame");
    }
    // 供应商 ID
    DTO_FIELD(String, user);
    DTO_FIELD_INFO(user) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.user");
    }
    // 应付款
    DTO_FIELD(Float64, cw);  // 累计应付
    DTO_FIELD_INFO(cw) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.cw");
    }
    // 余额
    DTO_FIELD(Float64, balance);
    DTO_FIELD_INFO(balance) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.balance");
    }
    // 累计已付
    DTO_FIELD(Float64, pia); // 累计已付
    DTO_FIELD_INFO(pia) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.pia");
    }
    // 单据类别
    DTO_FIELD(String, category);
    DTO_FIELD_INFO(category) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.category");
    }

    // 备注 / data
    DTO_FIELD(String, data);
    DTO_FIELD_INFO(data) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.data");
    }
    // 时间
     DTO_FIELD(String, time);
    DTO_FIELD_INFO(time) {
        info->description = ZH_WORDS_GETTER("account_payable_aging_report.field.time"); 
    }
};

/*
分页 DTO
*/
class AccountPayableAgingReportPageDTO : public PageDTO<AccountPayableAgingReportDTO::Wrapper>
{
    DTO_INIT(AccountPayableAgingReportPageDTO, PageDTO<AccountPayableAgingReportDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // _ACCOUNTPAYABLEAGINGREPORTDTO_H
