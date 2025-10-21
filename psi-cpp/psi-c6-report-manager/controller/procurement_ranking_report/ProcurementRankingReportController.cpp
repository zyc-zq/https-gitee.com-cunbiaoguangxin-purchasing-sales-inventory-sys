#include "stdafx.h"
#include "ProcurementRankingReportController.h"
#include"ApiHelper.h"
ProcurementRankingPageJsonVO::Wrapper ProcurementRankingReportController::execQueryProcurementRanking(const ProcurementRankingQuery::Wrapper& query)
{
	return ProcurementRankingPageJsonVO::createShared();
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProcurementRankingReportController::execExportProcurementRanking(const ProcurementRankingQuery::Wrapper& query)
{
	return std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>();
}
