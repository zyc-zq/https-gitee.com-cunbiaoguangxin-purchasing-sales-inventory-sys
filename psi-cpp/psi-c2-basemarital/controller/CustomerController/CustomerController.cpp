#include "stdafx.h"
#include "CustomerController.h"
#include "service/CustomerService/CustomerService.h"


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


StringJsonVO::Wrapper CustomerController::execUploadOne(std::shared_ptr<IncomingRequest> request)
{
	return {};
}


std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CustomerController::execDownloadFile(const String& filename)
{
	// 构建文件全路径
	std::string fullPath = "public/static/" + URIUtil::urlDecode(filename.getValue(""));

	// 读取文件
	auto fstring = String::loadFromFile(fullPath.c_str());

	// 判断是否读取成功
	if (!fstring)
	{
		std::cerr << "Failed to open file: " << std::strerror(errno) << std::endl;
		return createResponse(Status::CODE_404, "File Not Found");
	}

	// 创建响应头
	auto response = createResponse(Status::CODE_200, fstring);

	// 设置响应头信息
	response->putHeader("Content-Disposition", "attachment; filename=" + filename.getValue(""));

	// 影响成功结果
	return response;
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