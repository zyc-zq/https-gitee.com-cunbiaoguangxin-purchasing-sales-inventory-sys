#pragma once

#ifndef _EXPORTSIMPLEREPORT_CONTROLLER__H_
#define _EXPORTSIMPLEREPORT_CONTROLLER__H_

#include "domain/vo/BaseJsonVO.h"
#include "ApiHelper.h"
#include "ServerInfo.h"
#include "domain/vo/SimpleReportVO.h"
#include "domain/DTO/SimpleReportDTO.h"
#include "domain/query/SimpleReportQuery.h"

#include OATPP_CODEGEN_BEGIN(ApiController)
#define API_TAG ZH_WORDS_GETTER("file.SimEx")

/**
 * 采购退货单简单报表明细接口控制器
 */
class ExportSimpleReportController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(ExportSimpleReportController);
public:

	// 3.1 定义导出接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("file.SimEx"), exportSample, ExReportSimQuery, Void, API_TAG);
	// 3.2 定义导出接口处理x	
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/reportSim/export", exportSample, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, ExReportSimQuery, queryParams); return execExportSim(userQuery););
private:
	// 3.3 演示导出数据
	std::shared_ptr<OutgoingResponse> execExportSim(const ExReportSimQuery::Wrapper& query);



};
#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif