#pragma once
#ifndef _FUNDSVO_H_
#define _FUNDSVO_H_
#include"../../GlobalInclude.h"
#include"../../dto/FundsDTO/FundsDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class AccountDetailJsonVO :public JsonVO<AccountDetailDTO::Wrapper>
{
	DTO_INIT(AccountDetailJsonVO, JsonVO<AccountDetailDTO::Wrapper>);
};


#include OATPP_CODEGEN_END(DTO)
#endif
