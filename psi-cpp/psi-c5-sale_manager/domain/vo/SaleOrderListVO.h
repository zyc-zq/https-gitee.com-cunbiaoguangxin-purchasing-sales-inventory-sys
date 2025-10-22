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

/*
	将生成的销售单响应给客户端的JSON对象
*/
class SO_by_saleJsonVO : public JsonVO<addSO_by_saleDTO::Wrapper> {
	DTO_INIT(SO_by_saleJsonVO, JsonVO<addSO_by_saleDTO::Wrapper>);
};

/*
	将生成的销售单响应给客户端的JSON对象
*/
class PO_by_saleJsonVO : public JsonVO<addPO_by_saleDTO::Wrapper> {
	DTO_INIT(PO_by_saleJsonVO, JsonVO<addPO_by_saleDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
