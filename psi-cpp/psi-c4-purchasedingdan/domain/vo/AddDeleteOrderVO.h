#ifndef _ADDDELETEORDERVO_H_
#define __ADDDELETEORDERVO_H_

#include "../dto/AddDeleteOrderDTO.h"
#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 定义一个用户信息显示JsonVO对象，用于响应给客户端
 */
class AddOrderJsonVO : public JsonVO<AddOrderDTO::Wrapper>
{
	DTO_INIT(AddOrderJsonVO, JsonVO<AddOrderDTO::Wrapper>);
};


#include OATPP_CODEGEN_END(DTO)
#endif // _H_ADDDELETEORDERVO_H_
