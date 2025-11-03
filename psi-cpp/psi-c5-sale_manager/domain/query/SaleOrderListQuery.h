#pragma once

#ifndef _SALEORDERLISTQUERY_H_
#define _SALEORDERLISTQUERY_H_

#include"../GlobalInclude.h"
#include"domain/query/PageQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class SaleOrderListQuery : public PageQuery{
	DTO_INIT(SaleOrderListQuery, PageQuery);
};

class SellGenerateQuery : PageQuery
{
	DTO_INIT(SellGenerateQuery, PageQuery);

	/*
		这个功能并不需要输入完整的销售订单，因为生成的也不是完整销售单
		输入的是销售订单详情表数据（在前端展示的数据）
	*/
	// PID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("SorInfo.field.id"));
	// 所属商品
	API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("SorInfo.field.goods"));
	// 单位
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("SorInfo.field.unit"));
	// 仓库
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("SorInfo.field.warehouse"));
	// 单价
	API_DTO_FIELD_DEFAULT(Float64, price, ZH_WORDS_GETTER("SorInfo.field.price"));
	// 数量
	API_DTO_FIELD_DEFAULT(Float64, nums, ZH_WORDS_GETTER("SorInfo.field.nums"));
	// 金额
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("SorInfo.field.total"));

};

#include OATPP_CODEGEN_END(DTO)

#endif