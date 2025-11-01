#include "stdafx.h"
#include "CustomerController.h"
#include "service/CustomerService/CustomerService.h"
#include "ExcelComponent.h"

StringJsonVO::Wrapper CustomerController::executeModifyCustomer(const CustomerModifyDTO::Wrapper& dto) {
	CustomerService cs;
	auto res = StringJsonVO::createShared();
	auto res_id = cs.modifyCustomer(dto);
	if (res_id == dto->id.getValue("") && res_id != ""s)
	{
		res->success(res_id);
	}
	else
	{
		res->fail("");
	}
	return res;
}

StringJsonVO::Wrapper CustomerController::executeDeleteCustomer(const List<String>& ids) {
	CustomerService cs;
	auto res = StringJsonVO::createShared();
	auto res_num = cs.deleteCustomer(ids);
	if (res_num != 0)
	{
		res->success(to_string(res_num));
	}
	else
	{
		res->fail("");
	}
	return res;
}


StringJsonVO::Wrapper CustomerController::importcus(std::shared_ptr<IncomingRequest> request)
{
		//初始化
		API_MULTIPART_INIT(container, reader);

		//配置读取器
		API_MULTIPART_CONFIG_MEMO_DEFAULT(reader, -1);

		//读取数据
		request->transferBody(&reader);

		//打印上传总部分分数
		OATPP_LOGD("Multipart", "parts_count=%d", container->count());

		API_MULTIPART_PARSE_FILE_FIELD(container, "file", file);
		
		string filepath = "";
		if (file)
		{
			string filename = partfile->getFilename().getValue("");
			if (!filename || filename.getValue("") == "")filename = pfn;
			string suffix = "";
			size_t pos = pfn.rfind(".");
			if (pos != string::npos)
				suffix = pfn.substr(pos + 1);
			ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
			filepath = dfs.uploadFile(file->data(), file->size(), suffix);
			string downloadUrl = urlPrefix + filepath;
			OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());
		}

		if (!file)
		{
			auto jvo = StringJsonVO::createShared();
			jvo->fail("文件为空");
			return jvo;
		}
		auto excel = ExcelComponent().readIntoVector(file->data(), file->size(), filename);
		SupplierService service;
		bool status = service.Import(excel);

		auto jvo = StringJsonVO::createShared();
		if (status)
		{
			jvo->success(filename.getValue(""));
		}
		else
		{
			jvo->fail("");
		}
		return jvo;
	
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>  CustomerController::execExportSample(const CustomerQuery::Wrapper& query)
{
	return {};
}


#include "CustomerController.h"

// 新增客户接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CustomerController::addCustomer(const CustomerDTO::Wrapper& dto, const std::shared_ptr<CustomerAuthorizeObject>& authObject)
{
	CustomerService customerService;

	auto vo = CustomerAddResponseVO::createShared();

	if (!dto->user || !dto->name || !dto->frame || !dto->grade || !dto->number || !dto->category || !dto->py) {
		vo->init(nullptr, RS_PARAMS_INVALID);
		return createDtoResponse(Status::CODE_400, vo);
	}

	vo = customerService.addCustomer(dto);
	return createDtoResponse(Status::CODE_200, vo);


}

// 修改客户接口

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CustomerController::getCustomerInfo(const oatpp::String& customerId, const std::shared_ptr<CustomerAuthorizeObject>& authObject)
{
	CustomerService customerService;

	auto vo = CustomerGetResponseVO::createShared();

	if (customerId == nullptr || customerId->size() == 0) {
		vo->init(nullptr, RS_PARAMS_INVALID);
		return createDtoResponse(Status::CODE_200, vo);
	}

	auto dto = CustomerGetDTO::createShared();

	dto->id = customerId;

	vo = customerService.getCustomerInfo(dto);
	return createDtoResponse(Status::CODE_200, vo);
}

// 查询所有客户
CustomerListPageJsonVO::Wrapper CustomerController::executeQueryAll(const CustomerQuery::Wrapper& query)
{
	// 定义一个Service
	CustomerService service;
	// 查询数据
	auto result = service.listAll(query);
	// 响应结果
	auto jvo = CustomerListPageJsonVO::createShared();
	jvo->success(result);
	return jvo;
}