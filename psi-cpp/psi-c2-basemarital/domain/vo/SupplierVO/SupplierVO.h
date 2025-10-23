#pragma once
#ifndef _SUPPLIERVO_H_
#define _SUPPLIERVO_H_

#include "../../GlobalInclude.h"
#include "../../dto/SupplierDTO/SupplierDTO.h"
#include OATPP_CODEGEN_BEGIN(DTO)
//显示供应商列表
class SupplierListJsonVO : public JsonVO< SupplierListDTO::Wrapper>
{
	DTO_INIT(SupplierListJsonVO, JsonVO< SupplierListDTO::Wrapper>);
};

//分页显示供应商列表
class SupplierListPageJsonVO : public JsonVO<SupplierListPageDTO::Wrapper>
{
	DTO_INIT(SupplierListPageJsonVO, JsonVO<SupplierListPageDTO::Wrapper>);
};

//供应商详情显示
class SupplierDetailJsonVO : public JsonVO<SupplierDetailDTO::Wrapper>
{
	DTO_INIT(SupplierDetailJsonVO, JsonVO<SupplierDetailDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif

