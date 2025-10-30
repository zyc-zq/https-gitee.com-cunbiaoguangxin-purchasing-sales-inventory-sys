#ifndef _PROCUREMENT_ORDER_TRACKING_CONTROLLER_
#define _PROCUREMENT_ORDER_TRACKING_CONTROLLER_
#include "domain/dto/procurement_order_tracking/ProcurementOrderTrackingDTO.h"
#include "domain/query/procurement_order_tracking/ProcurementOrderTrackingQuery.h"
#include "domain/vo/procurement_order_tracking/ProcurementOrderTrackingVO.h"
#include "ApiHelper.h"
#include OATPP_CODEGEN_BEGIN(ApiController)

class ProcurementOrderTrackingController : public oatpp::web::server::api::ApiController
{
    API_ACCESS_DECLARE(ProcurementOrderTrackingController);

public:
    // 查询接口
    API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("procurement_tracking.query.summary"), queryProcurementOrderTracking, ProcurementOrderTrackingQuery, ProcurementOrderTrackingPageJsonVO::Wrapper, ZH_WORDS_GETTER("procurement_tracking.tag1"));
    API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/procurementOrderTracking/queryOrderTracking", queryProcurementOrderTracking, QUERIES(QueryParams, queryParams), API_HANDLER_QUERY_PARAM(userQuery, ProcurementOrderTrackingQuery, queryParams); API_HANDLER_RESP_VO(execQueryProcurementOrderTracking(userQuery)););

    // 导出接口
    API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("procurement_tracking.export.summary"), exportProcurementOrderTracking, ProcurementOrderTrackingQuery, Void, ZH_WORDS_GETTER("procurement_tracking.tag1"));
    API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/procurementOrderTracking/exportOrderTracking", exportProcurementOrderTracking, QUERIES(QueryParams, queryParams), API_HANDLER_QUERY_PARAM(userQuery, ProcurementOrderTrackingQuery, queryParams); return execExportProcurementOrderTracking(userQuery););

    private:
    ProcurementOrderTrackingPageJsonVO::Wrapper execQueryProcurementOrderTracking(const ProcurementOrderTrackingQuery::Wrapper& query);
    std::shared_ptr<OutgoingResponse> execExportProcurementOrderTracking(const ProcurementOrderTrackingQuery::Wrapper& query);
};

#include OATPP_CODEGEN_END(ApiController)
#endif