#pragma once
#ifndef _SELLCONTROLLER_H_
#define _SELLCONTROLLER_H_

#include "domain/vo/BaseJsonVO.h"
#include "domain/query/updateSimpleDetailQuery/SellQuery.h"
#include "domain/vo/SellVO.h"
#include "domain/dto/updateSimpleDetailSellDTO/SellDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("Cus.tag")

class SellController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SellController);
public://定义接口
	//修改销售单描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("Sell.modify.summary"), modifySell, StringJsonVO::Wrapper, API_TAG);
	//修改销售单端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/Sell", modifySell, BODY_DTO(SellUpdateDTO::Wrapper, dto), executeModify(dto));
	
	//导出简单报表描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Sell.query.simple"), exportsample, SellListQuery, Void, API_TAG);//2.要导出为excel 3.dto要根据原型图来.
	//导出简单报表端点
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/Sell/simple", exportsample, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, SellListQuery, queryParams); return executequerysimple(userQuery););
	
	//导出详细报表描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Sell.query.more"), querymore, SellListQuery, Void, API_TAG);
	//导出详细报表端点
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/Sell/Detial", querymore, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, SellListQuery, queryParams); return executequerymore(userQuery););

private://定义接口执行函数
	StringJsonVO::Wrapper executeModify(const SellUpdateDTO::Wrapper& dto);
	std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> executequerysimple(const SellListQuery::Wrapper& query);
	std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> executequerymore(const SellListQuery::Wrapper& query);
};

#undef API_TAG

#include OATPP_CODEGEN_END(ApiController)

#endif