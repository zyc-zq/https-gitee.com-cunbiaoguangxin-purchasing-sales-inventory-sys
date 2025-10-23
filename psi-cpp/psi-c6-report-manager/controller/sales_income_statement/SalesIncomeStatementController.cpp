#include "SalesIncomeStatementController.h"
SalesIncomeStatementPageVO::Wrapper SalesIncomeStatementController::execQuerySDR(const SalesIncomeStatementQuery::Wrapper& query)
{
	auto pageVo = SalesIncomeStatementPageVO::createShared();
	return pageVo;
}
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SalesIncomeStatementController::execQuerySDRX(const SalesIncomeStatementQuery::Wrapper& query)
{
	auto body = oatpp::String("");
	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);
	resp->putHeader("Content_Type", "application/octet-stream");
	resp->putHeader("Content_Disposition", "attachment;filename=\"sales_income_statement.xlsx\"");
	return resp;
}