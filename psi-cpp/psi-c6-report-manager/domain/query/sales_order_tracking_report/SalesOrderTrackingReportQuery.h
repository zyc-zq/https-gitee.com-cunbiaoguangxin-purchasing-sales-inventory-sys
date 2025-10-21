#pragma once
#ifndef _SAMPLE_QUERY3_
#define _SAMPLE_QUERY3_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
销售订单跟踪表导出对象（导出所需的字段暂时定为查询所需字段）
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
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorinfo.goods");
	}
	//3单据编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.number");
	}
	//4入库状态 0未入库 1部分入库 2已入库
	DTO_FIELD(Int32, state);
	DTO_FIELD_INFO(state) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.state");
	}
	//5单据时间(自定义document_time)(sor字段time)
	DTO_FIELD(String, time);
	DTO_FIELD_INFO(time) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.time");
	}
	//6到货日期
	DTO_FIELD(String, arrival_start);
	DTO_FIELD_INFO(arrival_start) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival");
	}
	//7仓库信息 有所有仓库的名称供选择
	DTO_FIELD(Int32, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorinfo.warehouse");
	}
	//8排序方式默认是0单据排序,还有1商品排序
	DTO_FIELD(Int32, sort_type);
	DTO_FIELD_INFO(sort_type) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.sort_type");
	}
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_QUERY_