#include "stdafx.h"
#include "ProcurementOrderTrackingController.h"
#include "ApiHelper.h"

ProcurementOrderTrackingPageJsonVO::Wrapper ProcurementOrderTrackingController::execQueryProcurementOrderTracking(const ProcurementOrderTrackingQuery::Wrapper& query)
{
    auto pageVO= ProcurementOrderTrackingPageJsonVO::createShared();
    if (query->type != 0 && query->type != 1)
    {
        pageVO->init(nullptr, RS_PARAMS_INVALID);
        return pageVO;
    }
    return pageVO;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProcurementOrderTrackingController::execExportProcurementOrderTracking(const ProcurementOrderTrackingQuery::Wrapper& query)
{
    return std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>();
}

