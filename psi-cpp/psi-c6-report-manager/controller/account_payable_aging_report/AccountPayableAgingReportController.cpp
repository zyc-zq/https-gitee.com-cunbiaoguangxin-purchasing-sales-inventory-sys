#define _CRT_SECURE_NO_WARNINGS
#include "stdafx.h"
#include "AccountPayableAgingReportController.h"
#include "service/account_payable_aging_report/AccountPayableAgingReportService.h"

//查询接口
AccountPayableAgingReportPageVO::Wrapper AccountPayableAgingReportController::execQueryAPAR(const AccountPayableAgingReportQuery::Wrapper& query)
{
    // 定义返回对象
    auto pageVo = AccountPayableAgingReportPageVO::createShared();
    
    
    // 必选字段非空校验：类型不能为空
    if (!query->type) {
        pageVo->init(nullptr, RS_PARAMS_INVALID);
        return pageVo;
    }
    
    

    try {
        // 调用 Service 层查询数据
        AccountPayableAgingReportService service;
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

//导出接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> AccountPayableAgingReportController::execQueryAPARX(const AccountPayableAgingReportQuery::Wrapper& query)
{
    
    return nullptr;
    
}