#ifndef GOODSCONTROLLER_H
#define GOODSCONTROLLER_H


#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/GoodsVO/GoodsVO.h"
#include "domain/dto/GoodsDTO/GoodsDTO.h"
#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("goods.tag")

class GoodsController : public oatpp::web::server::api::ApiController
{ 
	API_ACCESS_DECLARE(GoodsController);
public:
	// 定义查询所有商品信息接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("goods.query-all.summary"), queryAllGoods, GoodsQuery, GoodsListPageJsonVO::Wrapper, API_TAG);
	// 定义查询所有商品信息接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/goods", queryAllGoods, GoodsQuery, executeQueryAll(query));

	// 定义获取商品详细信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.query-one.summary"), queryOneGood, GoodsDetailJsonVO::Wrapper, API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("goods.field.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
	);
	// 定义获取商品详细信息接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/goods/detail", queryOneGood, QUERY(String, id), executeQueryOne(id));

	// 定义新增商品信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.add.summary"), addGood, StringJsonVO::Wrapper, API_TAG);
	// 定义新增商品信息接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/goods ", addGood, BODY_DTO(GoodsAddDTO::Wrapper, dto), executeAdd(dto));

	// 定义获取商品选择列表描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.specs.list"), queryGoodSpecs, GoodsSpecJsonVO::Wrapper, API_TAG);
	// 定义获取商品选择列表端点（修正 Handler 名与路由）
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/goods/specs", queryGoodSpecs, QUERY(String, id), executeGetSpecs(id));


private:
	//查询所有商品
	GoodsListPageJsonVO::Wrapper executeQueryAll(const GoodsQuery::Wrapper& query);
	//获取商品详细信息
	GoodsDetailJsonVO::Wrapper executeQueryOne(const oatpp::String& id);
	//添加商品
	StringJsonVO::Wrapper executeAdd(const GoodsAddDTO::Wrapper& dto);
	// 获取商品规格/型号列表（按商品 id 返回规格集合）
	GoodsSpecJsonVO::Wrapper executeGetSpecs(const oatpp::String& id);
};
#undef API_TAG

#include OATPP_CODEGEN_END(ApiController)
#endif


