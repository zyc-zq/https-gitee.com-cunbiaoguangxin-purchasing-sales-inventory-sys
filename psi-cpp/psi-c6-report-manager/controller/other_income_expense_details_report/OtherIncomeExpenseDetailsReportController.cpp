#include "OtherIncomeExpenseDetailsReportController.h"

OtherIncomeExpenseDetailsReportPageVO::Wrapper OtherIncomeExpenseDetailsReportController::execQueryOIEDR(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query)
{
	auto pageVo = OtherIncomeExpenseDetailsReportPageVO::createShared();
	return pageVo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> OtherIncomeExpenseDetailsReportController::execQueryOIEDRX(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"other_income_expense_details_report.xlsx\"");

	return resp;
}
