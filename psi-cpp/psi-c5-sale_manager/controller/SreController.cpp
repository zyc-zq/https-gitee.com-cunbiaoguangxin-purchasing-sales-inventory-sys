//#include "stdafx.h"
//#include "SreController.h"

#include "stdafx.h"
#include "SreController.h"
// 执行函数：修改销售退货单
StringJsonVO::Wrapper SreController::executeUpdateSre(const SreUpdateDTO::Wrapper& sreUpdateDto) {
    auto resp = StringJsonVO::createShared();
    resp->code = 200;
    resp->message = "修改销售退货单接口暂未实现业务逻辑";
    resp->data = "";
    return resp;
}

//  执行函数：导出简单报表 空实现
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SreController::executeExportSreSimple(const SreExportSimpleQuery::Wrapper& query) {
    return {};
}

//= 执行函数：导出详细报表 空实现
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SreController::executeExportSreDetail(const SreExportDetailQuery::Wrapper& query) {
    return {};
}
