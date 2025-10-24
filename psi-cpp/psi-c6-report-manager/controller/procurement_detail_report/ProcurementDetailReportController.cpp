#include "ProcurementDetailReportController.h"
//查询接口
ProcurementDetailReportPageVO::Wrapper ProcurementDetailReportController::execQuerySDR(const ProcurementDetailReportQuery::Wrapper& query)
{
	auto jvo = ProcurementDetailReportPageVO::createShared();

	//非空校验
	if (query->end_date || query->start_date)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	return jvo;
}
//导出接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProcurementDetailReportController::execQuerySDRX(const ProcurementDetailReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"procurement_detail_report.xlsx\"");

	return resp;
}
