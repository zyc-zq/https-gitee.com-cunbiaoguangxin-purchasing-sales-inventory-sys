#include "stdafx.h"
#include "SellController.h"
#include "service/SellService/SellService.h"

Boolean SellController::execSellImport(const PayloadDTO& payload, const SellImportDTO::Wrapper& dto) {
    SellService service;
    return Boolean(service.importData(payload, dto));
}

// 查询销售单列表
SellListJsonVO::Wrapper SellController::execSellQueryList(const SellListQuery::Wrapper& query)
{
    SellListJsonVO::Wrapper result = SellListJsonVO::createShared();
    return result;
}

// 查询销售单详情
SellDetailJsonVO::Wrapper SellController::execSellQueryDetail(const SellDetailQuery::Wrapper& query)
{
    SellDetailJsonVO::Wrapper result = SellDetailJsonVO::createShared();
    return result;
}

// 新增销售单
SellAddJsonVO::Wrapper SellController::execSellAddList(const SellCreateDTO::Wrapper& dto)
{
    SellAddJsonVO::Wrapper result = SellAddJsonVO::createShared();
    result->id = "S20251022001"; // 示例值
    return result;
}


//模块--慵懒的汪负责
StringJsonVO::Wrapper SellController::executeModify(const SellUpdateDTO::Wrapper& dto) {
    return {};
}
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SellController::executequerysimple(const  SellListQuery::Wrapper& query) {
    return {};
}
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SellController::executequerymore(const  SellListQuery::Wrapper& query) {

    return {};
}
//截止

SellGenerateReturnDTO::Wrapper SellController::execSellGenerateReturn(const oatpp::String& code)
{
    return SellGenerateReturnDTO::Wrapper();
}

SellAuditJsonVO::Wrapper SellController::executeBatchApprove(const SellAuditDTO::Wrapper& dto) {
    auto jvo = SellAuditJsonVO::createShared();
    SellService service;
    auto result = service.batchApprove(dto);
    jvo->success(result);
    return jvo;
}

SellAuditJsonVO::Wrapper SellController::executeBatchUnapprove(const SellAuditDTO::Wrapper& dto) {
    auto jvo = SellAuditJsonVO::createShared();
    SellService service;
    auto result = service.batchUnapprove(dto);
    jvo->success(result);
    return jvo;
}