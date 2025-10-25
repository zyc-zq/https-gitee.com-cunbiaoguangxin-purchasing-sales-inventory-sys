#include "SalesOrderTrackingReportController.h"

SalesOrderTrackingReportPageVO::Wrapper SalesOrderTrackingReportController::execQuerySOTR(const SalesOrderTrackingReportQuery::Wrapper& query)
{
	// 定义返回数据对象
	auto pageVO = SalesOrderTrackingReportPageVO::createShared();
	// 参数校验,假设校验的是查询时排序方式不能为空
	if (!query->sort_type)
	{
		pageVO->init(nullptr, RS_PARAMS_INVALID);
		return pageVO;
	}
	
	// 响应结果
	return pageVO;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SalesOrderTrackingReportController::execQuerySOTRX(const SalesOrderTrackingReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"sales_order_tracking_report.xlsx\"");

	return resp;
}
