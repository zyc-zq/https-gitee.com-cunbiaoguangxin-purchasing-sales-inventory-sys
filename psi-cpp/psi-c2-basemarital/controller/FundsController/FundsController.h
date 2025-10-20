#ifndef _FUNDS_CONTROLLER_H
#define _FUNDS_CONTROLLER_H



#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class FundsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(FundsController);
public:


private:

};

#include OATPP_CODEGEN_END(ApiController)
#endif // !_FUNDS_CONTROLLER_H