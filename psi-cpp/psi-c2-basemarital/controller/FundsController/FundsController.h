#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#ifndef _FUNDSCONTROLLER_H_
#define _FUNDSCONTROLLER_H_

#include OATPP_CODEGEN_BEGIN(ApiController)


#define API_TAG ZH_WORDS_GETTER("cus.tag")

class FundsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(FundsController);
public:


private:

};

#include OATPP_CODEGEN_END(ApiController)

#endif //!_FUNDSCONTROLLER_H_
