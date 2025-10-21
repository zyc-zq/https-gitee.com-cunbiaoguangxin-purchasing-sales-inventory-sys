#include "stdafx.h"
#include "ProcurementOrderTrackingController.h"
#include "ApiHelper.h"

ProcurementOrderTrackingPageJsonVO::Wrapper ProcurementOrderTrackingController::execQueryProcurementOrderTracking(const ProcurementOrderTrackingQuery::Wrapper& query)
{
    return ProcurementOrderTrackingPageJsonVO::createShared();
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProcurementOrderTrackingController::execExportProcurementOrderTracking(const ProcurementOrderTrackingQuery::Wrapper& query)
{
    return std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>();
}

