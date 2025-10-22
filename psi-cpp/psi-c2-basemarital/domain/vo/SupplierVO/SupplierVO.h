#pragma once
#ifndef _SUPPLIERDTO_H_
#define _SUPPLIERDTO_H_

#include "../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)
//显示供应商列表
class SupplierListJsonVO : public oatpp:DTO
{
	DTO_INIT(SupplierListDTO, DTO);
};

//分页显示供应商列表
class SupplierListPageJsonVO : public JsonVO<SupplierListPageJsonVO::Wrapper>
{
	DTO_INIT(SupplierListPageJsonVO, JsonVO<SupplierListPageJsonVO::Wrapper>);
};

//供应商详情显示
class SupplierDetailJsonVO : public JsonVO<SupplierDetailDTOJsonVO::Wrapper>
{
	DTO_INIT(SupplierDetailJsonVO, JsonVO<SupplierDetailDTOJsonVO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif

