#pragma once

#ifndef _ADDPOBYSALEDTO_H_
#define _ADDPOBYSALEDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
	通过现有销售订单生成采购订单的模型
*/
class addPO_by_saleDTO : public oatpp::DTO
{
	DTO_INIT(addPO_by_saleDTO, DTO);

	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("PO.field.name"));
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_ADDPOBYSALEDTO_H_
