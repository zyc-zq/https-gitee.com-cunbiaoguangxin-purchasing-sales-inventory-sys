#include "PurchasePaymentsReportController.h"
// 查询接口
PurchasePaymentsReportPageVO::Wrapper PurchasePaymentsReportController::execQueryPPR(const PurchasePaymentsReportQuery::Wrapper& query)
{
	auto pageVo = PurchasePaymentsReportPageVO::createShared();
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