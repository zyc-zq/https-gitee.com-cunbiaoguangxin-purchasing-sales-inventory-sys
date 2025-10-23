#ifndef _PURCHASELISTVO_H_
#define _PURCHASELISTVO_H_

#include "../GlobalInclude.h"
#include "../dto/PurchaseListDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 采购订单详情显示JsonVO，用于响应给客户端的Json对象
 */
class PurchseListJsonVO : public JsonVO<PurchaseListDTO::Wrapper> {
	DTO_INIT(PurchseListJsonVO, JsonVO<PurchaseListDTO::Wrapper>);
};

/**
 * 客户列表分页显示JsonVO，用于响应给客户端的Json对象
 */
class PurchseListPageJsonVO : public JsonVO<PurchaseListDTO::Wrapper> {
	DTO_INIT(PurchseListPageJsonVO, JsonVO<PurchaseListDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)



#endif // !_PURCHASELISTVO_H_