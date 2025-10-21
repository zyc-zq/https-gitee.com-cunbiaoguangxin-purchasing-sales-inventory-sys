#pragma once
#ifndef _FUNDSDTO_H_
#define _FUNDSDTO_H_
#include"../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class AddAccountDTO : public oatpp::DTO
{
	DTO_INIT(AddAccountDTO, DTO);
	
	API_DTO_FIELD_DEFAULT(String, AccountName, ZH_WORDS_GETTER("fund.name"));
	API_DTO_FIELD_DEFAULT(String, AccountNum, ZH_WORDS_GETTER("fund.num"));
	API_DTO_FIELD_DEFAULT(String, AccountFrame, ZH_WORDS_GETTER("fund.frame"));
	API_DTO_FIELD_DEFAULT(String, AccountTime, ZH_WORDS_GETTER("fund.time"));
	API_DTO_FIELD_DEFAULT(Float64, AccountInitial, ZH_WORDS_GETTER("fund.initial"));
	API_DTO_FIELD_DEFAULT(Float64, AccountBalance, ZH_WORDS_GETTER("fund.balance"));
	API_DTO_FIELD_DEFAULT(String, AccountData, ZH_WORDS_GETTER("fund.data"));

};

class AccountDetailDTO :public AddAccountDTO
{
	DTO_INIT(AccountDetailDTO, AddAccountDTO);
	API_DTO_FIELD_DEFAULT(String, AccountID, ZH_WORDS_GETTER("fund.id"));
};




#include OATPP_CODEGEN_END(DTO)
#endif
