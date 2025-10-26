#pragma once

#ifndef _ADDPOBYSALEVO_H_
#define _ADDPOBYSALEVO_H_

#include "../../GlobalInclude.h"
#include "../../dto/addPO_by_saleDTO/addPO_by_saleDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
	将生成的销售单响应给客户端的JSON对象
*/
class PO_by_saleJsonVO : public JsonVO<addPO_by_saleDTO::Wrapper> {
	DTO_INIT(PO_by_saleJsonVO, JsonVO<addPO_by_saleDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)


#endif // !ADDSOBYSALEVO
