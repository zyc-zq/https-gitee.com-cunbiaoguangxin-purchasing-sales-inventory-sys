#include "stdafx.h"
#include "SupplierController.h"

#include "service/SuplierService/SuplierService.h"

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
	SupplierService sse;
	auto jvo = StringJsonVO::createShared();
	// 保存数据
	auto id = sse.saveSupplier(dto);

	// 保存成功
	if (id != "")
		jvo->success(id);
	else
		jvo->fail({});
	return jvo;
}


StringJsonVO::Wrapper SupplierController::executeupdateSupplier(const SupplierUpdateDTO::Wrapper& dto)
{
	SupplierService sse;
	auto jvo = StringJsonVO::createShared();

	auto bl = sse.updateSupplier(dto);

	if (bl)
		jvo->success(dto->id.getValue({}));
	else
		jvo->fail({});
	return jvo;
}

SupplierListPageJsonVO::Wrapper SupplierController::executeQueryAll(const SupplierQuery::Wrapper& query)
{
	return {};
}

SupplierDetailJsonVO::Wrapper SupplierController::executeQueryDetail(const oatpp::String& name)
{
	return {};
}