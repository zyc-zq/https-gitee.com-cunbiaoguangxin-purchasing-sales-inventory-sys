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


StringJsonVO::Wrapper SupplierController::executeAddSupplier(const SupplierAddDTO::Wrapper& dto)
{
  return StringJsonVO::createShared();
}


StringJsonVO::Wrapper SupplierController::executeupdateSupplier(const SupplierUpdateDTO::Wrapper& dto)
{
  return StringJsonVO::createShared();
}
#include "SupplierController.h"

SupplierListPageJsonVO::Wrapper SupplierController::executeQueryAll(const SupplierQuery::Wrapper& query)
{
	return {};
}

SupplierDetailJsonVO::Wrapper SupplierController::executeQueryDetail(const oatpp::String& name)
{
	return {};
}