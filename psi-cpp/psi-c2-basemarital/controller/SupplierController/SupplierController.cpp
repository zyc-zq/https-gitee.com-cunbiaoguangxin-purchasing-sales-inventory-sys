#include "stdafx.h"
#include "SupplierController.h"
#include "../../service/SupplierService/SupplierService.h"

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
	return {};
}


StringJsonVO::Wrapper SupplierController::executeupdateSupplier(const SupplierUpdateDTO::Wrapper& dto)
{
	return {};
}

SupplierListPageJsonVO::Wrapper SupplierController::executeQueryAll(const SupplierQuery::Wrapper& query)
{
	// 创建服务对象
	SupplierService service;
	// 调用服务层获取分页数据
	auto pageData = service.listSuppliers(query);

	auto PageJson = SupplierListPageJsonVO::createShared();
	// 判断结果
	if (pageData && pageData->total > 0)
		PageJson->success(pageData);
	else
		PageJson->fail(SupplierListPageDTO::createShared());
	return PageJson;

}

SupplierDetailJsonVO::Wrapper SupplierController::executeQueryDetail(const oatpp::String& name)
{
	SupplierService service;
	auto DetailJson = SupplierDetailJsonVO::createShared();

	// 调用服务层
	auto detail = service.getSupplierDetail(name);

	if (detail)
		DetailJson->success(detail);
	else
		DetailJson->fail(SupplierDetailDTO::createShared());

	return DetailJson;
}