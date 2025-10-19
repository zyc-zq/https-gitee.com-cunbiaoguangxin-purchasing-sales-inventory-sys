#pragma once
#ifndef _GOODS_RECEIPT_DISPATCH_CONTROLLER_H_
#define _GOODS_RECEIPT_DISPATCH_CONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/goods-receipt-dispatch/GoodsReceiptDispatchQuery.h"
#include "domain/dto/goods_receipt_dispatch/GoodsReceiptDispatchDTO.h"
#include "domain/vo/goods_receipt_dispatch/GoodsReceiptDispatchJsonVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG_GOODS_RECEIPT_DISPATCH ZH_WORDS_GETTER("goods_receipt_dispatch.tag.t1")

class GoodsReceiptDispatchController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(GoodsReceiptDispatchController);

public:
	// 查询商品收发汇总表接口
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("goods_receipt_dispatch.summary"), getGoodsReceiptDispatch, GoodsReceiptDispatchQuery, GoodsReceiptDispatchJsonVO::Wrapper, API_TAG_GOODS_RECEIPT_DISPATCH);
	ENDPOINT(API_M_GET, "sheet/goods-receipt-dispatch", getGoodsReceiptDispatch, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, GoodsReceiptDispatchQuery, queryParams);
		API_HANDLER_RESP_VO(execGoodsReceiptDispatchQuery(query));
	};

	// 导出商品收发汇总表接口
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("goods_receipt_dispatch.export.summary"), exportGoodsReceiptDispatch, GoodsReceiptDispatchQuery, Void, API_TAG_GOODS_RECEIPT_DISPATCH);
	ENDPOINT(API_M_GET, "sheet/goods-receipt-dispatch/export", exportGoodsReceiptDispatch, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, GoodsReceiptDispatchQuery, queryParams);
		execExportGoodsReceiptDispatchQuery(query);
		return nullptr;
	};

private:
	// 执行商品收发汇总表查询
	GoodsReceiptDispatchJsonVO::Wrapper execGoodsReceiptDispatchQuery(const GoodsReceiptDispatchQuery::Wrapper& query);
	std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> execExportGoodsReceiptDispatchQuery(const GoodsReceiptDispatchQuery::Wrapper& query);
};

#include OATPP_CODEGEN_END(ApiController)

#endif // !_GOODS_RECEIPT_DISPATCH_CONTROLLER_H_