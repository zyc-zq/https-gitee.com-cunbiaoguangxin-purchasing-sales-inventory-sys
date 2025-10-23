#pragma once

#ifndef _SALESRECEIPTSTABLEQUERY_
#define _SALESRECEIPTSTABLEQUERY_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 销售收款表
 */
class SalesReceiptsTableQuery : public PageQuery
{
	DTO_INIT(SalesReceiptsTableQuery, PageQuery);
	// 客户、单据编号、单据开始日期、单据结束日期、核销状态、单据类型
	API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("sales_receipts_table.field.customer"));
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("sales_receipts_table.field.number"));
	API_DTO_FIELD_DEFAULT(String, startTime, ZH_WORDS_GETTER("sales_receipts_table.field.startTime"));
	API_DTO_FIELD_DEFAULT(String, endTime, ZH_WORDS_GETTER("sales_receipts_table.field.endTime"));
	API_DTO_FIELD_DEFAULT(Int32, nucleus, ZH_WORDS_GETTER("sales_receipts_table.field.nucleus"));
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("sales_receipts_table.field.type"));
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_SALESRECEIPTSTABLEQUERY_