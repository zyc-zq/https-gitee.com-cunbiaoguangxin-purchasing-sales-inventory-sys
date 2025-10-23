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
#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/18 19:32:21

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

	  https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#ifndef _CUSTOMERDTO_H_
#define _CUSTOMERDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 客户列表数据传输模型
 */
class CustomerListDTO : public oatpp::DTO
{
	DTO_INIT(CustomerListDTO, DTO);
	// 客户ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("cus.field.id"));
	// 客户名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("cus.field.name"));
	// 客户编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("cus.field.number"));
	// 客户类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("cus.field.category"));
	// 客户等级
	API_DTO_FIELD_DEFAULT(String, grade, ZH_WORDS_GETTER("cus.field.grade"));
	// 联系人员
	API_DTO_FIELD_DEFAULT(String, contact_person, ZH_WORDS_GETTER("cus.field.contact_person"));
	// 联系电话
	API_DTO_FIELD_DEFAULT(String, telephone, ZH_WORDS_GETTER("cus.field.telephone"));
	// 所属用户
	API_DTO_FIELD_DEFAULT(String, username, ZH_WORDS_GETTER("cus.field.username"));
	// 备注信息
	API_DTO_FIELD_DEFAULT(String, memo, ZH_WORDS_GETTER("cus.field.memo"));
};

/**
 * 客户列表分页数据传输模型
 */
class CustomerListPageDTO : public PageDTO<CustomerListDTO::Wrapper>
{
	DTO_INIT(CustomerListPageDTO, PageDTO<CustomerListDTO::Wrapper>);
};

/**
 * 客户新增数据传输模型
 */
class CustomerAddDTO : public oatpp::DTO
{
	DTO_INIT(CustomerAddDTO, DTO);
	// 客户名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("cus.field.name"));
	// 客户编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("cus.field.number"));
	// 客户类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("cus.field.category"));

	// 后面的我演示就不在编写，大家写的时候一定要根据业务完整编写
};

/**
 * 客户详情数据传输模型
 */
class CustomerDetailDTO : public CustomerAddDTO
{
	DTO_INIT(CustomerDetailDTO, CustomerAddDTO);
	// 客户ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("cus.field.id"));
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_CUSTOMERDTO_H_