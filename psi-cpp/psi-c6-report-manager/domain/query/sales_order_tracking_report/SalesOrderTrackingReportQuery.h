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
	//4出库状态（0:未出库|1:部分出库|2:已出库|3:关闭）
	DTO_FIELD(Int32, state);
	DTO_FIELD_INFO(state) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.state");
	}
	//5开始单据时间
	DTO_FIELD(String, order_start_time);
	DTO_FIELD_INFO(order_start_time) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.time");
	}
	//6结束单据时间
	DTO_FIELD(String, order_end_time);
	DTO_FIELD_INFO(order_end_time) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.time");
	}
	//7开始到货日期
	DTO_FIELD(String, arrival_start);
	DTO_FIELD_INFO(arrival_start) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival");
	}
	//8结束到货日期
	DTO_FIELD(String, arrival_end);
	DTO_FIELD_INFO(arrival_end) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival");
	}
	//9仓库信息 有所有仓库的名称供选择int改为string
	DTO_FIELD(String, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorinfo.warehouse");
	}
	//10排序方式默认是0单据排序,还有1商品排序
	DTO_FIELD(Int32, sort_type);
	DTO_FIELD_INFO(sort_type) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.sort_type");
	}
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_QUERY_