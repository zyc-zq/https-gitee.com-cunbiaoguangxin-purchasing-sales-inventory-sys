#pragma once
#ifndef _PRODUCTINVENTORYTRANSACTIONSREPORTVO_H
#define _PRODUCTINVENTORYTRANSACTIONSREPORTVO_H

#include "../../GlobalInclude.h"
#include "../../dto/product_inventory_transactions_report\ProductInventoryTransactionsReportDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
销售明细表jsonvo，用于响应给客户端的Json对象
*/
class ProductInventoryTransactionsReportVO : public JsonVO<ProductInventoryTransactionsReportDTO::Wrapper>
{
	DTO_INIT(ProductInventoryTransactionsReportVO, JsonVO<ProductInventoryTransactionsReportDTO::Wrapper>);
};

/*
销售明细表分页jsonvo，用于响应给客户端的Json对象
*/
class ProductInventoryTransactionsReportVO : public JsonVO<ProductInventoryTransactionsReportDTO::Wrapper>
{
	DTO_INIT(ProductInventoryTransactionsReportVO, JsonVO<ProductInventoryTransactionsReportDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_PRODUCTINVENTORYTRANSACTIONSREPORTVO_H