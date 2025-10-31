#pragma once
#ifndef PROCUREMENT_DETAIL_REPORT_SERVICE_H
#define PROCUREMENT_DETAIL_REPORT_SERVICE_H

#include "domain/query/sales_summary_report/SalesSummaryReportQuery.h"
#include "domain/dto/sales_summary_report/SalesSummaryReportDTO.h"
#include "dao/sales_summary_report/SalesSummaryReportDAO.h"
#include "dao/sales_summary_report/SalesSummaryReportMapper.h"
#include "domain/do/sales_summary_report/SalesSummaryReportDO.h"
class SalesSummaryReportService
{
public:
	// 返回分页 DTO（声明必须与 .cpp 定义完全一致）
	SalesSummaryReportPageDTO::Wrapper listAll(const SalesSummaryReportQuery::Wrapper& query);
};

#endif // PROCUREMENT_DETAIL_REPORT_SERVICE_H
