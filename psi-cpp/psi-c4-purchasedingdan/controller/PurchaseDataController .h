#ifndef _PUECHASEDATA_CONTROLLER_
#define _PUECHASEDATA_CONTROLLER_

#include"ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/PurchaseDataQuery.h"
#include "domain/dto/PurchaseDataDTO.h"
#include "domain/vo/PurchaseDataVO.h"

// 0 定义API控制器使用宏
#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("purchase.tag")

/**
 * 采购单数据控制器，演示基础接口的使用
 */
class PurchaseDataController : public oatpp::web::server::api::ApiController
{
    // 定义控制器访问入口
    API_ACCESS_DECLARE(PurchaseDataController);
public: // 定义接口
    // 获取生成采购单数据接口描述
    API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("purchase.data.tag"), queryOnePurchaseData, PurchaseDataJsonVO::Wrapper, API_TAG,
        API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("purchase.data.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
    );
    // 获取客户详细信息接口端点
    API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/purchase/data", queryOnePurchaseData, QUERY(String, id), executeQueryOne(id));

private: // 定义接口执行函数
    // 获取生成采购单数据
    PurchaseDataJsonVO::Wrapper executeQueryOne(const String& id);
};

#undef API_TAG

// 0 取消API控制器使用宏
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif // _PUECHASEDATA_CONTROLLER_