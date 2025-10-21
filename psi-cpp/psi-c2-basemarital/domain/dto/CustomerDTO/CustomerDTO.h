#ifndef _CUSTOMER_DTO_H
#define _CUSTOMER_DTO_H

#include "domain/GlobalInclude.h"
#include "oatpp\core\Types.hpp"

#include OATPP_CODEGEN_BEGIN(DTO)
// 修改用户信息dto
class CustomerUpdateDTO : public oatpp::DTO{
  // 初始化DTO
  DTO_INIT(CustomerUpdateDTO, DTO);
  // id字段
  API_DTO_FIELD_DEFAULT(Int32, id, ZH_WORDS_GETTER("cus.field.id"));
    // 客户名称
  API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("cus.field.name"));
  // 客户编号
  API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("cus.field.number"));
  // 所属组织
  API_DTO_FIELD_DEFAULT(Int32, frame, ZH_WORDS_GETTER("cus.field.frame"));
  // 所属用户
  API_DTO_FIELD_DEFAULT(Int32, user, ZH_WORDS_GETTER("cus.field.user"));
  // 客户类别
  API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("cus.field.category"));
  // 客户等级
  API_DTO_FIELD_DEFAULT(String, grade, ZH_WORDS_GETTER("cus.field.grade"));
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

#include OATPP_CODEGEN_END(DTO)

#endif // !_CUSTOMER_DTO_H
