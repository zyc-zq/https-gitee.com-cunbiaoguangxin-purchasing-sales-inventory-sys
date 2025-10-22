#pragma once

#include "../GlobalInclude.h"
#include "domain/dto/SaleOrderListDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class SaleOrderListPageJsonVO :public JsonVO<SaleOrderListPageDTO::Wrapper>{
	DTO_INIT(SaleOrderListPageJsonVO, JsonVO<SaleOrderListPageDTO::Wrapper>);
};

class SaleOrderDetailJsonVO :public JsonVO<SaleOrderDetailDTO::Wrapper> {
	DTO_INIT(SaleOrderDetailJsonVO, JsonVO<SaleOrderDetailDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
