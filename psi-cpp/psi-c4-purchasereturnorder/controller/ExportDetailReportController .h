#pragma once
#pragma once

#ifndef _EXPORTDETAILREPORT_CONTROLLER__H_
#define _EXPORTDETAILREPORT_CONTROLLER__H_

#include "domain/vo/BaseJsonVO.h"
#include "ApiHelper.h"
#include "ServerInfo.h"
#include "domain/vo/DetailReportVO.h"
#include "domain/DTO/DetailReportDTO.h"
#include "domain/query/DetailReportQuery.h"

#include OATPP_CODEGEN_BEGIN(ApiController)
#define API_TAG ZH_WORDS_GETTER("file.DeEx")

/**
 * 采购退货单导出报表明细接口控制器
 */
class ExportDetailReportController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(ExportDetailReportController);
public:

	// 3.1 定义导出接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("file.DeEx"), exportSample, DetailReportQuery, Void, API_TAG);
	// 3.2 定义导出接口处理
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/reportDe/export", exportSample, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, DetailReportQuery, queryParams); return execExportDe(userQuery););
private:
	// 3.3 演示导出数据
	std::shared_ptr<OutgoingResponse> execExportDe(const DetailReportQuery::Wrapper& query);



};
#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif