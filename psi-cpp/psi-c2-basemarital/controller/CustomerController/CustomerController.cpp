#include "stdafx.h"
#include "CustomerController.h"

StringJsonVO::Wrapper CustomerController::executeModifyCustomer(const CustomerModifyDTO::Wrapper& dto) {
    return {};
}

StringJsonVO::Wrapper CustomerController::executeDeleteCustomer(const List<String>& ids) {
    return {};
}


// 查询所有客户
CustomerListPageJsonVO::Wrapper CustomerController::executeQueryAll(const CustomerQuery::Wrapper& query)
{
	return {};
}
#include "CustomerController.h"


StringJsonVO::Wrapper CustomerController::execUploadOne(std::shared_ptr<IncomingRequest> request)
{
	return {};
}


std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CustomerController::execDownloadFile(const String& filename)
{
	return {};
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>  CustomerController::execExportSample(const CustomerQuery::Wrapper& query)
{
	return {};
}


#include "CustomerController.h"

// 新增客户接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CustomerController::addCustomer(const CustomerDTO::Wrapper& dto,const std::shared_ptr<CustomerAuthorizeObject>& authObject)
{
    CustomerService customerService;

    auto vo = CustomerAddResponseVO::createShared();

    if (!dto->user || !dto->name || !dto->frame || !dto->grade || !dto->number || !dto->category) {
        vo->init(nullptr, RS_PARAMS_INVALID);
        return createDtoResponse(Status::CODE_400, vo);
    }

    vo = customerService.addCustomer(dto);
    return createDtoResponse(Status::CODE_200, vo);


}

// 修改客户接口

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CustomerController::getCustomerInfo(const CustomerGetDTO::Wrapper& dto, const std::shared_ptr<CustomerAuthorizeObject>& authObject)
{
    //CustomerService customerService;

    auto vo = CustomerGetResponseVO::createShared();

    //if (!dto->user || !dto->name || !dto->frame || !dto->grade || !dto->number || !dto->category) {
    //    vo->init(nullptr, RS_PARAMS_INVALID);
    //    return createDtoResponse(Status::CODE_400, vo);
    //}

    ////vo = customerService.updateCustomer(dto);
    return createDtoResponse(Status::CODE_200, vo);
}