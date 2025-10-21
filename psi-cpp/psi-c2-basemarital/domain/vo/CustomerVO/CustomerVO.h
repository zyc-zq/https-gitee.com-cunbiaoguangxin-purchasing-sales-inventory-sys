#ifndef _CustomerVO_H_
#define _CustomerVO_H_

#include "../../GlobalInclude.h"
#include <oatpp/core/macro/codegen.hpp>
#include "../../dto/CustomerDTO/CustomerDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)
//修改客户JsonVO实体
class CustomerModifyJsonVO : public JsonVO<CustomerModifyDTO::Wrapper> {
public:
    DTO_INIT(CustomerModifyJsonVO, JsonVO<CustomerModifyDTO::Wrapper>);

};

#include OATPP_CODEGEN_END(DTO)
#endif //_CustomerDTO_H_ 