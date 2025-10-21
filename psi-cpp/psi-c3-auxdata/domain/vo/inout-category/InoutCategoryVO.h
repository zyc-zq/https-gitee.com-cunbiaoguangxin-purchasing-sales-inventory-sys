/*
	负责人：绿皮怪
	时间：2025.10.20
*/
#ifndef _INOUTCATEGORY_VO_
#define _INOUTCATEGORY_VO_

#include "../../GlobalInclude.h"
#include "../../dto/inout-category/InoutCategoryDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 收支类别-显示JsonVO，用于响应给客户端的Json对象
 */
class InoutCategoryJsonVO : public JsonVO<InoutCategoryDTO::Wrapper> {
	DTO_INIT(InoutCategoryJsonVO, JsonVO<InoutCategoryDTO::Wrapper>);
};

/**
 * 收支类别-分页显示JsonVO，用于响应给客户端的Json对象
 */
class InoutCategoryPageJsonVO : public JsonVO<InoutCategoryPageDTO::Wrapper> {
	DTO_INIT(InoutCategoryPageJsonVO, JsonVO<InoutCategoryPageDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_INOUTCATEGORY_VO_