#include "stdafx.h"
#include "ProcurementSummaryListController.h"
#include "ApiHelper.h"
ProcurementSummaryListPageJsonVO::Wrapper ProcurementSummaryListController::execQueryProcurementSummaryList(const ProcurementSummaryListQuery::Wrapper& query)
{
	// 定义返回数据对象
	auto jvo = ProcurementSummaryListPageJsonVO::createShared();

	// 参数校验
	// 非空校验
	if (!query)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	//响应结果
	return jvo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProcurementSummaryListController::execExportProcurementSummaryList(const ProcurementSummaryListQuery::Wrapper& query)
{
	if (!query)
	{
		return createResponse(Status::CODE_400, "参数无效：查询条件不能为空");
	}

	return createResponse(Status::CODE_200, "导出成功");
}