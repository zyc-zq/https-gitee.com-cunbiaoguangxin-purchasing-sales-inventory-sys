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

SorDeleteResultVO::Wrapper mockBatchDelete(const SorDeleteDTO::Wrapper& dto) {
	return std::make_shared<SorDeleteResultVO>();
}

SorAuditResultVO::Wrapper mockBatchApprove(const SorAuditDTO::Wrapper& dto) {
	return std::make_shared<SorAuditResultVO>();
}

SorAuditResultVO::Wrapper mockBatchUnapprove(const SorAuditDTO::Wrapper& dto) {
	return std::make_shared<SorAuditResultVO>();
}