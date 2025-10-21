#pragma once
#ifndef _SAMPLE_CONTROLLER3_
#define _SAMPLE_CONTROLLER3_

/*
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/sample/SampleQuery.h"
#include "domain/dto/sample/SampleDTO.h"
#include "domain/vo/sample/SampleVO.h"
*/

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/sales_order_tracking_report/SalesOrderTrackingReportQuery.h"
#include "domain/dto/sales_order_tracking_report/SalesOrderTrackingReportDTO.h"
#include "domain/vo/sales_order_tracking_report/SalesOrderTrackingReportVO.h"

// 0 定义API控制器使用宏
#include OATPP_CODEGEN_BEGIN(ApiController) //<- Begin Codegen

#define API_TAG ZH_WORDS_GETTER("sales_order_tracking_report.tags.t1")
#define API_TAG2 ZH_WORDS_GETTER("sales_order_tracking_report.tags.t2")

/*
销售订单跟踪表控制器
*/
class SalesOrderTrackingReportController : public oatpp::web::server::api::ApiController
{
	// 2 定义控制器访问入口
	API_ACCESS_DECLARE(SalesOrderTrackingReportController);
	// 3 定义接口
public:
	// 3.1 获取报表接口描述
	ENDPOINT_INFO(querySalesOrderTrackingReport) {
		//定义接口标题
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sales_order_tracking_report.get.summary"));
		//定义默认授权参数
		API_DEF_ADD_AUTH();
		//定义响应参数格式
		API_DEF_ADD_RSP_JSON_WRAPPER(SalesOrderTrackingReportPageVO);
		//定义标签
		API_DEF_ADD_TAG(API_TAG);
		//定义分页查询参数描述
		API_DEF_ADD_PAGE_PARAMS();

		// 定义其他查询参数描述      暂时放着需要补充完整，已补充
		API_DEF_ADD_QUERY_PARAMS(String, "customer", ZH_WORDS_GETTER("sales_order_tracking_report.sor.customer"), "", false);//客户
		API_DEF_ADD_QUERY_PARAMS(String, "product_name", ZH_WORDS_GETTER("sales_order_tracking_report.sorinfo.goods"), "", false);//商品名称
		API_DEF_ADD_QUERY_PARAMS(String, "order_no", ZH_WORDS_GETTER("sales_order_tracking_report.sor.number"), "", false);//订单编号
		API_DEF_ADD_QUERY_PARAMS(Int32, "warehouse_status", ZH_WORDS_GETTER("sales_order_tracking_report.sor.state"), , false);//入库状态 0未入库 1部分入库 2已入库
		API_DEF_ADD_QUERY_PARAMS(String, "order_start_date", ZH_WORDS_GETTER("sales_order_tracking_report.sor.time"), "", false);//订单开始日期 点击展开日历
		API_DEF_ADD_QUERY_PARAMS(String, "order_end_date", ZH_WORDS_GETTER("sales_order_tracking_report.sor.time"), "", false);//订单结束日期 点击展开日历
		API_DEF_ADD_QUERY_PARAMS(String, "arrival_start_date", ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival_start"), "", false);//到货开始日期 点击展开日历
		API_DEF_ADD_QUERY_PARAMS(String, "arrival_end_date", ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival_end"), "", false);//到货结束日期 点击展开日历
		API_DEF_ADD_QUERY_PARAMS(Int32, "warehouse_info", ZH_WORDS_GETTER("sales_order_tracking_report.sorinfo.warehouse"), , false);//仓库信息 有所有仓库的名称供选择
		API_DEF_ADD_QUERY_PARAMS(Int32, "sort_type", ZH_WORDS_GETTER("sales_order_tracking_report.sor.sort_type"), 0, false);//排序方式默认是0单据排序,还有1商品排序
	}
	// 3.2 获取查询接口处理
	ENDPOINT(API_M_GET, "/sales_order_tracking_report", querySalesOrderTrackingReport, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		// 解析查询参数为Query领域模型
		API_HANDLER_QUERY_PARAM(sotrQuery, SalesOrderTrackingReportQuery, queryParams);
		// 呼叫执行函数响应结果
		API_HANDLER_RESP_VO(execQuerySOTR(sotrQuery));
	}
	// 3.1 导出接口描述 导出全部
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(
		ZH_WORDS_GETTER("sales_order_tracking_report.export.summary"),
		exportSalesOrderTrackingReportXlsx,SalesOrderTrackingReportQuery,Void,API_TAG2
	);

	// 3.2 导出接口处理
	API_HANDLER_ENDPOINT_OPTION_AUTH(
		API_M_GET,
		"/sales_order_tracking_report/export.xlsx",
		exportSalesOrderTrackingReportXlsx,QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(sotrQuery, SalesOrderTrackingReportQuery, queryParams);
		return execQuerySOTRX(sotrQuery);
		)

private:
	SalesOrderTrackingReportPageVO::Wrapper execQuerySOTR(const SalesOrderTrackingReportQuery::Wrapper& query);
	std::shared_ptr<OutgoingResponse> execQuerySOTRX(const SalesOrderTrackingReportQuery::Wrapper& query);
};

#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif //_SAMPLE_CONTROLLER_