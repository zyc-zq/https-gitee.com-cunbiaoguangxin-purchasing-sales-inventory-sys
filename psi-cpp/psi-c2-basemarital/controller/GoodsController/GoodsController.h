#pragma once 

#ifndef _GOODS_CONTROLLER_H_
#define _GOODS_CONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/GoodsVO/GoodsVO.h"
#include "domain/dto/GoodsDTO/GoodsDTO.h"

//开始标志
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
	//删除商品（支持批量）
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("good.delete.summary"), removeGood, ListJsonVO<String>::Wrapper, API_TAG);
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/good", removeGood, BODY_DTO(List<String>, ids), execRemoveGood(ids));
	// 3.1 定义导出接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("goods.export.summary"), exportGoods, GoodsQuery, Void, API_TAG);
	// 3.2 定义导出接口处理
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/goods/export", exportGoods, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, GoodsQuery, queryParams); return execExportGoods(userQuery););

	// 修改商品接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("goods.modify.summary"), modifyCus, StringJsonVO::Wrapper, API_TAG)
	// 修改商品接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/goods", modifyCus, BODY_DTO(GoodsDetailDTO::Wrapper, dto), executeModify(dto))
	//excel报表导入商品
	// 定义一个单文件上传接口
	// 定义描述
	API_DEF_ENDPOINT_INFO_FILE_AUTH(ZH_WORDS_GETTER("goodsfile.upload.summary"), uploadFile, FileAddDTO::Wrapper, StringJsonVO::Wrapper, API_TAG);
	// 定义端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/goodsfile/upload", uploadFile, REQUEST(std::shared_ptr<IncomingRequest>, request), execUploadOne(request));

private:
	StringJsonVO::Wrapper executeAdd(const GoodsAddDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeModify(const GoodsDetailDTO::Wrapper& dto);
	//执行删除商品操作，传入的参数为商品id列表
	ListJsonVO<String>::Wrapper execRemoveGood(const List<String>& ids);
	std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> execExportGoods(const GoodsQuery::Wrapper& query);

	StringJsonVO::Wrapper execUploadOne(const std::shared_ptr<IncomingRequest>& request);
};


#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // _GOODS_CONTROLLER_H_
