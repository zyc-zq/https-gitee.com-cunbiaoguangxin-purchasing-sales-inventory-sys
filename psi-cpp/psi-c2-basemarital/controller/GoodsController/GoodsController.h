#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"
#include "domain/vo/GoodsVO/GoodsVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("goods.tag")

class GoodsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(GoodsController);
public:
	// 查询所有客户接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("goods.query-all.summary"), queryAllCus, GoodsQuery, GoodsListPageJsonVO::Wrapper, API_TAG);
	// 查询所有客户接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/goods", queryAllCus, GoodsQuery, executeQueryAll(query));

private:
	// 查询所有客户
	GoodsListPageJsonVO::Wrapper executeQueryAll(const GoodsQuery::Wrapper& query);
};