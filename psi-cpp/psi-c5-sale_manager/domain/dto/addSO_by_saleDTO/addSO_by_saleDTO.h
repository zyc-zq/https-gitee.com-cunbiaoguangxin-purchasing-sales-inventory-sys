#pragma once

#ifndef _ADDSOBYSALEDTO_H_
#define _ADDSOBYSALEDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
	通过现有销售订单生成采购订单的模型
*/
class addSO_by_saleDTO : public oatpp::DTO
{
	DTO_INIT(addSO_by_saleDTO, DTO);

	


};

#include OATPP_CODEGEN_END(DTO)

#endif // !_ADDPOBYSALEDTO_H_