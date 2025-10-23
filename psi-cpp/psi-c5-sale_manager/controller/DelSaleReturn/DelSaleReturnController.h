#pragma once
#ifndef _DEL_SALE_RETURN_CONTROLLER_H_
#define _DEL_SALE_RETURN_CONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/dto/DelSaleReturn/DelSaleReturnDto.h"
#include "domain/vo/DelSaleReturn/DelSaleReturnVo.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG_SALE_RETURN ZH_WORDS_GETTER("sale.return.tag")

class DelSaleReturnController : public oatpp::web::server::api::ApiController {
    API_ACCESS_DECLARE(DelSaleReturnController);
public:
    // 删除销售退货单
    //描述
    ENDPOINT_INFO(delSaleReturn) {
        API_DEF_ADD_AUTH();
        info->summary = "Delete Sale Return Orders";
        info->addTag(API_TAG_SALE_RETURN);
        info->addResponse<Object<DelSaleReturnResultVO>>(Status::CODE_200, "application/json");
    }
    //实现
    ENDPOINT(API_M_POST, "/api/sale-return/delete", delSaleReturn,
        BODY_DTO(DelSaleReturnDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
        API_HANDLER_RESP_VO(mockDelSaleReturn(dto));
    }

private:
    // 模拟执行逻辑
    DelSaleReturnResultVO::Wrapper mockDelSaleReturn(const DelSaleReturnDTO::Wrapper& dto) {
        auto result = DelSaleReturnResultVO::createShared();
        if (dto && dto->returnIds && dto->returnIds->size() > 0) {
            result->successCount = (v_int32)dto->returnIds->size();
            result->failureCount = 0;
        }
        else {
            result->successCount = 0;
            result->failureCount = 1;
            result->failedReturnIds = { "EMPTY_INPUT" };
        }
        return result;
    }
};

#include OATPP_CODEGEN_END(ApiController)

#endif
