#ifndef _CustomerDTO_H_
#define _CustomerDTO_H_

#include "../../GlobalInclude.h"
#include <oatpp/core/macro/codegen.hpp>

#include OATPP_CODEGEN_BEGIN(DTO)

//修改客户数据定义
class CustomerModifyDTO : public oatpp::DTO {
public:
    DTO_INIT(CustomerModifyDTO, DTO);
    //ID
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("cus.field.id"));

    //客户名称
    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("cus.field.name"));

    //拼音信息
    API_DTO_FIELD_DEFAULT(String, py, ZH_WORDS_GETTER("cus.field.py"));

    //客户编号
    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("cus.field.number"));

    //所属组织
    API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("cus.field.frame"));

    //所属用户
    API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("cus.field.user"));

    //客户类别
    API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("cus.field.category"));

    //客户等级
    API_DTO_FIELD_DEFAULT(String, grade, ZH_WORDS_GETTER("cus.field.grade"));

    //开户银行
    API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("cus.field.bank"));

    //银行账号
    API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("cus.field.account"));

    //联系资料
    API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("cus.field.contacts"));

    //应收款余额
    API_DTO_FIELD_DEFAULT(Float64, balance, ZH_WORDS_GETTER("cus.field.balance"));

    //扩展信息
    API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("cus.field.more"));

};


#include OATPP_CODEGEN_END(DTO)
#endif //_CustomerDTO_H_ 