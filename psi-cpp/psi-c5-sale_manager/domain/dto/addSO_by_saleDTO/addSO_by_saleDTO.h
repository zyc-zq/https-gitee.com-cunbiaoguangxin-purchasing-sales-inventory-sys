#pragma once

#ifndef _ADDSOBYSALEDTO_H_
#define _ADDSOBYSALEDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
	通过现有销售订单生成销售订单的模型
*/
class addSO_by_saleDTO : public oatpp::DTO
{
	DTO_INIT(addSO_by_saleDTO, DTO);

	API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("SO.field.goods"));

	API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("SO.field.attr"));

	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("SO.field.unit"));

	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("SO.field.warehouse"));

	API_DTO_FIELD_DEFAULT(Int64, price, ZH_WORDS_GETTER("SO.field.goods"));

	API_DTO_FIELD_DEFAULT(Int64, nums, ZH_WORDS_GETTER("SO.field.nums"));

	API_DTO_FIELD_DEFAULT(Int64, discount, ZH_WORDS_GETTER("SO.field.discount"));

	API_DTO_FIELD_DEFAULT(Int64, dsc, ZH_WORDS_GETTER("SO.field.dsc"));

	API_DTO_FIELD_DEFAULT(Int64, total, ZH_WORDS_GETTER("SO.field.total"));

	API_DTO_FIELD_DEFAULT(Int64, tax, ZH_WORDS_GETTER("SO.field.tax"));

	API_DTO_FIELD_DEFAULT(Int64, tat, ZH_WORDS_GETTER("SO.field.tat"));

	API_DTO_FIELD_DEFAULT(Int64, tpt, ZH_WORDS_GETTER("SO.field.tpt"));

	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("SO.field.data"));

	API_DTO_FIELD_DEFAULT(Int64, handle, ZH_WORDS_GETTER("SO.field.handle"));

};

#include OATPP_CODEGEN_END(DTO)

#endif // !_ADDPOBYSALEDTO_H_