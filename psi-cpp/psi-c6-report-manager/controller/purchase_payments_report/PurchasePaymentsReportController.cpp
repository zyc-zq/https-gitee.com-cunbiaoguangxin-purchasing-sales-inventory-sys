#include "stdafx.h"
#include "service/purchase_payments_report/PurchasePaymentsReportService.h"
#include "../ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"
//FastDFS
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"
#include "PurchasePaymentsReportController.h"

// 查询接口
PurchasePaymentsReportPageVO::Wrapper PurchasePaymentsReportController::execQueryPPR(const PurchasePaymentsReportQuery::Wrapper& query)
{
	auto pageVo = PurchasePaymentsReportPageVO::createShared();

	// 非空校验
	if (query->end_date || query->start_date)
	{
		pageVo->init(nullptr, RS_PARAMS_INVALID);
		return pageVo;
	}
	PurchasePaymentsReportService service;

	auto result = service.listAll(query);

	pageVo->success(result);

	return pageVo;
}
// 导出接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> PurchasePaymentsReportController::execQueryPPRX(const PurchasePaymentsReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"purchase_payments_report.xlsx\"");

	return resp;
}