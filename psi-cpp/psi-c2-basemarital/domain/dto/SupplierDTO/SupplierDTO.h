#pragma once
#ifndef _SUPPLIERDTO_H_
#define _SUPPLIERDTO_H_

#include "../../GlobalInclude.h"
#include "../../domain/dto/SupplierDTO/SupplierDTO.h"
#include "../../domain/vo/SupplierVO/SupplierVO.h"
#include "../../domain/query/SupplierQuery/SupplierQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)
//列表DTO
class SupplierListDTO : public oatpp::DTO
{
	DTO_INIT(SupplierListDTO, DTO);
	// 供应商名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("supplier.field.name"));
	// 供应商编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("supplier.field.number"));
	// 供应商类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("supplier.field.category"));
	//供应商联系用户
	API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("supplier.field.contacts"));
	//供应商联系电话
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("supplier.field.tel"));
	// 供应商所属用户
	API_DTO_FIELD_DEFAULT(Int32, user, ZH_WORDS_GETTER("supplier.field.user"));
	// 供应商备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("supplier.field.data"));

};

//分页DTO
class SupplierListPageDTO : public PageDTO< SupplierListDTO::Wrapper>
{
	DTO_INIT(SupplierListPageDTO, PageDTO< SupplierListDTO::Wrapper>);

};

class SupplierAddDTO : public oatpp::DTO
{
	DTO_INIT(SupplierAddDTO, DTO);
	// 供应商名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("supplier.field.name"));
	// 供应商编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("supplier.field.number"));
	// 供应商类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("supplier.field.category"));
	//供应商联系用户
	API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("supplier.field.contacts"));
	//供应商联系电话
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("supplier.field.tel"));
	// 供应商所属用户
	API_DTO_FIELD_DEFAULT(Int32, user, ZH_WORDS_GETTER("supplier.field.user"));
	// 供应商备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("supplier.field.data"));
};



//供应商详情获取
class SupplierDetailDTO : SupplierAddDTO
{
	DTO_INIT(SupplierDetailDTO, SupplierAddDTO);
};

#include OATPP_CODEGEN_END(DTO)

#endif

