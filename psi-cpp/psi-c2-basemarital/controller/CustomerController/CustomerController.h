
#ifndef _CUSTOMERCONTROLLER_H
#define _CUSTOMERCONTROLLER_H



#include <ApiHelper.h>
#include <Macros.h>
#include "ServerInfo.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/CustomerQuery/CustomerQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"
#include "domain/dto/CustomerDTO/CustomerDTO.h"
#include "service/CustomerService/CustomerService.h"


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

        API_DEF_ADD_TAG(ZH_WORDS_GETTER("Customer.get.title"));

        API_DEF_ADD_AUTH();

        info->addResponse<oatpp::Object<CustomerAddResponseVO>>(Status::CODE_200, "application/json");

        info->addResponse<oatpp::Object<CustomerAddResponseVO>>(Status::CODE_400, "application/json");



        //info->addConsumes<oatpp::Object<CustomerDTO>>("application/json");




    }
    ENDPOINT("POST", "/api/customer/add", addCustomer, BODY_DTO(CustomerDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME);
   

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
    ENDPOINT("POST", "/api/customer/update", updateCustomer, BODY_DTO(CustomerDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME);
    
};

#include OATPP_CODEGEN_END(ApiController)


#endif


