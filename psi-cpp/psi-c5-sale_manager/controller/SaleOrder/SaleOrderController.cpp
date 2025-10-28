#include "stdafx.h"
#include "SaleOrderController.h"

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
    
}

SorExportJsonVO::Wrapper SaleOrderController::executeExportSimple(const String docuId)
{
    
}

SorExportJsonVO::Wrapper SaleOrderController::executeExportDetail(const String docuId)
{
    
}

Boolean SaleOrderController::execSorImport(const SorImportDTO::Wrapper& dto)
{
    return Boolean();
}
