#include "IncomeStatementController.h"
IncomeStatementPageVO::Wrapper IncomeStatementController::execQuerySDR(const IncomeStatementQuery::Wrapper& query)
{
	auto jvo = IncomeStatementPageVO::createShared();
	if (query->end_date || query->start_date)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	return jvo;
}
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> IncomeStatementController::execQuerySDRX(const IncomeStatementQuery::Wrapper& query)
{
	auto body = oatpp::String("");
	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);
	resp->putHeader("Content_Type", "application/octet-stream");
	resp->putHeader("Content_Disposition", "attachment;filename=\"income_statement.xlsx\"");
	return resp;
}