#ifndef _WAREHOUSE_CONTROLLER_H
#define _WAREHOUSE_CONTROLLER_H



#include "ApiHelper.h"

#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class WarehouseController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(WarehouseController);
public:


private:

};

#include OATPP_CODEGEN_END(ApiController)

#endif // !_WAREHOUSE_CONTROLLER_H