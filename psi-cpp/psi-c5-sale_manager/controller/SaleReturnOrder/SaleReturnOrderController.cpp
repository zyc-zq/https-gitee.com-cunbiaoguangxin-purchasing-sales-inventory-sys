#include "stdafx.h"
#include "SaleReturnOrderController.h"

//退货单分页查询数据
SreListJsonVO::Wrapper SaleReturnOrderController::execSreQueryList(const SreListQuery::Wrapper& query) {
	SreListJsonVO::Wrapper a;
	return a;
}

//退货单详情查询数据
SreDetailJsonVO::Wrapper SaleReturnOrderController::execSreQueryDetail(const SreDetailQuery::Wrapper& query) {
	SreDetailJsonVO::Wrapper b;
	return b;
}

//退货单
SreAddJsonVO::Wrapper SaleReturnOrderController::execSreAddList(const SreAddDTO::Wrapper& dto) {
	SreAddJsonVO::Wrapper c;
	return c;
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
