#include "SalesSummaryReportController.h"

//如果参数合法，返回分页查询的vo，否则返回上传参数异常
SalesSummaryReportPageVO::Wrapper SalesSummaryReportController::execQuerySSR(const SalesSummaryReportQuery::Wrapper& query)
{
	auto pageVo = SalesSummaryReportPageVO::createShared();

	// 参数校验
	// 非空校验
	int i = query->according;
	if (i<0 || i>3)
	{
		pageVo->init(nullptr, RS_PARAMS_INVALID);
		return pageVo;
	}
	return pageVo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SalesSummaryReportController::execQuerySSRX(const SalesSummaryReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"sales_summary_report.xlsx\"");

	return resp;
}
