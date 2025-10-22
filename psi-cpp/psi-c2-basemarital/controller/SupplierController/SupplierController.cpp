#include "stdafx.h"
#include "SupplierController.h"

ListJsonVO<oatpp::web::server::api::ApiController::String>::Wrapper SupplierController::execRemove(const List<String> ids)
{
	
	return {};
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SupplierController::executeExport(const SupplierQuery::Wrapper& query)
{
	return {};
}

StringJsonVO::Wrapper SupplierController::executeImport(std::shared_ptr<IncomingRequest> request)
{
	return {};
}