#pragma once

#ifndef _SUPPLIERSTATEMENTQUERY_
#define _SUPPLIERSTATEMENTQUERY_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 
 */
class SupplierStatementQuery : public PageQuery
{
	DTO_INIT(SupplierStatementQuery, PageQuery);
	// 供应商、明细状态、单据开始日期、单据结束日期
	API_DTO_FIELD_DEFAULT(String, supplier, ZH_WORDS_GETTER("supplier_statement.request.supplier"));
	API_DTO_FIELD_DEFAULT(Boolean, type, ZH_WORDS_GETTER("supplier_statement.request.type"));
	API_DTO_FIELD_DEFAULT(String, startTime, ZH_WORDS_GETTER("supplier_statement.request.startTime"));
	API_DTO_FIELD_DEFAULT(String, endTime, ZH_WORDS_GETTER("supplier_statement.request.endTime"));
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_SUPPLIERSTATEMENTQUERY_