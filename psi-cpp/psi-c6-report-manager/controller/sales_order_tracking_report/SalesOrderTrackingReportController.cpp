#include "SalesOrderTrackingReportController.h"

SalesOrderTrackingReportPageVO::Wrapper SalesOrderTrackingReportController::execQuerySOTR(const SalesOrderTrackingReportQuery::Wrapper& query)
{
	auto pageVo = SalesOrderTrackingReportPageVO::createShared();
	return pageVo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SalesOrderTrackingReportController::execQuerySOTRX(const SalesOrderTrackingReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"sales_order_tracking_report.xlsx\"");

	return resp;
}
