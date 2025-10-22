#pragma once

//销售订单
#ifndef _SORCONTROLLER_H_
#define _SORCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/SorQuery.h"
#include "domain/vo/SorVO.h"
#include "domain/dto/UpdateAndExport/SorDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class SorController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SorController);
public://定义接口
	// 修改销售订单描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("update"),
		updateSor,
		StringJsonVO::Wrapper,
		API_TAG,
	);
	// 修改销售订单端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_PUT,
		"/sor/update",
		updateSor,
		BODY_DTO(SorUpdateDTO::Wrapper, dto),
		executeUpdateSor(dto)
	);
	// 导出简单报表描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("export.simple"),
		exportSimpleReport,
		StringJsonVO::Wrapper,
		API_TAG
	);
	// 导出简单报表端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_GET,
		"/sor/export/simple",
		exportSimpleReport,
		BODY_DTO(SorExportSimpleDTO::Wrapper, dto),
		executeExportSimple(dto)
	);
	// 导出详细报表描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("export.detail"),
		exportDetailReport,
		StringJsonVO::Wrapper,
		API_TAG
	);
	// 导出详细报表端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_GET,
		"/sor/export/detail",
		exportDetailReport,
		BODY_DTO(SorExportDetailDTO::Wrapper, dto),
		executeExportDetail(dto)
	);
private://定义接口执行函数
	StringJsonVO::Wrapper executeUpdateSor(const SorUpdateDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeExportSimple(const SorExportSimpleDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeExportDetail(const SorExportDetailDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController)

#endif