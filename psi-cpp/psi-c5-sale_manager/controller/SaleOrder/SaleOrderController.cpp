#include "stdafx.h"
#include "SaleOrderController.h"
#include "service/SorService/SorService.h"
#include "service/SorInfoService/SorInfoService.h"
#include "oatpp/core/base/Environment.hpp"
#include "oatpp/core/utils/ConversionUtils.hpp"
// 在 SorDAO.cpp 顶部定义（仅用于调试）
#ifndef LOG_INFO
#define LOG_INFO std::cout << "[INFO] "
#endif

//获取销售订单列表
SaleOrderListPageJsonVO::Wrapper SaleOrderController::executeQueryAllSaleOrder(const SaleOrderListQuery::Wrapper& query) {
    SorService sors;
    auto vo = SaleOrderListPageJsonVO::createShared();
    // 打印 query 对象的值，用于调试
    LOG_INFO << "Query customer: " << (query->customer ? query->customer.getValue("") : "NULL");
    //这里不用查询是因为查询不到也是正常情况，返回空列表即可
    vo->success(sors.listAll(query));
	return vo;
}

//获取销售订单详情
SaleOrderDetailJsonVO::Wrapper SaleOrderController::executeQuerySaleOrderDetail(const String& id) {
    SorInfoService soris;
    auto vo = SaleOrderDetailJsonVO::createShared();
    auto data = soris.getSaleOrderDetail(id);
    if (data) {
        vo->success(data);
    }
    else {
        vo->fail({});
    }
	return vo;
}

StringJsonVO::Wrapper SaleOrderController::executeAddSO(const addSO_by_saleDTO::Wrapper& dto)
{
	return {};
}//你开下这个接口的Service和DAO和MApper

//新增销售订单
StringJsonVO::Wrapper SaleOrderController::executeAddPO(const addPO_by_saleDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper SaleOrderController::executeAddSaleOrder(const SaleOrderAddDTO::Wrapper& dto) {
    SorService sors;
    auto vo = StringJsonVO::createShared();
    auto id = sors.saveData(dto);
    if (id == "") {
        cout << "false" << endl;
        vo->fail({});
    }
    else {
        vo->success(id);
    }
	return vo;
}

SorDeleteResultVO::Wrapper SaleOrderController::mockBatchDelete(const SorDeleteDTO::Wrapper& dto) {
	return std::make_shared<SorDeleteResultVO>();
}

SorAuditResultVO::Wrapper SaleOrderController::mockBatchApprove(const SorAuditDTO::Wrapper& dto) {
	return std::make_shared<SorAuditResultVO>();
}

SorAuditResultVO::Wrapper SaleOrderController::mockBatchUnapprove(const SorAuditDTO::Wrapper& dto) {
	return std::make_shared<SorAuditResultVO>();
}

StringJsonVO::Wrapper SaleOrderController::executeUpdateSor(const SorUpdateDTO::Wrapper& dto)
{
    auto jvo = StringJsonVO::createShared();
    jvo->success("update success");
    return jvo;
}

StringJsonVO::Wrapper SaleOrderController::executeExportSimple(const SorExportSimpleDTO::Wrapper& dto)
{
    auto jvo = StringJsonVO::createShared();
    jvo->success("export simple success");
    return jvo;
}

StringJsonVO::Wrapper SaleOrderController::executeExportDetail(const SorExportDetailDTO::Wrapper& dto)
{
    auto jvo = StringJsonVO::createShared();
    jvo->success("export detail success");
    return jvo;
}

Boolean SaleOrderController::execSorImport(const SorImportDTO::Wrapper& dto)
{
    return Boolean();
}
