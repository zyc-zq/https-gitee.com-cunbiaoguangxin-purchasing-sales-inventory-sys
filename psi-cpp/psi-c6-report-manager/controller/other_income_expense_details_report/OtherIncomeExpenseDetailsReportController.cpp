#include "OtherIncomeExpenseDetailsReportController.h"

OtherIncomeExpenseDetailsReportPageVO::Wrapper OtherIncomeExpenseDetailsReportController::execQueryOIEDR(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query)
{
	// 定义返回数据对象
	auto pageVO = OtherIncomeExpenseDetailsReportPageVO::createShared();
	// 参数校验,假设校验的是查询时单据类型不能为空
	if (!query->type)
	{
		pageVO->init(nullptr, RS_PARAMS_INVALID);
		return pageVO;
	}

	// 响应结果
	return pageVO;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> OtherIncomeExpenseDetailsReportController::execQueryOIEDRX(const OtherIncomeExpenseDetailsReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"other_income_expense_details_report.xlsx\"");

	return resp;
}
