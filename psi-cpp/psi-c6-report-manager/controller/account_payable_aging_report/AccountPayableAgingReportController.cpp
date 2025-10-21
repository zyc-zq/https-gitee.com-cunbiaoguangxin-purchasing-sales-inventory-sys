#define _CRT_SECURE_NO_WARNINGS
#include "stdafx.h"
#include "AccountPayableAgingReportController.h"

//查询接口
AccountPayableAgingReportPageVO::Wrapper AccountPayableAgingReportController::execQueryAPAR(const AccountPayableAgingReportQuery::Wrapper& query)
{
    auto pageVo = AccountPayableAgingReportPageVO::createShared();
    return pageVo;
}

//导出接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> AccountPayableAgingReportController::execQueryAPARX(const AccountPayableAgingReportQuery::Wrapper& query)
{
    
    return nullptr;
    
}