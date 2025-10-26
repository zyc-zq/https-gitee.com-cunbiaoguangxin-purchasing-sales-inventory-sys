#ifndef _PUECHASEDATA_CONTROLLER_
#define _PUECHASEDATA_CONTROLLER_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/PurchaseDataQuery.h"
#include "domain/dto/PurchaseDataDTO.h"
#include "domain/vo/PurchaseDataVO.h"

// 0 定义API控制器使用宏
#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("purchase.tag")

/**
 * 采购单数据控制器
 */
class PurchaseDataController : public oatpp::web::server::api::ApiController
{
    // 定义控制器访问入口
    API_ACCESS_DECLARE(PurchaseDataController);
public: // 定义接口

    // 获取生成采购单数据接口描述
    API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("purchase.data.tag"), queryAllPurchaseData, PurchaseDataQuery, PurchaseDataJsonVO::Wrapper, API_TAG);
    // 获取客户详细信息接口端点
    API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/purchase/data", queryAllPurchaseData, PurchaseDataQuery, executeQueryAll(query));

private: // 定义接口执行函数
    // 查询采购单数据
    PurchaseDataJsonVO::Wrapper executeQueryAll(const PurchaseDataQuery::Wrapper& query);
};

#undef API_TAG

// 0 取消API控制器使用宏
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif // _PUECHASEDATA_CONTROLLER_