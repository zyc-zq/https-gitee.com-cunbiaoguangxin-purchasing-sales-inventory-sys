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
	

private: 

};

#include OATPP_CODEGEN_END(ApiController)

#endif // !_CUSTOMER_CONTROLLER_H