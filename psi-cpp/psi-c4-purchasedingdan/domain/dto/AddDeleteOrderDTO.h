#ifndef _ADDDELETEORDERDTO_H_
#define _ADDDELETEORDERDTO_H_

#include "../GlobalInclude.h"
#include "oatpp/core/macro/codegen.hpp"

/* Begin DTO code-generation */
#include OATPP_CODEGEN_BEGIN(DTO)

class AddOrderDTO : public oatpp::DTO {
	DTO_INIT(AddOrderDTO, DTO);

public:
	DTO_FIELD(Int32, id);
	DTO_FIELD(Int32, supplier);
	DTO_FIELD(Int32, number);

};

class DeleteOrderDTO : public AddOrderDTO {
	DTO_INIT(DeleteOrderDTO, AddOrderDTO);

public:

};

/* End DTO code-generation */
#include OATPP_CODEGEN_END(DTO)

#endif // _ADDDELETEORDERDTO_H_

