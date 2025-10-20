


#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2023/10/13 21:38:24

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
#ifndef _PERSONNELDTO_H_
#define _PERSONNELDTO_H_

#include "../../GlobalInclude.h"
// 人员增删模型
#include OATPP_CODEGEN_BEGIN(DTO)

// 人员新增数据传输模型
class PersonnelAddDTO : public oatpp::DTO
{
	DTO_INIT(PersonnelAddDTO, DTO);
	// 人员名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("per.field.name"));
	// 人员编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("per.field.number"));
	// 所属组织
	API_DTO_FIELD_DEFAULT(String, orgId, ZH_WORDS_GETTER("per.field.frame"));
	// 人员性别
	API_DTO_FIELD_DEFAULT(Int8, sex, ZH_WORDS_GETTER("per.field.sex"));
	// 联系电话
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("per.field.tel"));
	// 联系地址
	API_DTO_FIELD_DEFAULT(String, add, ZH_WORDS_GETTER("per.field.add"));
	// 身份证号
	API_DTO_FIELD_DEFAULT(String, card, ZH_WORDS_GETTER("per.field.card"));
	// 备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("per.field.data"));
};

// 删除


/**
 * 人员列表数据传输模型
 */
class PersonnelListDTO : public oatpp::DTO
{
	DTO_INIT(PersonnelListDTO, DTO);
	// 人员名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("per.field.name"));
	// 人员编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("per.field.number"));
	// 人员性别
	API_DTO_FIELD_DEFAULT(Int8, sex, ZH_WORDS_GETTER("per.field.sex"));
	// 人员联系电话
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("per.field.tel"));
	// 人员联系地址
	API_DTO_FIELD_DEFAULT(String, add, ZH_WORDS_GETTER("per.field.add"));
	// 身份证号
	API_DTO_FIELD_DEFAULT(String, card, ZH_WORDS_GETTER("per.field.card"));
	// 备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("per.field.data"));
};

/**
 * 人员列表分页数据传输模型
 */
class PersonnelListPageDTO : public PageDTO<PersonnelListDTO::Wrapper>
{
	DTO_INIT(PersonnelListPageDTO, PageDTO<PersonnelListDTO::Wrapper>);
};

/**
 * 人员详情数据传输模型
 */
class PersonnelDetailDTO : public PersonnelListDTO
{
	DTO_INIT(PersonnelDetailDTO, PersonnelListDTO);
	// 客户ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("per.field.id"));
};


#include OATPP_CODEGEN_END(DTO)

#endif // 














