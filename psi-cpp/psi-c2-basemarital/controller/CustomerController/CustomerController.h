#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#ifndef _CUSTOMERCONTROLLER_H_
#define _CUSTOMERCONTROLLER_H_

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class CustomerController : public oatpp::web::server::api::ApiController
{
	//定义控制器访问接口
	API_ACCESS_DECLARE(CustomerController);
public: //定义接口


private: //定义接口执行函数

};

#include OATPP_CODEGEN_END(ApiController)

#endif //!_CUSTOMERCONTROLLER_H_
