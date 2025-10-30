
#include "stdafx.h"
#include "SalesRankingReport.h"
#include "../../service/sales_ranking_report/SalesRankingReportService.h"
SalesRankingReportJsonVO::Wrapper SalesRankingReport::execSalesRankingTableQuery(const SalesRankingTableQuery::Wrapper& query) {
	auto jvo = SalesRankingReportJsonVO::createShared();
	if (!query->pageIndex || !query->pageSize) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	SalesRankingReportService service;
	auto dto = service.listAll(query);
	jvo->success(dto);
	return jvo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SalesRankingReport::execExportSalesRankingTableQuery(const SalesRankingTableQuery::Wrapper& query) {
	return nullptr;
}
