#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 0:27:04

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

	  https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#ifndef _SALESORDERTRACKINGREPORT_CONTROLLER_
#define _SALESORDERTRACKINGREPORT_CONTROLLER_

#include "ApiHelper.h"
#include "../../Macros.h"
#include "ServerInfo.h"

#include "domain/vo/BaseJsonVO.h"
#include "domain/query/sales_order_tracking_report/SalesOrderTrackingReportQuery.h"
#include "domain/dto/sales_order_tracking_report/SalesOrderTrackingReportDTO.h"
#include "domain/vo/sales_order_tracking_report/SalesOrderTrackingReportVO.h"

// 0 定义API控制器使用宏
#include OATPP_CODEGEN_BEGIN(ApiController) //<- Begin Codegen

#define API_TAG ZH_WORDS_GETTER("sales_order_tracking_report.tags.t1")// 从中文词典中获取信息定义接口标签1
#define API_TAG2 ZH_WORDS_GETTER("sales_order_tracking_report.tags.t2")// 定义接口标签2

/**
 * 销售订单跟踪表控制器，分页查询和导出接口的使用
 */
class SalesOrderTrackingReportController : public oatpp::web::server::api::ApiController // 1 继承控制器
{
	// 2 定义控制器访问入口
	API_ACCESS_DECLARE(SalesOrderTrackingReportController);
	// 3 定义接口
public:
	// 3.1 定义查询接口描述
	ENDPOINT_INFO(querySample) {
		// 定义接口标题
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sales_order_tracking_report.get.summary"));
		// 定义默认授权参数（可选定义，如果定义了，下面ENDPOINT里面需要加入API_HANDLER_AUTH_PARAME）
		//API_DEF_ADD_AUTH();  暂时不定义方便运行调试
		// 定义响应参数格式
		API_DEF_ADD_RSP_JSON_WRAPPER(SalesOrderTrackingReportPageJsonVO);
		// 定义标签
		API_DEF_ADD_TAG(API_TAG);
		// 定义分页查询参数描述
		API_DEF_ADD_PAGE_PARAMS();
		
		// 定义其他查询参数描述      暂时放着需要补充完整，已补充
		API_DEF_ADD_QUERY_PARAMS(String, "customer", ZH_WORDS_GETTER("sales_order_tracking_report.sor.customer"), "", false);//客户
		API_DEF_ADD_QUERY_PARAMS(String, "product_name", ZH_WORDS_GETTER("sales_order_tracking_report.sor_info.goods"), "", false);//商品名称
		API_DEF_ADD_QUERY_PARAMS(String, "order_no", ZH_WORDS_GETTER("sales_order_tracking_report.sor.number"), "", false);//订单编号
		API_DEF_ADD_QUERY_PARAMS(Int32, "warehouse_status", ZH_WORDS_GETTER("sales_order_tracking_report.sor.state"), , false);//入库状态 0未入库1部分入库2已入库
		API_DEF_ADD_QUERY_PARAMS(String, "arrival_start_date", ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival_start"), "", false);//到货开始日期
		API_DEF_ADD_QUERY_PARAMS(String, "arrival_end_date", ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival_end"), "", false);//到货结束日期
		API_DEF_ADD_QUERY_PARAMS(Int32, "warehouse_info", ZH_WORDS_GETTER("sales_order_tracking_report.sor_info.warehouse"), , false);//仓库信息 有所有仓库的名称供选择
		API_DEF_ADD_QUERY_PARAMS(Int32, "sort_type", ZH_WORDS_GETTER("sales_order_tracking_report.sor.sort_type"), 0, false);//排序方式默认是0单据排序,还有1商品排序
	}
	// 3.2 定义查询接口处理
	ENDPOINT(API_M_GET, "/sales_order_tracking_report", querySample, QUERIES(QueryParams, queryParams)/*, API_HANDLER_AUTH_PARAME*/) {
		// 解析查询参数为Query领域模型
		API_HANDLER_QUERY_PARAM(userQuery, SalesOrderTrackingReportQuery, queryParams);
		// 呼叫执行函数响应结果
		API_HANDLER_RESP_VO(execQuerySample(userQuery));
	}

	// 3.1 定义导出接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("sales_order_tracking_report.export.summary"), exportSample, SalesOrderTrackingReportQuery, Void, API_TAG);
	// 3.2 定义导出接口处理
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/sales_order_tracking_report/export", exportSample, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, SalesOrderTrackingReportQuery, queryParams); return execExportSample(userQuery););

	
private:
	// 3.3 分页查询数据
	SalesOrderTrackingReportPageJsonVO::Wrapper execQuerySample(const SalesOrderTrackingReportQuery::Wrapper& query);

	// 3.3 导出数据
	std::shared_ptr<OutgoingResponse> execExportSample(const SalesOrderTrackingReportQuery::Wrapper& query);
};

#undef API_TAG
#undef API_TAG2

// 0 取消API控制器使用宏
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif // _SALESORDERTRACKINGREPORT_CONTROLLER_