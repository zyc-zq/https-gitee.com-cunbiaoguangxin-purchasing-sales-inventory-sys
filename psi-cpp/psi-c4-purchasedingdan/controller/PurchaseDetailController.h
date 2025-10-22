#ifndef _PURCHASEDETAIL_CONTROLLER_
#define _PURCHASEDETAIL_CONTROLLER_

#include"ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/PurchaseDetailQuery.h"
#include "domain/dto/PurchaseDetailDTO.h"
#include "domain/vo/PurchaseDetailVO.h"

// 0 定义API控制器使用宏
#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("purchase.tag")

/**
 * 采购单数据控制器，演示基础接口的使用
 */
class PurchaseDetailController : public oatpp::web::server::api::ApiController
{
    // 定义控制器访问入口
    API_ACCESS_DECLARE(PurchaseDetailController);
public: // 定义接口
    // 获取指定采购订单详情接口描述
    API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("purchase.detail.tag"), queryOnePurchaseDetail, PurchaseDetailJsonVO::Wrapper, API_TAG,
        API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("purchase.detail.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
    );
    // 获取指定采购订单详情接口端点
    API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/purchase/detail", queryOnePurchaseDetail, QUERY(String, id), executeQueryOne(id));

private: // 定义接口执行函数
    // 获取指定采购订单详情
    PurchaseDetailJsonVO::Wrapper executeQueryOne(const String& id);
};

#undef API_TAG

// 0 取消API控制器使用宏
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif // _PURCHASEDETAIL_CONTROLLER_