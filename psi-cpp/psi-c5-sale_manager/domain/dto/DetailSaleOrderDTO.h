#pragma once

#ifndef _DETAILSALEORDER_DTO_
#define _DETAILSALEORDER_DTO_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)


/*
	销售订单详情列表数据传输模型
*/
class DetailSaleOrderListDTO : public oatpp::DTO
{
	DTO_INIT(DetailSaleOrderListDTO, DTO);

	API_DTO_FIELD_DEFAULT(String, id,		ZH_WORDS_GETTER("detailSaleOrder.field.id"));
	API_DTO_FIELD_DEFAULT(String, pid,		ZH_WORDS_GETTER("detailSaleOrder.field.pid"));
	API_DTO_FIELD_DEFAULT(String, goods,	ZH_WORDS_GETTER("detailSaleOrder.field.goods"));
	API_DTO_FIELD_DEFAULT(String, attr,		ZH_WORDS_GETTER("detailSaleOrder.field.attr"));
	API_DTO_FIELD_DEFAULT(String, unit,		ZH_WORDS_GETTER("detailSaleOrder.field.unit"));
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("detailSaleOrder.field.warehouse"));
	API_DTO_FIELD_DEFAULT(Int32, price,		ZH_WORDS_GETTER("detailSaleOrder.field.price"));
	API_DTO_FIELD_DEFAULT(Int32, nums,		ZH_WORDS_GETTER("detailSaleOrder.field.nums"));
	API_DTO_FIELD_DEFAULT(Int32, discount,	ZH_WORDS_GETTER("detailSaleOrder.field.discount"));
	API_DTO_FIELD_DEFAULT(Int32, dsc,		ZH_WORDS_GETTER("detailSaleOrder.field.dsc"));
	API_DTO_FIELD_DEFAULT(Int32, total,		ZH_WORDS_GETTER("detailSaleOrder.field.total"));
	API_DTO_FIELD_DEFAULT(Int32, tax,		ZH_WORDS_GETTER("detailSaleOrder.field.tax"));
	API_DTO_FIELD_DEFAULT(Int32, tat,		ZH_WORDS_GETTER("detailSaleOrder.field.tat"));
	API_DTO_FIELD_DEFAULT(Int32, tpt,		ZH_WORDS_GETTER("detailSaleOrder.field.tpt"));
	API_DTO_FIELD_DEFAULT(String, data,		ZH_WORDS_GETTER("detailSaleOrder.field.data"));
	API_DTO_FIELD_DEFAULT(Int32, handle,	ZH_WORDS_GETTER("detailSaleOrder.field.handle"));

};

class DetailSaleOrderListPageDTO : public PageDTO<DetailSaleOrderListDTO::Wrapper>
{
	DTO_INIT(DetailSaleOrderListPageDTO, PageDTO< DetailSaleOrderListDTO::Wrapper>)
};

class DetailSaleOrderAddDTO : public oatpp::DTO
{
	DTO_INIT(DetailSaleOrderAddDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("detailSaleOrder.field.id"),true);
	API_DTO_FIELD_DEFAULT(String, pid, ZH_WORDS_GETTER("detailSaleOrder.field.pid"), true);
	API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("detailSaleOrder.field.goods"), true);
	API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("detailSaleOrder.field.attr"));
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("detailSaleOrder.field.unit"));
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("detailSaleOrder.field.warehouse"), true);
	API_DTO_FIELD_DEFAULT(Int32, price, ZH_WORDS_GETTER("detailSaleOrder.field.price"));
	API_DTO_FIELD_DEFAULT(Int32, nums, ZH_WORDS_GETTER("detailSaleOrder.field.nums"));
	API_DTO_FIELD_DEFAULT(Int32, discount, ZH_WORDS_GETTER("detailSaleOrder.field.discount"));
	API_DTO_FIELD_DEFAULT(Int32, dsc, ZH_WORDS_GETTER("detailSaleOrder.field.dsc"));
	API_DTO_FIELD_DEFAULT(Int32, total, ZH_WORDS_GETTER("detailSaleOrder.field.total"));
	API_DTO_FIELD_DEFAULT(Int32, tax, ZH_WORDS_GETTER("detailSaleOrder.field.tax"));
	API_DTO_FIELD_DEFAULT(Int32, tat, ZH_WORDS_GETTER("detailSaleOrder.field.tat"));
	API_DTO_FIELD_DEFAULT(Int32, tpt, ZH_WORDS_GETTER("detailSaleOrder.field.tpt"));
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("detailSaleOrder.field.data"));
	API_DTO_FIELD_DEFAULT(Int32, handle, ZH_WORDS_GETTER("detailSaleOrder.field.handle"));

};

class DetailSaleOrderDeleteDTO : public oatpp::DTO
{
	DTO_INIT(DetailSaleOrderDeleteDTO, DTO);

	// 仿销售订单写法，不保证正确
	// 订单ID列表
	DTO_FIELD(List<String>, orderIds);
	DTO_FIELD_INFO(orderIds) {
		//	info->description = "要删除的订单ID列表";
		info->required = true;
	}
};

#include OATPP_CODEGEN_END(DTO)


#endif // !_DETAILSALEORDER_DTO_
