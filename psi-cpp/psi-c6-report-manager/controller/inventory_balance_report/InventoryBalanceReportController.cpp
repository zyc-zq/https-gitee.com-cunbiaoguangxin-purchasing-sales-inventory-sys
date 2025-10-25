#define _CRT_SECURE_NO_WARNINGS
#include "stdafx.h"
#include "InventoryBalanceReportController.h"

InventoryBalanceReportPageVO::Wrapper InventoryBalanceReportController::execQueryIBR(const InventoryBalanceReportQuery::Wrapper& query)
{
    //  定义返回对象
    auto pageVo = InventoryBalanceReportPageVO::createShared();
    // 必选字段非空校验
    if (!query->time) {        // 查询日期不能为空
        pageVo->init(nullptr, RS_PARAMS_INVALID);
        return pageVo;
    }
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>InventoryBalanceReportController::execQueryIBRX(const InventoryBalanceReportQuery::Wrapper& query)
{
    return nullptr;
    
    
}