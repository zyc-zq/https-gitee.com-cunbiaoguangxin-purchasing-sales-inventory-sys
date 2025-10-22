#ifndef _ADDDELETEORDERDTO_H_
#define _ADDDELETEORDERDTO_H_

#include "../GlobalInclude.h"
#include "oatpp/core/macro/codegen.hpp"

/* Begin DTO code-generation */
#include OATPP_CODEGEN_BEGIN(DTO)

class AddOrderDTO : public oatpp::DTO {
	DTO_INIT(AddOrderDTO, DTO);

public:
	DTO_FIELD(Int32, supplier);
	DTO_FIELD_INFO(supplier) {
		info->description = ZH_WORDS_GETTER("purchasedingdan.add.field.supplier");
		info->required = true;
	};

	DTO_FIELD(Int32, time);
	DTO_FIELD_INFO(time) {
		info->description = ZH_WORDS_GETTER("purchasedingdan.add.field.time");
		info->required = true;
	};

	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("purchasedingdan.add.field.number");
		info->required = true;
	};

};

class DeleteOrderDTO : public AddOrderDTO {
	DTO_INIT(DeleteOrderDTO, AddOrderDTO);

public:

};

/* End DTO code-generation */
#include OATPP_CODEGEN_END(DTO)

#endif // _ADDDELETEORDERDTO_H_

