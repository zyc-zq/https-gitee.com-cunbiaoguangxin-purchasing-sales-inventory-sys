#pragma
#ifndef _SUPPLIER_DTO_H
#define _SUPPLIER_DTO_H

#include "domain/GlobalInclude.h"
// #include "oatpp\core\Types.hpp"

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
#include OATPP_CODEGEN_END(DTO)


#endif // !_SUPPLIER_DTO_H



