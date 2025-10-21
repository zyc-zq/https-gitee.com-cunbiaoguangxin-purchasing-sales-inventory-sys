#include "SalesSummaryReportController.h"

SalesSummaryReportPageVO::Wrapper SalesSummaryReportController::execQuerySDR(const SalesSummaryReportQuery::Wrapper& query)
{
	auto pageVo = SalesSummaryReportPageVO::createShared();
	return pageVo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SalesSummaryReportController::execQuerySDRX(const SalesSummaryReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"sales_summary_report.xlsx\"");

	return resp;
}
