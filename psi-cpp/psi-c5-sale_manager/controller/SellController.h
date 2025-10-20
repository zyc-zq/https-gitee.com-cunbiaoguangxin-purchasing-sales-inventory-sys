#pragma once

//销售单
#ifndef _SELLCONTROLLER_H_
#define _SELLCONTROLLER_H_

#include "domain/vo/BaseJsonVO.h"
#include "domain/query/SellQuery.h"
#include "domain/vo/SellVO.h"
#include "domain/dto/SellDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("Sell.tag")

class SellController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SellController);
public://定义接口
	//修改销售单描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("Sell.modify.summary"),modifySell,StringJsonVO::Wrapper, API_TAG);
	//修改销售单端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/Sell", modifySell, BODY_DTO(SellUpdateDTO::Wrapper,dto), executeModify(dto));
	//导出简单报表描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Sell.query.simple"), querysimple, StringJsonVO::Wrapper, API_TAG);
	//导出简单报表端点
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/Sell/simple", querysimple, BODY_DTO(SellExportSimpleDTO::Wrapper, dto), executequerysimple(dto));
	//导出详细报表描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Sell.query.more"), querymore, StringJsonVO::Wrapper, API_TAG);
	//导出详细报表端点
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/Sell/Detial", querymore, BODY_DTO(SellExportDetailDTO::Wrapper, dto), executequerymore(dto));
private://定义接口执行函数
	StringJsonVO::Wrapper  executeModify(const SellUpdateDTO::Wrapper& dto);
	StringJsonVO::Wrapper  executequerysimple(const SellExportSimpleDTO::Wrapper&dto);
	StringJsonVO::Wrapper  executequerymore(const SellExportDetailDTO::Wrapper&dto);
};

#include OATPP_CODEGEN_END(ApiController)

#endif