
#ifndef _CUSTOMERCONTROLLER_H
#define _CUSTOMERCONTROLLER_H


#include "domain/dto/CustomerDTO/CustomerDTO.h"
#include "service/CustomerService/CustomerService.h"

#include "oatpp/web/server/api/ApiController.hpp"
#include "oatpp/web/mime/multipart/InMemoryDataProvider.hpp"
#include "oatpp/web/mime/multipart/FileProvider.hpp"
#include "oatpp/web/mime/multipart/Reader.hpp"
#include "oatpp/web/mime/multipart/PartList.hpp"
#include "oatpp/core/macro/codegen.hpp"
#include "oatpp/core/macro/component.hpp"

#include"domain/vo/CustomerVO/CustomerVO.h"

using namespace oatpp;
using namespace oatpp::web;
using namespace oatpp::web::mime::multipart;

#include OATPP_CODEGEN_BEGIN(ApiController)

/**
 * 客户管理控制器
 */
class CustomerController : public oatpp::web::server::api::ApiController
{


public:


    API_ACCESS_DECLARE(CustomerController);

    // 新增客户接口
    ENDPOINT_INFO(addCustomer)
    {
        API_DEF_ADD_TITLE(ZH_WORDS_GETTER("Customer.get.add"));

        API_DEF_ADD_RSP_JSON_WRAPPER(CustomerAddResponseVO);

        API_DEF_ADD_TAG(ZH_WORDS_GETTER("Customer.title"));

        API_DEF_ADD_AUTH();

        info->addResponse<oatpp::Object<CustomerAddResponseVO>>(Status::CODE_200, "application/json");

        info->addResponse<oatpp::Object<CustomerAddResponseVO>>(Status::CODE_400, "application/json");



        //info->addConsumes<oatpp::Object<CustomerDTO>>("application/json");




    }
    ENDPOINT("POST", "/api/customer/add", addCustomer, BODY_DTO(CustomerDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME)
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
    ENDPOINT_INFO(updateCustomer)
    {
        API_DEF_ADD_TITLE(ZH_WORDS_GETTER("Customer.get.updata"));

        API_DEF_ADD_RSP_JSON_WRAPPER(CustomerUpdateResponseVO);

        API_DEF_ADD_TAG(ZH_WORDS_GETTER("Customer.get.title"));

        info->addResponse<oatpp::Object<CustomerUpdateResponseVO>>(Status::CODE_200, "application/json");

        //info->addConsumes<oatpp::Object<CustomerDTO>>("application/json");

        API_DEF_ADD_AUTH();
    }
    ENDPOINT("POST", "/api/customer/update", updateCustomer, BODY_DTO(CustomerDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME)
    {
        CustomerService customerService;

        auto vo = CustomerUpdateResponseVO::createShared();

        if (!dto->user || !dto->name || !dto->frame || !dto->grade || !dto->number || !dto->category) {
            vo->init(nullptr, RS_PARAMS_INVALID);
            return createDtoResponse(Status::CODE_400, vo);
        }

        //vo = customerService.updateCustomer(dto);
        return createDtoResponse(Status::CODE_200, vo);
    }
};

#include OATPP_CODEGEN_END(ApiController)


#endif


