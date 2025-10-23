

#ifndef _CUSTOMERVO_H
#define _CUSTOMERVO_H

#include "../../GlobalInclude.h"
#include "domain/dto/CustomerDTO/CustomerDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class CustomerAddResponseVO : public JsonVO<CustomerAddResponseDTO::Wrapper>
{
	DTO_INIT(CustomerAddResponseVO, JsonVO<CustomerAddResponseDTO::Wrapper>);

};

class CustomerUpdateResponseVO : public JsonVO<CustomerUpdateResponseDTO::Wrapper>
{
	DTO_INIT(CustomerUpdateResponseVO, JsonVO<CustomerUpdateResponseDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_CUSTOMERVO_H

