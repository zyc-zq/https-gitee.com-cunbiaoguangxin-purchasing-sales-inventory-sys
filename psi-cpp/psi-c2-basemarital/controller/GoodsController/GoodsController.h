#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"
#include "domain/dto/GoodsDTO/GoodsDTO.h"
#include "domain/vo/GoodsVO/GoodsVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("goods.tag")

class GoodsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(GoodsController);
public:
	// 3.1 定义导出接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("goods.export.summary"), exportGoods, GoodsQuery, Void, API_TAG);
	// 3.2 定义导出接口处理
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/goods/export", exportGoods, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, GoodsQuery, queryParams); return execExportSample(userQuery););


private:
	std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> execExportSample(const GoodsQuery::Wrapper& query);
};

#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)