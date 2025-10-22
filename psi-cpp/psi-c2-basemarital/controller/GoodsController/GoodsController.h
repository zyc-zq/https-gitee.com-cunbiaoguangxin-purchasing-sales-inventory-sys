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
	// 添加商品接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.add.summary"), addCus, StringJsonVO::Wrapper, API_TAG);
	// 添加商品接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/goods", addCus, BODY_DTO(GoodsAddDTO::Wrapper, dto), executeAdd(dto));

	// 修改商品接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.modify.summary"), modifyCus, StringJsonVO::Wrapper, API_TAG)
	// 修改商品接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/goods", modifyCus, BODY_DTO(GoodsDetailDTO::Wrapper, dto), executeModify(dto))

private:
	StringJsonVO::Wrapper executeAdd(const GoodsAddDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeModify(const GoodsDetailDTO::Wrapper& dto);

};

#include OATPP_CODEGEN_END(ApiController)