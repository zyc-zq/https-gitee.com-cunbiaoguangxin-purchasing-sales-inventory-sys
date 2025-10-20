#pragma once

#ifndef _CASH_BANK_LIST_DTO_
#define _CASH_BANK_LIST_DTO_
#include "../../GlobalInclude.h"
#include "../../../lib-oatpp/include/ApiHelper.h"
#include OATPP_CODEGEN_BEGIN(DTO)

// 现金银行报表数据传输模型
class CashBankListDTO : public oatpp::DTO {
    DTO_INIT(CashBankListDTO, DTO);

    // 账户ID
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("cashBank.field.id"));

    // 账户名称
    API_DTO_FIELD_DEFAULT(String, accountName, ZH_WORDS_GETTER("cashBank.field.accountName"));

    // 单据类型
    API_DTO_FIELD_DEFAULT(String, documentType, ZH_WORDS_GETTER("cashBank.field.documentType"));

    // 所属组织
    API_DTO_FIELD_DEFAULT(String, organization, ZH_WORDS_GETTER("cashBank.field.organization"));

    // 往来单位
    API_DTO_FIELD_DEFAULT(String, businessEntity, ZH_WORDS_GETTER("cashBank.field.businessEntity"));

    // 单据时间
    API_DTO_FIELD_DEFAULT(String, documentTime, ZH_WORDS_GETTER("cashBank.field.documentTime"));

    // 单据编号
    API_DTO_FIELD_DEFAULT(String, documentNumber, ZH_WORDS_GETTER("cashBank.field.documentNumber"));

    // 收入
    API_DTO_FIELD_DEFAULT(String, income, ZH_WORDS_GETTER("cashBank.field.income"));

    // 支出
    API_DTO_FIELD_DEFAULT(String, expense, ZH_WORDS_GETTER("cashBank.field.expense"));

    // 账户余额
    API_DTO_FIELD_DEFAULT(String, accountBalance, ZH_WORDS_GETTER("cashBank.field.accountBalance"));

    // 制单人
    API_DTO_FIELD_DEFAULT(String, documentMaker, ZH_WORDS_GETTER("cashBank.field.documentMaker"));
};

// 现金银行报表分页数据传输模型
class CashBankListPageDTO : public PageDTO<CashBankListDTO::Wrapper>
{
    DTO_INIT(CashBankListPageDTO, PageDTO<CashBankListDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_CASH_BANK_LIST_DTO_