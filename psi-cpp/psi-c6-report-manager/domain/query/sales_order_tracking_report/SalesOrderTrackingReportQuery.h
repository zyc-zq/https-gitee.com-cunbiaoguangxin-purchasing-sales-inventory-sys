#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 11:36:29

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
#ifndef _SALESORDERTRACKINGREPORT_QUERY_
#define _SALESORDERTRACKINGREPORT_QUERY_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 销售订单跟踪表分页查询请求对象（查询所需的字段）
 */
class SalesOrderTrackingReportQuery : public PageQuery
{
	DTO_INIT(SalesOrderTrackingReportQuery, PageQuery);
	
	//1客户
	DTO_FIELD(String, customer);
	DTO_FIELD_INFO(customer) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.customer");
	}
	//2商品名称
	DTO_FIELD(String, goods);
	DTO_FIELD_INFO(goods) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor_info.goods");
	}
	//3单据编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.number");
	}
	//4入库状态
	DTO_FIELD(Int32, state);
	DTO_FIELD_INFO(state) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.state");
	}
	//5到货开始日期
	DTO_FIELD(String, arrival_start);
	DTO_FIELD_INFO(arrival_start) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival_start");
	}
	//6到货结束日期
	DTO_FIELD(String, arrival_end);
	DTO_FIELD_INFO(arrival_end) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival_end");
	}
	//7仓库
	DTO_FIELD(Int32, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor_info.warehouse");
	}
	//8排序方式
	DTO_FIELD(Int32, sort_type);
	DTO_FIELD_INFO(sort_type) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.sort_type");
	}
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_SALESORDERTRACKINGREPORT_QUERY_