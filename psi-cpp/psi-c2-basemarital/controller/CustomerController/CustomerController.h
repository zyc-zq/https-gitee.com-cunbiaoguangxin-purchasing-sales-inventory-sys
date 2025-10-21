#ifndef _CUSTOMER_CONTROLLER_H
#define _CUSTOMER_CONTROLLER_H


#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#include "domain/GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("tag")

class CustomerController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(CustomerController);
public: 
	// 修改客户信息描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("text.updateCustomer"), updateCustomer, StringJsonVO::Wrapper, API_TAG);
	// 修改客户信息端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/Customer", updateCustomer, BODY_DTO(CustomerUpdateDTO::Wrapper, dto), executeupdateCustomer(dto));

private: 
	StringJsonVO::Wrapper executeupdateCustomer(const CustomerUpdateDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController)

#endif // !_CUSTOMER_CONTROLLER_H