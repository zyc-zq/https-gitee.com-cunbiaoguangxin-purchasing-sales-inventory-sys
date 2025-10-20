#pragma
#ifndef _SUPPLIER_DTO_H
#define _SUPPLIER_DTO_H

#include "../../GlobalInclude.h"
#include "oatpp\core\Types.hpp"

#include OATPP_CODEGEN_BEGIN(DTO)
/*
  供应商新增数据传输模型
*/
class SupplierAddDTO : public oatpp : DTO
{
  DTO_INIT(SupplierAddDTO, DTO)
  // 供应商名称
  API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("cus.field.name"));
  // 供应商编号
  API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("cus.field.number")); 
  // 所属组织
  API_DTO_FIELD_DEFAULT(Int32, frame, ZH_WORDS_GETTER("cus.field.frame"));
  // 所属用户
  API_DTO_FIELD_DEFAULT(Int32, user, ZH_WORDS_GETTER("cus.field.user"));
  // 供应商类别
  API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("cus.field.category"));
  // 增值税税率
  API_DTO_FIELD_DEFAULT(Float32, rate, ZH_WORDS_GETTER("cus.field.rate"));
  // 开户银行
  API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("cus.field.bank"));
  // 银行账号
  API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("cus.field.account"));
  // 纳税号码
  API_DTO_FIELD_DEFAULT(String, tax, ZH_WORDS_GETTER("cus.field.tax"));
  // 备注信息
  API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("cus.field.data"));
  // 联系资料
  API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("cus.field.contacts"));
};

#include OATPP_CODEGEN_BEGIN(DTO)

#endif // !_SUPPLIER_DTO_H



