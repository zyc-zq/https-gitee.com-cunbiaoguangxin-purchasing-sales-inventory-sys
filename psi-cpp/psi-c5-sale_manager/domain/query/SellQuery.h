#pragma once

//销售单

#ifndef _SELLQUERY_H_
#define _SELLQUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h" 

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售单列表（条件+分页）
class SellListQuery : public PageQuery {
    DTO_INIT(SellListQuery, PageQuery);
    // 销售单id
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("sell.fileld.id"));
    // 关联单据|SOURCE
    API_DTO_FIELD_DEFAULT(String, source, ZH_WORDS_GETTER("sell.fileld.source"));
    // 所属组织
    API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("sell.fileld.frame"));
    // 客户
    API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("sell.fileld.customer"));
    // 单据时间
    API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("sell.fileld.time"));
    // 单据编号
    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("sell.fileld.number"));
    // 单据金额
    API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("sell.fileld.total"));
    // 实际金额
    API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("sell.fileld.actual"));
    // 实收金额
    API_DTO_FIELD_DEFAULT(Float64, money, ZH_WORDS_GETTER("sell.fileld.money"));
    // 单据费用
    API_DTO_FIELD_DEFAULT(Float64, cost, ZH_WORDS_GETTER("sell.fileld.cost"));
    // 结算账户
    API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sell.fileld.account"));
    // 关联人员
    API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("sell.fileld.people"));
    // 物流信息
    API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("sell.fileld.logistics"));
    // 单据附件
    API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("sell.fileld.file"));
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sell.fileld.data"));
    // 扩展信息
    API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("sell.fileld.more"));
    // 审核状态[0:未审核|1:已审核]
    API_DTO_FIELD_DEFAULT(Int32, examine, ZH_WORDS_GETTER("sell.fileld.examine"));
    // 核销状态[0:未核销|1:部分核销|2:已核销]
    API_DTO_FIELD_DEFAULT(Int32, nucleus, ZH_WORDS_GETTER("sell.fileld.nucleus"));
    // 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
    API_DTO_FIELD_DEFAULT(Int32, cse, ZH_WORDS_GETTER("sell.fileld.cse"));
    // 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]
    API_DTO_FIELD_DEFAULT(Int32, invoice, ZH_WORDS_GETTER("sell.fileld.invoice"));
    // 核对状态[0:未核对|1:已核对]
    API_DTO_FIELD_DEFAULT(Int32, check, ZH_WORDS_GETTER("sell.fileld.check"));
    // 制单人
    API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("sell.fileld.user"));
};

// 获取销售单详情
class SellDetailQuery : public oatpp::DTO
{

    DTO_INIT(SellDetailQuery, DTO);

    // 销售单 ID
    API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sell.field.listid"), true);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_SELLQUERY_H_