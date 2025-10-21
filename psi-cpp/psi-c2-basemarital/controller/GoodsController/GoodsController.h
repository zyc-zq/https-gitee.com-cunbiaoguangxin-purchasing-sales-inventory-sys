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
	// 查询所有商品信息接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("goods.query-all.summary"), queryAllCus, GoodsQuery, GoodsListPageJsonVO::Wrapper, API_TAG);
	// 查询所有商品信息接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/goods", queryAllCus, GoodsQuery, executeQueryAll(query));

	// 获取商品详细信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.query-one.summary"), queryOneCus, GoodsDetailJsonVO::Wrapper, API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("goods.field.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
	);
	// 获取商品详细信息接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/goods/detail", queryOneCus, QUERY(String, id), executeQueryOne(id));

	// 添加商品接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.add.summary"), addCus, StringJsonVO::Wrapper, API_TAG);
	// 添加商品接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/goods", addCus, BODY_DTO(GoodsAddDTO::Wrapper, dto), executeAdd(dto));

	// 修改商品接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.modify.summary"), modifyCus, StringJsonVO::Wrapper, API_TAG)
	// 修改商品接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/goods", modifyCus, BODY_DTO(GoodsDetailDTO::Wrapper, dto), executeModify(dto))

	// 删除商品接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.remove.summary"), removeCus, ListJsonVO<String>::Wrapper, API_TAG)
	// 删除商品接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/goods", removeCus, BODY_DTO(List<String>, ids), executeRemove(ids))


private:
	GoodsListPageJsonVO::Wrapper executeQueryAll(const GoodsQuery::Wrapper& query);
	GoodsDetailJsonVO::Wrapper executeQueryOne(const String& id);
	StringJsonVO::Wrapper executeAdd(const GoodsAddDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeModify(const GoodsDetailDTO::Wrapper& dto);
	ListJsonVO<String>::Wrapper executeRemove(const List<String>& ids);

};

#include OATPP_CODEGEN_END(ApiController)