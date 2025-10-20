#pragma once
#ifndef _SAMPLE_QUERY1_
#define _SAMPLE_QUERY1_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
分页查询销售明细表
*/
class ProcurementDetailReportQuery : public PageQuery
{
	DTO_INIT(ProcurementDetailReportQuery, PageQuery);

	//客户 customer
	DTO_FIELD(String, customer);
	DTO_FIELD_INFO(customer) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.customer");
	}
	//商品名称 goods
	DTO_FIELD(String, goods);
	DTO_FIELD_INFO(goods) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.goods");
	}
	//单据编号 number
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.number");
	}
	//仓库 warehouse
	DTO_FIELD(String, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.warehouse");
	}
	//起始日期 start_date
	DTO_FIELD(String, start_date);
	DTO_FIELD_INFO(start_date) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.start_date");
	}
	//结束日期 end_date
	DTO_FIELD(String, end_date);
	DTO_FIELD_INFO(end_date) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.end_date");
	}
	//单据类型 bill_type
	DTO_FIELD(String, bill_type);
	DTO_FIELD_INFO(bill_type) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.bill_type");
	}
	//备注信息 data
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("sales_detail_repory.field.data");
	}
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_QUERY_