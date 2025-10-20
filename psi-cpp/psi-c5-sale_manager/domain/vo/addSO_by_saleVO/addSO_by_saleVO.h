#pragma once

#ifndef _ADDSOBYSALEVO_H_
#define _ADDSOBYSALEVO_H_

#include "../../GlobalInclude.h"
#include "../../dto/addSO_by_saleDTO/addSO_by_saleDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
	将生成的销售单响应给客户端的JSON对象
*/
class SO_by_saleJsonVO : public JsonVO<addSO_by_saleDTO::Wrapper> {
	DTO_INIT(SO_by_saleJsonVO, JsonVO<addSO_by_saleDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)


#endif // !ADDSOBYSALEVO
