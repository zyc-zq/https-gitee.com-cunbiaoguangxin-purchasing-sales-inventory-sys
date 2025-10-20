#include "stdafx.h"
#include "ProcurementRankingListController.h"
#include"ApiHelper.h"
ProcurementRankingPageJsonVO::Wrapper ProcurementRankingListController::execQueryProcurementRanking(const ProcurementRankingQuery::Wrapper& query)
{
	return ProcurementRankingPageJsonVO::createShared();
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProcurementRankingListController::execExportProcurementRanking(const ProcurementRankingQuery::Wrapper& query)
{
	return std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>();
}
