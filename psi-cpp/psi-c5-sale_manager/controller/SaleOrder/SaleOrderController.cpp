#include "stdafx.h"
#include "SaleOrderController.h"
#include  "../../service/SorService/SorService.h"


SaleOrderListPageJsonVO::Wrapper SaleOrderController::executeQueryAllSaleOrder(const SaleOrderListQuery::Wrapper& query) {

	return {};
}

SaleOrderDetailJsonVO::Wrapper SaleOrderController::executeQuerySaleOrderDetail(const String& id) {

	return {};
}

StringJsonVO::Wrapper SaleOrderController::executeAddSO(const addSO_by_saleDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper SaleOrderController::executeAddPO(const addPO_by_saleDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper SaleOrderController::executeAddSaleOrder(const SaleOrderAddDTO::Wrapper& dto) {
	
	return {};
}

/*SorDeleteResultVO::Wrapper SaleOrderController::mockBatchDelete(const SorDeleteDTO::Wrapper& dto) {
    auto result = SorDeleteResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;

    if (!dto || !dto->orderIds) {
        return result; // 空 DTO 或空列表，返回全 0
    }

    SorService service;

    for (const auto& id : *dto->orderIds) {
        
        if (!id) {
            result->failureCount = result->failureCount + 1;
            continue;
        }

        if (id->empty()) {
            result->failureCount= result->failureCount+1;
            continue;
        }

        try {
            // 调用 Service 删除单个 ID
            if (service.deleteById(id)) {  // ← 这里传的是 oatpp::String
                result->successCount= result->successCount+1;
            }
            else {
                result->failureCount= result->failureCount+1;
            }
        }
        catch (...) {
            result->failureCount= result->failureCount+1;
        }
    }

    return result;
}

SorAuditResultVO::Wrapper SaleOrderController::mockBatchApprove(const SorAuditDTO::Wrapper& dto) {
    SorService service;
    return service.batchApprove(dto);
}

SorAuditResultVO::Wrapper SaleOrderController::mockBatchUnapprove(const SorAuditDTO::Wrapper& dto) {
    SorService service;
    return service.batchUnapprove(dto);
}
*/
SorDeleteJsonVO::Wrapper SaleOrderController::executeBatchDelete(const SorDeleteDTO::Wrapper& dto)
{
    auto jvo = SorDeleteJsonVO::createShared();

    SorService service;
    auto result = service.batchDelete(dto);

    jvo->success(result);
    return jvo;
}

SorAuditJsonVO::Wrapper SaleOrderController::executeBatchApprove(const SorAuditDTO::Wrapper& dto)
{
    auto jvo = SorAuditJsonVO::createShared();

    SorService service;
    auto result = service.batchApprove(dto);

    jvo->success(result);
    return jvo;
}

SorAuditJsonVO::Wrapper SaleOrderController::executeBatchUnapprove(const SorAuditDTO::Wrapper& dto)
{
    auto jvo = SorAuditJsonVO::createShared();

    SorService service;
    auto result = service.batchUnapprove(dto);

    jvo->success(result);
    return jvo;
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
