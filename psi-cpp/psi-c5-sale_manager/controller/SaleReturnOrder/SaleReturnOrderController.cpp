#include "stdafx.h"
#include "SaleReturnOrderController.h"
#include "../../service/SreService/SreService.h"

//退货单分页查询数据
SreListJsonVO::Wrapper SaleReturnOrderController::execSreQueryList(const SreListQuery::Wrapper& query) {
     SreService service;
     auto result = service.listAll(query);
     auto jvo = SreListJsonVO::createShared();
     jvo->success(result);
     return jvo;
}

//退货单详情查询数据
SreDetailJsonVO::Wrapper SaleReturnOrderController::execSreQueryDetail(const SreDetailQuery::Wrapper& query) {
    SreService service;
    auto result = service.getDetail(query);
    auto jvo = SreDetailJsonVO::createShared();
    jvo->success(result);
    return jvo;
}

//退货单
SreAddJsonVO::Wrapper SaleReturnOrderController::execSreAddList(const SreAddDTO::Wrapper& dto) {
	auto jvo = SreAddJsonVO::createShared();
    SreService service;
    string id = service.addList(dto);
    jvo->success(id);
	return jvo;
}

// 执行函数：修改销售退货单
StringJsonVO::Wrapper SaleReturnOrderController::executeUpdateSre(const SreUpdateDTO::Wrapper& sreUpdateDto) {
    auto resp = StringJsonVO::createShared();
    resp->code = 200;
    resp->message = "修改销售退货单接口暂未实现业务逻辑";
    resp->data = "";
    return resp;
}

//  执行函数：导出简单报表 空实现
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleReturnOrderController::executeExportSreSimple(const SreExportSimpleQuery::Wrapper& query) {
    return {};
}

//= 执行函数：导出详细报表 空实现
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleReturnOrderController::executeExportSreDetail(const SreExportDetailQuery::Wrapper& query) {
    return {};
}

ImportResponseVO::Wrapper SaleReturnOrderController::executeImport(const SreImportDTO::Wrapper& dto) {
    return {};
}

BatchOperationVO::Wrapper SaleReturnOrderController::executeAudit(const SreAuditDTO::Wrapper& dto) {
    return {};
}

DelSaleReturnResultVO::Wrapper SaleReturnOrderController::mockDelSaleReturn(const DelSaleReturnDTO::Wrapper& dto) {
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