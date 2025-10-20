#ifndef _AddDeleteOrderController_H_
#define _AddDeleteOrderController_H_

#include "domain/dto/AddDeleteOrderDTO.h"
#include "domain/vo/AddDeleteOrderVO.h"
#include "ApiHelper.h"
#include "oatpp/web/server/api/ApiController.hpp"
#include "oatpp/core/macro/codegen.hpp"
#include "domain/vo/BaseJsonVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController) ///< Begin ApiController codegen section

class AddDeleteOrderController : public oatpp::web::server::api::ApiController {
public: 
	AddDeleteOrderController(OATPP_COMPONENT(std::shared_ptr<ObjectMapper>, objectMapper) /* Inject object mapper */)
		: oatpp::web::server::api::ApiController(objectMapper) {
		setDefaultAuthorizationHandler(std::make_shared<CustomerAuthorizeHandler>());
	}

    static std::shared_ptr<AddDeleteOrderController> createShared(std::shared_ptr<ObjectMapper>& objectMapper = (*((std::shared_ptr<ObjectMapper>*) oatpp::base::Environment::getComponent(typeid(std::shared_ptr<ObjectMapper>).name())))) {
        return std::make_shared<AddDeleteOrderController>(objectMapper);
    };

//    AddDeleteOrderController(std::shared_ptr<ObjectMapper>& objectMapper = (*((std::shared_ptr<ObjectMapper>*) oatpp::base::Environment::getComponent(typeid(std::shared_ptr<ObjectMapper>).name())))) : oatpp::web::server::api::ApiController(objectMapper) {
//        setDefaultAuthorizationHandler(std::make_shared<CustomerAuthorizeHandler>());
//    } 
//
//
//    explicit AddDeleteOrderController(const std::shared_ptr<oatpp::data::mapping::ObjectMapper>& objectMapper)
//        : oatpp::web::server::api::ApiController(objectMapper) {
//        setDefaultAuthorizationHandler(std::make_shared<CustomerAuthorizeHandler>());
//    }



    ENDPOINT_INFO(addOrder) {
        info->summary = "Add purchase order.";
        //info->addConsumes<Object<AddOrderDTO>>("application/json");
        //info->addResponse<Object<StringJsonVO>>(Status::CODE_200, "application/json");
    }
    ENDPOINT("POST", "/purchasedingdan/add", addOrder, BODY_DTO(AddOrderDTO::Wrapper, dto)) {
        //auto vo = execAddOrder(dto);
        //return createDtoResponse()
        return createResponse(Status::CODE_200, "Hello World!");
    }


    ENDPOINT_INFO(deleteOrder) {
        info->summary = "Delete order.";
    }
    ENDPOINT("DELETE", "/purchasedingdan/delete", deleteOrder) {
        return createResponse(Status::CODE_200, "Hello World!");
    }

private:
    AddOrderJsonVO::Wrapper execAddOrder(const AddOrderDTO::Wrapper& dto);
    DeleteOrderJsonVO::Wrapper execDeleteOrder(const DeleteOrderDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController) ///< End ApiController codegen section

#endif // _AddDeleteOrderController_H_

