#include "stdafx.h"
#include "CashBankListController.h"
#include "ApiHelper.h"
CashBankListPageJsonVO::Wrapper CashBankListController::execQueryCashBankList(const CashBankListQuery::Wrapper& query)
{
	return {};
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CashBankListController::execExportCashBankList(const CashBankListQuery::Wrapper& query)
{
	return std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>();
}