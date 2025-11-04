#include "stdafx.h"
#include "SaleOrderController.h"
#include "service/SorService/SorService.h"
#include "service/SorInfoService/SorInfoService.h"


//获取销售订单列表
SaleOrderListPageJsonVO::Wrapper SaleOrderController::executeQueryAllSaleOrder(const SaleOrderListQuery::Wrapper& query) {
    SorService sors;
    auto vo = SaleOrderListPageJsonVO::createShared();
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

SO_by_saleJsonVO::Wrapper SaleOrderController::executeAddSO(const SellGenerateDTO::Wrapper& dto)
{
    /*
        因为销售订单需要审核后才能生成销售单，所以DTO在销售订单层面一定是合法的
        所以销售单安全检查只需要处理与销售订单不一致的部分
        
        但是生成的销售单并不是真的销售单，只是响应给前端的一个“语法糖”，所以不能调用DO
        
    */
    SorService sr;
 
    auto data = sr.getSellGenerateData(dto);
    
    return data;
}

PO_by_saleJsonVO::Wrapper SaleOrderController::executeAddPO(const PurchaseGenerateDTO::Wrapper& dto)
{
    SorService sr;

    auto data = sr.getPurchaseGenerateData(dto);

    return data;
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

Boolean SaleOrderController::execSorImport(const PayloadDTO& payload,const SorImportDTO::Wrapper& dto)
{
    SorService service;
    return Boolean(service.importData(payload,dto));
}
