#define _CRT_SECURE_NO_WARNINGS
#include "stdafx.h"
#include "InventoryBalanceReportController.h"
#include "service/inventory_balance_report/InventoryBalanceReportService.h"

InventoryBalanceReportPageVO::Wrapper InventoryBalanceReportController::execQueryIBR(const InventoryBalanceReportQuery::Wrapper& query)
{
    // 定义返回对象
    auto pageVo = InventoryBalanceReportPageVO::createShared();
    
    // 必选字段非空校验：截止日期不能为空
    if (!query->end_date) {
        pageVo->init(nullptr, RS_PARAMS_INVALID);
        return pageVo;
    }

    try {
        // 调用 Service 层查询数据
        InventoryBalanceReportService service;
        auto pageDTO = service.listAll(query);
        
        // 将 Service 返回的 PageDTO 转换为 VO
        pageVo->init(pageDTO, RS_SUCCESS);
        
        return pageVo;
    }
    catch (const std::exception& e) {
        // 异常处理：使用 RS_SERVER_ERROR 表示服务器内部错误
        pageVo->init(nullptr, RS_SERVER_ERROR);
        return pageVo;
    }
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>InventoryBalanceReportController::execQueryIBRX(const InventoryBalanceReportQuery::Wrapper& query)
{
    return nullptr;
    
    
}