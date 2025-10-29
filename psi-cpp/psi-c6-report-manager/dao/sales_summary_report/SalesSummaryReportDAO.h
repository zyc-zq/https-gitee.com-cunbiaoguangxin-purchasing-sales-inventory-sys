#pragma once

#ifndef _SalesSummaryReport_DAO_
#define _SalesSummaryReport_DAO_
#include "BaseDAO.h"
#include "../../domain/do/sales_summary_report/SalesSummaryReportDO.h"
#include "../../domain/query/sales_summary_report/SalesSummaryReportQuery.h"


class SalesSummaryReportDAO : public BaseDAO
{
public:
    std::list<SalesSummaryReportViewDO> selectWithPage(const SalesSummaryReportQuery::Wrapper& query);

    // 获取总记录数（用于分页计算）
    uint64_t getCount(const SalesSummaryReportQuery::Wrapper& query);

public:
    std::string buildSalesSubQuery(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params);
    std::string buildReturnSubQuery(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params);
    std::string buildSalesCondition(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params);
    std::string buildReturnCondition(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params);
    std::string buildFinalCondition(const SalesSummaryReportQuery::Wrapper& query, SqlParams& params);
};

#endif // !_SalesSummaryReport_DAO_H_

