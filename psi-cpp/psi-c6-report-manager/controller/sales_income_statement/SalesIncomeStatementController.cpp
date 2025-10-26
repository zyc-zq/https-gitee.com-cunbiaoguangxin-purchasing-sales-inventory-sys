#include "SalesIncomeStatementController.h"
SalesIncomeStatementPageVO::Wrapper SalesIncomeStatementController::execQuerySDR(const SalesIncomeStatementQuery::Wrapper& query)
{
	auto jvo = SalesIncomeStatementPageVO::createShared();
	if (!query->show_or_hide_details)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	return jvo;
}
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SalesIncomeStatementController::execQuerySDRX(const SalesIncomeStatementQuery::Wrapper& query)
{
	auto body = oatpp::String("");
	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);
	resp->putHeader("Content_Type", "application/octet-stream");
	resp->putHeader("Content_Disposition", "attachment;filename=\"sales_income_statement.xlsx\"");
	return resp;
}