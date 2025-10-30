#pragma once
#ifndef _SUPPLIER_DTO_H
#define _SUPPLIER_DTO_H

#include "domain/GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)
/*
  新增供应商数据传输模型
*/
class SupplierAddDTO : public oatpp::DTO
{
  // 初始化DTO
  DTO_INIT(SupplierAddDTO, DTO)
  // 供应商名称
  API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("supplier.field.name"));
  // 供应商编号
  API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("supplier.field.number")); 
  // 所属组织
  API_DTO_FIELD_DEFAULT(Int32, frame, ZH_WORDS_GETTER("supplier.field.frame"));
  // 所属用户
  API_DTO_FIELD_DEFAULT(Int32, user, ZH_WORDS_GETTER("supplier.field.user"));
  // 供应商类别
  API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("supplier.field.category"));
  // 增值税税率
  API_DTO_FIELD_DEFAULT(Float32, rate, ZH_WORDS_GETTER("supplier.field.rate"));
  // 开户银行
  API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("supplier.field.bank"));
  // 银行账号
  API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("supplier.field.account"));
  // 纳税号码
  API_DTO_FIELD_DEFAULT(String, tax, ZH_WORDS_GETTER("supplier.field.tax"));
  // 备注信息
  API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("supplier.field.data"));
  // 联系资料
  API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("supplier.field.contacts"));
};

class SupplierUpdateDTO : public SupplierAddDTO
{
  // 初始化DTO
  DTO_INIT(SupplierUpdateDTO, SupplierAddDTO)
    // 供应商id
  API_DTO_FIELD_DEFAULT(Int32, id, ZH_WORDS_GETTER("supplier.field.id"));
};

class SupplierDTO : public oatpp::DTO
{
	DTO_INIT(SupplierDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("sup.field.id"));
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("sup.field.name"));
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("sup.field.category"));
	API_DTO_FIELD_DEFAULT(String, rate, ZH_WORDS_GETTER("sup.field.rate"));
	API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("sup.field.bank"));
	API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sup.field.account"));
	API_DTO_FIELD_DEFAULT(String, tax, ZH_WORDS_GETTER("sup.field.tax"));
	API_DTO_FIELD_DEFAULT(String, balance, ZH_WORDS_GETTER("sup.field.balance"));
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("sup.field.frame"));
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("sup.field.user"));
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sup.field.data"));
	API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("sup.field.contacts"));
};

//列表DTO
class SupplierListDTO : public oatpp::DTO
{
	DTO_INIT(SupplierListDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("sup.field.id"));
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("sup.field.name"));
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("sup.field.category"));
	API_DTO_FIELD_DEFAULT(String, rate, ZH_WORDS_GETTER("sup.field.rate"));
	API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("sup.field.bank"));
	API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sup.field.account"));
	API_DTO_FIELD_DEFAULT(String, tax, ZH_WORDS_GETTER("sup.field.tax"));
	API_DTO_FIELD_DEFAULT(String, balance, ZH_WORDS_GETTER("sup.field.balance"));
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("sup.field.frame"));
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("sup.field.user"));
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sup.field.data"));
	API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("sup.field.contacts"));
	/*// 供应商名称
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
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("supplier.field.data"));*/

};

//分页DTO
class SupplierListPageDTO : public PageDTO< SupplierListDTO::Wrapper>
{
	DTO_INIT(SupplierListPageDTO, PageDTO< SupplierListDTO::Wrapper>);

};

//供应商详情获取
class SupplierDetailDTO : public SupplierAddDTO
{
	DTO_INIT(SupplierDetailDTO, SupplierAddDTO);
    API_DTO_FIELD_DEFAULT(Int32, id, ZH_WORDS_GETTER("supplier.field.id"));
	API_DTO_FIELD_DEFAULT(Float32, balance, ZH_WORDS_GETTER("sup.field.balance"));
};

class SupFileAddDTO : public oatpp::DTO
{
	DTO_INIT(SupFileAddDTO, DTO);
	// 文件名
	API_DTO_FIELD_DEFAULT(String, filename, ZH_WORDS_GETTER("sup.field.filename"));
	// 文件类型编码
	API_DTO_FIELD_REQUIRE(String, fileType, ZH_WORDS_GETTER("sup.field.ft"), true);
	// 文件存储类型编码
	API_DTO_FIELD_REQUIRE(String, saveType, ZH_WORDS_GETTER("sup.field.st"), true);
	// 备注
	API_DTO_FIELD_DEFAULT(String, remark, ZH_WORDS_GETTER("sup.field.remark"));
	//数据
	API_DTO_FIELD_REQUIRE(oatpp::swagger::Binary, file, ZH_WORDS_GETTER("sup.field.file"), true);
};

#include OATPP_CODEGEN_END(DTO)

#endif

