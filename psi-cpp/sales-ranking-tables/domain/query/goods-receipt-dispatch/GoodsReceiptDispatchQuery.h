#pragma once
#ifndef _GOODS_RECEIPT_DISPATCH_QUERY_
#define _GOODS_RECEIPT_DISPATCH_QUERY_

#include "domain/query/PageQuery.h"
#include "oatpp/core/Types.hpp"
#include "oatpp/core/macro/codegen.hpp"
#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * F?袵;h邂聀DTO
 */
class GoodsReceiptDispatchQuery : public PageQuery
{

	DTO_INIT(GoodsReceiptDispatchQuery, PageQuery);

	DTO_FIELD(String, goods);
	DTO_FIELD_INFO(goods) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods");
	}


	DTO_FIELD(String, startTime);
	DTO_FIELD_INFO(startTime) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.startTime");
	}

	
	DTO_FIELD(String, endTime);
	DTO_FIELD_INFO(endTime) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.endTime");
	}

	
	DTO_FIELD(Vector<String>, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse");
	}

};

#include OATPP_CODEGEN_END(DTO)

#endif // _GOODS_RECEIPT_DISPATCH_QUERY_