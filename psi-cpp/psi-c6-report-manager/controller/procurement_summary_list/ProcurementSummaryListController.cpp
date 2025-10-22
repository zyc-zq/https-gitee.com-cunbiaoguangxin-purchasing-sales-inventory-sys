#include "stdafx.h"
#include "ProcurementSummaryListController.h"
#include "ApiHelper.h"
ProcurementSummaryListPageJsonVO::Wrapper ProcurementSummaryListController::execQueryProcurementSummaryList(const ProcurementSummaryListQuery::Wrapper& query)
{
	return {};
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProcurementSummaryListController::execExportProcurementSummaryList(const ProcurementSummaryListQuery::Wrapper& query)
{
	return std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>();
}