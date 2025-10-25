#ifndef _PUECHASEDATAVO_H_
#define _PUECHASEDATAVO_H_

#include "../GlobalInclude.h"
#include "../dto/PurchaseDataDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 采购单数据显示JsonVO，用于响应给客户端的Json对象
 */
class PurchaseDataJsonVO : public JsonVO<PurchaseDataDTO::Wrapper> {
	DTO_INIT(PurchaseDataJsonVO, JsonVO<PurchaseDataDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_CUSTOMERVO_H_