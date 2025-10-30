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

SorDeleteResultVO::Wrapper SaleOrderController::mockBatchDelete(const SorDeleteDTO::Wrapper& dto) {
    auto result = SorDeleteResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;

    if (!dto || !dto->orderIds) {
        return result; // 全为0，表示无操作
    }

    SorService service;
    const auto& ids = dto->orderIds;

    for (const auto& id : *ids) {
        if (id && !id->empty()) {
            if (service.removeData(dto)) { 
                result->successCount= result->successCount+1;
            }
            else {
                result->failureCount= result->failureCount+1;
            }
        }
        else {
            result->failureCount= result->failureCount; 
        }
    }

    return result;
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
