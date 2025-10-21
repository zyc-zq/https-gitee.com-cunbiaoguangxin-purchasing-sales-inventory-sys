#pragma once

#ifndef _PROCUREMENT_SUMMARY_LIST_QUERY_
#define _PROCUREMENT_SUMMARY_LIST_QUERY_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"
#include "ApiHelper.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class ProcurementSummaryListQuery : public PageQuery {
    DTO_INIT(ProcurementSummaryListQuery, PageQuery);

    // 商品名称
    API_DTO_FIELD_DEFAULT(String, commodityName, ZH_WORDS_GETTER("query.field.commodityName"));

    // 仓库信息
    API_DTO_FIELD_DEFAULT(String, warehouseInfo, ZH_WORDS_GETTER("query.field.warehouseInfo"));

    // 供应商
    API_DTO_FIELD_DEFAULT(String, supplier, ZH_WORDS_GETTER("query.field.supplier"));

    // 用户
    API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("query.field.user"));

    // 开始日期
    API_DTO_FIELD_DEFAULT(String, startDate, ZH_WORDS_GETTER("query.field.startDate"));

    // 结束日期
    API_DTO_FIELD_DEFAULT(String, endDate, ZH_WORDS_GETTER("query.field.endDate"));

    // 关联人员
    API_DTO_FIELD_DEFAULT(String, relatedPersonnel, ZH_WORDS_GETTER("query.field.relatedPersonnel"));

    // 分组方式（按商品、供应商、用户、人员）
    API_DTO_FIELD_DEFAULT(String, groupingMethod, ZH_WORDS_GETTER("query.field.groupingMethod"));
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_PROCUREMENT_SUMMARY_LIST_QUERY_