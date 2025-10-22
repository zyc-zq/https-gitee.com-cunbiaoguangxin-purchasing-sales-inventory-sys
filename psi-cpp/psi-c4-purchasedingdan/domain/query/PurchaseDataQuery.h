#ifndef _PURCHASEDETAILQUERY_H_
#define _PURCHASEDETAILQUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/*
 * 采购订单详情查询对象
 *
 */

class PurchaseDataQuery : public PageQuery
{
    DTO_INIT(PurchaseDataQuery, PageQuery);
    // 采购单ID
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("purchase.data.id"));
    // 关联单据（关联采购订单BOR）
    API_DTO_FIELD_DEFAULT(String, source, ZH_WORDS_GETTER("purchase.data.source"));
    // 所属组织
    API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("purchase.data.frame"));
    // 供应商
    API_DTO_FIELD_DEFAULT(String, supplier, ZH_WORDS_GETTER("purchase.data.supplier"));
    // 单据时间
    API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("purchase.data.time"));
    // 单据编号
    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("purchase.data.number"));
    // 单据金额
    API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("purchase.data.total"));
    // 实际金额
    API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("purchase.data.actual"));
    // 实付金额
    API_DTO_FIELD_DEFAULT(Float64, money, ZH_WORDS_GETTER("purchase.data.money"));
    // 单据费用
    API_DTO_FIELD_DEFAULT(Float64, cost, ZH_WORDS_GETTER("purchase.data.cost"));
    // 结算账户
    API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("purchase.data.account"));
    // 关联人员
    API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("purchase.data.people"));
    // 物流信息
    API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("purchase.data.logistics"));
    // 单据附件
    API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("purchase.data.file"));
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("purchase.data.data"));
    // 扩展信息
    API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("purchase.data.more"));
    // 审核状态[0:未审核|1:已审核]
    API_DTO_FIELD_DEFAULT(Int32, examine, ZH_WORDS_GETTER("purchase.data.examine"));
    // 核销状态[0:未核销|1:部分核销|2:已核销]
    API_DTO_FIELD_DEFAULT(Int32, nucleus, ZH_WORDS_GETTER("purchase.data.nucleus"));
    // 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
    API_DTO_FIELD_DEFAULT(Int32, cse, ZH_WORDS_GETTER("purchase.data.cse"));
    // 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]
    API_DTO_FIELD_DEFAULT(Int32, invoice, ZH_WORDS_GETTER("purchase.data.invoice"));
    // 核对状态[0:未核对|1:已核对]
    API_DTO_FIELD_DEFAULT(Int32, check, ZH_WORDS_GETTER("purchase.data.check"));
    // 制单人
    API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("purchase.data.user"));

};

#include OATPP_CODEGEN_END(DTO)

#endif // !_PURCHASEDETAILQUERY_H_