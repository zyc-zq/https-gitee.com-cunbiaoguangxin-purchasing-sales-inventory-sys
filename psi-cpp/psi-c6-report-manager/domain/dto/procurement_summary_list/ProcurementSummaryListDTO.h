#pragma once

#ifndef _PROCUREMENT_SUMMARY_LIST_DTO_
#define _PROCUREMENT_SUMMARY_LIST_DTO_
#include "../../GlobalInclude.h"
#include "../../../lib-oatpp/include/ApiHelper.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class ProcurementSummaryListDTO : public oatpp::DTO {
	DTO_INIT(ProcurementSummaryListDTO, DTO);
	// 动态字段（根据分组方式显示：供应商/用户/人员等）
	API_DTO_FIELD_DEFAULT(String, dynamicField, ZH_WORDS_GETTER("purchase.field.dynamicField"));
	// 商品名称
	API_DTO_FIELD_DEFAULT (String, commodityName, ZH_WORDS_GETTER ("purchase.field.commodityName"));
	// 辅助属性
	API_DTO_FIELD_DEFAULT (String, auxiliaryAttribute, ZH_WORDS_GETTER ("purchase.field.auxiliaryAttribute"));
	// 仓库
	API_DTO_FIELD_DEFAULT (String, warehouse, ZH_WORDS_GETTER ("purchase.field.warehouse"));
	// 单位
	API_DTO_FIELD_DEFAULT (String, unit, ZH_WORDS_GETTER ("purchase.field.unit"));
	// 采购单 - 单价
	API_DTO_FIELD_DEFAULT (String, purchaseOrderUnitPrice, ZH_WORDS_GETTER ("purchase.field.purchaseOrderUnitPrice"));
	// 采购单 - 数量
	API_DTO_FIELD_DEFAULT (String, purchaseOrderQuantity, ZH_WORDS_GETTER ("purchase.field.purchaseOrderQuantity"));
	// 采购单 - 金额
	API_DTO_FIELD_DEFAULT (String, purchaseOrderAmount, ZH_WORDS_GETTER ("purchase.field.purchaseOrderAmount"));
	// 采购退货单 - 单价
	API_DTO_FIELD_DEFAULT (String, purchaseReturnOrderUnitPrice, ZH_WORDS_GETTER ("purchase.field.purchaseReturnOrderUnitPrice"));
	// 采购退货单 - 数量
	API_DTO_FIELD_DEFAULT (String, purchaseReturnOrderQuantity, ZH_WORDS_GETTER ("purchase.field.purchaseReturnOrderQuantity"));
	// 采购退货单 - 金额
	API_DTO_FIELD_DEFAULT (String, purchaseReturnOrderAmount, ZH_WORDS_GETTER ("purchase.field.purchaseReturnOrderAmount"));
	// 汇总 - 数量
	API_DTO_FIELD_DEFAULT (String, summaryQuantity, ZH_WORDS_GETTER ("purchase.field.summaryQuantity"));
	// 汇总 - 金额
	API_DTO_FIELD_DEFAULT (String, summaryAmount, ZH_WORDS_GETTER ("purchase.field.summaryAmount"));
};

// 现金银行报表分页数据传输模型
class ProcurementSummaryListPageDTO : public PageDTO<ProcurementSummaryListDTO::Wrapper>
{
	DTO_INIT(ProcurementSummaryListPageDTO, PageDTO<ProcurementSummaryListDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_PROCUREMENT_SUMMARY_LIST_DTO_