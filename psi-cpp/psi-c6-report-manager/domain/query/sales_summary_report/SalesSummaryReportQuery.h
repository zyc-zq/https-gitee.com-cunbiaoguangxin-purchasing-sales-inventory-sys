#pragma once
#ifndef _SAMPLE_QUERY_
#define _SAMPLE_QUERY_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
分页查询销售汇总表
*/
class SalesSummaryReportQuery : public PageQuery
{
	DTO_INIT(SalesSummaryReportQuery, PageQuery);

	//商品名称
	DTO_FIELD(String, goods);
	DTO_FIELD_INFO(goods) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.goods");
	}
	//仓库
	DTO_FIELD(String, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.warehouse");
	}
	//客户 
	DTO_FIELD(String, customer);
	DTO_FIELD_INFO(customer) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.customer");
	}
	//用户 
	DTO_FIELD(String, user);
	DTO_FIELD_INFO(user) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.user");
	}
	//起始日期 
	DTO_FIELD(String, start_date);
	DTO_FIELD_INFO(start_date) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.start_date");
	}
	//结束日期 
	DTO_FIELD(String, end_date);
	DTO_FIELD_INFO(end_date) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.end_date");
	}
	//关联人员
	DTO_FIELD(String, related);
	DTO_FIELD_INFO(related) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.related");
	}
	//按商品
	DTO_FIELD(String, acd_goods);
	DTO_FIELD_INFO(acd_goods) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.acd.acd_goods");
	}
	//按客户
	DTO_FIELD(String, acd_customer);
	DTO_FIELD_INFO(acd_customer) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.acd.acd_customer");
	}
	//按用户
	DTO_FIELD(String, acd_user);
	DTO_FIELD_INFO(acd_user) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.acd.acd_user");
	}
	//按人员
	DTO_FIELD(String, acd_related);
	DTO_FIELD_INFO(acd_related) {
		info->description = ZH_WORDS_GETTER("sales_summary_report.field.acd.acd_related");
	}
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_QUERY_