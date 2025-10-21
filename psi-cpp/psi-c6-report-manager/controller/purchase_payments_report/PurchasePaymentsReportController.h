#pragma once
#ifndef _PURCHASE_PAYMENTS_REPORT_CONTROLLER_H_
#define	_PURCHASE_PAYMENTS_REPORT_CONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/purchase_payments_report/PurchasePaymentsReportQuery.h"
#include "domain/dto/purchase_payments_report/PurchasePaymentsReportDTO.h"
#include "domain/vo/purchase_payments_report/PurchasePaymentsReportVO.h"


#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("purchase_payments_report.tags.t1")

class PurchasePaymentsReportController : public oatpp::web::server::api::ApiController
{
	// 定义控制器访问入口
	API_ACCESS_DECLARE(PurchasePaymentsReportController);
	//  定义接口
public:
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("purchase_payments_report.summary"), getPurchasePaymentsReport, PurchasePaymentsReportQuery, PurchasePaymentsReportVO::Wrapper, API_TAG);
	ENDPOINT(API_M_GET, "report/purchase_payments_report", getPurchasePaymentsReport, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, PurchasePaymentsReportQuery, queryParams);
		API_HANDLER_RESP_VO(execPurchasePaymentsReportQuery(query));
	};

	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("purchase_payments_report.export.summary"), exportPurchasePaymentsReport, PurchasePaymentsReportQuery, Void, API_TAG);
	ENDPOINT(API_M_GET, "report/purchase_payments_report/export", exportPurchasePaymentsReport, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, PurchasePaymentsReportQuery, queryParams);
		execExportPurchasePaymentsReportQuery(query);
		return nullptr;
	};

private:
	PurchasePaymentsReportVO::Wrapper execPurchasePaymentsReportQuery(const PurchasePaymentsReportQuery::Wrapper& query);
	std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> execExportPurchasePaymentsReportQuery(const PurchasePaymentsReportQuery::Wrapper& query);

};


#include OATPP_CODEGEN_END(ApiController)

#endif // !_PURCHASE_PAYMENTS_REPORT_CONTROLLER_H_