#pragma once

#ifndef _CASH_BANK_LIST_QUERY_
#define _CASH_BANK_LIST_QUERY_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"
#include "ApiHelper.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 现金银行报表分页查询对象
class CashBankListQuery : public PageQuery
{
    DTO_INIT(CashBankListQuery, PageQuery);

    // 客户
    API_DTO_FIELD(String, customer, ZH_WORDS_GETTER("cashBank.query.customer"), false, "001");

    // 供应商
    API_DTO_FIELD(String, supplier, ZH_WORDS_GETTER("cashBank.query.supplier"), false, "002");

    // 开始时间
    API_DTO_FIELD(String, startTime, ZH_WORDS_GETTER("cashBank.query.startTime"), false, "2025-10-20");

    // 结束时间
    API_DTO_FIELD(String, endTime, ZH_WORDS_GETTER("cashBank.query.endTime"), false, "2025-10-20");

    // 制单人
    API_DTO_FIELD(String, documentMaker, ZH_WORDS_GETTER("cashBank.query.documentMaker"), false, "003");

    // 资金账户
    API_DTO_FIELD(String, fundAccount, ZH_WORDS_GETTER("cashBank.query.fundAccount"), false, "0001");
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_CASH_BANK_LIST_QUERY_