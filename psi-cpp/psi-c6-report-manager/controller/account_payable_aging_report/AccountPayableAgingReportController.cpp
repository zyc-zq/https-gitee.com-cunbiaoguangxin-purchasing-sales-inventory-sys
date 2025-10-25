#define _CRT_SECURE_NO_WARNINGS
#include "stdafx.h"
#include "AccountPayableAgingReportController.h"

//查询接口
AccountPayableAgingReportPageVO::Wrapper AccountPayableAgingReportController::execQueryAPAR(const AccountPayableAgingReportQuery::Wrapper& query)
{
    //  定义返回对象
    auto pageVo = AccountPayableAgingReportPageVO::createShared();
    // 必选字段非空校验
    if (!query->end_date || !query->start_date || !query->type) {        // 结束日期、开始日期、类型不能为空
        pageVo->init(nullptr, RS_PARAMS_INVALID);
        return pageVo;
    }
   

    return pageVo;
}

//导出接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> AccountPayableAgingReportController::execQueryAPARX(const AccountPayableAgingReportQuery::Wrapper& query)
{
    
    return nullptr;
    
}