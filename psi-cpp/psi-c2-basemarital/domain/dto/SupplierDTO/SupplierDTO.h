#ifndef _SUPPLIERDTO_H_
#define _SUPPLIERDTO_H_
#include "../../../domain/GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)
class SupplierDTO : public oatpp::DTO
{
	DTO_INIT(SupplierDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("sup.field.id"));
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("sup.field.name"));
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("sup.field.category"));
	API_DTO_FIELD_DEFAULT(String, rate, ZH_WORDS_GETTER("sup.field.rate"));
	API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("sup.field.bank"));
	API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sup.field.account"));
	API_DTO_FIELD_DEFAULT(String, tax, ZH_WORDS_GETTER("sup.field.tax"));
	API_DTO_FIELD_DEFAULT(String, balance, ZH_WORDS_GETTER("sup.field.balance"));
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("sup.field.frame"));
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("sup.field.user"));
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sup.field.data"));
	API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("sup.field.contacts"));
};
#include OATPP_CODEGEN_END(DTO)

#endif // !1
