#pragma once

#ifndef _SALEORDERCONTROLLER_H_
#define _SALEORDERCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/PageQuery.h"
#include "../../Macros.h"
#include "ServerInfo.h"
#include "domain/dto/SaleOrderListDTO.h"
#include "domain/query/SaleOrderListQuery.h"
#include "domain/vo/SaleOrderListVO.h"
#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("saleOrder.tag")

class SaleOrderController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SaleOrderController);
public:
	//
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(
		ZH_WORDS_GETTER("saleOrder.queryall.summary"),
		queryAllSaleOrderList,
		SaleOrderListQuery,
		SaleOrderListPageJsonVO::Wrapper,
		API_TAG
	);

	//
	API_HANDLER_ENDPOINT_QUERY_AUTH(
		API_M_GET,
		"/sor",
		queryAllSaleOrderList,
		SaleOrderListQuery,
		executeQueryAllSaleOrder(query)
	);

	//
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("saleOrder.querydetail.summary"),
		queryOneSaleOrder,
		SaleOrderDetailJsonVO::Wrapper,
		API_TAG
	);

	//
	API_HANDLER_ENDPOINT_AUTH(
		API_M_GET,
		"/sor/detail",
		queryOneSaleOrder,
		QUERY(String, id),
		executeQuerySaleOrderDetail(id)
	);

	//
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("saleOrder.addsaleorder.summary"),
		addSaleOrder,
		StringJsonVO::Wrapper,
		API_TAG,
		API_DEF_ADD_QUERY_PARAMS(
			String,
			"id",
			ZH_WORDS_GETTER("saleOrder.field.id"),
			"ae65c714d48d4f34b52479f5482c0edd",
			true
		);
	);

	//
	API_HANDLER_ENDPOINT_AUTH(
		API_M_POST,
		"/sor",
		addSaleOrder,
		BODY_DTO(SaleOrderAddDTO::Wrapper, dto),
		executeAddSaleOrder(dto)
	);
private:
	SaleOrderListPageJsonVO::Wrapper executeQueryAllSaleOrder(const SaleOrderListQuery::Wrapper& query);
	SaleOrderDetailJsonVO::Wrapper executeQuerySaleOrderDetail(const String& id);
	StringJsonVO::Wrapper executeAddSaleOrder(const SaleOrderAddDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController)

#endif