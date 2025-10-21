




#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/18 19:25:14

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
#ifndef _OrganizationDTO_H_
#define _OrganizationDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 组织列表数据传输模型
 */
class OrganizationListDTO : public oatpp::DTO
{
	DTO_INIT(OrganizationListDTO, DTO);
	//组织ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("organization.field.id"));
	//组织名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("organization.field.name"));
	//组织排序
	API_DTO_FIELD_DEFAULT(String, sort, ZH_WORDS_GETTER("organization.field.sort"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("organization.field.data"));
	//所属ID(PID)
	API_DTO_FIELD_DEFAULT(String, pid, ZH_WORDS_GETTER("organization.field.pid"));
};

/**
 * 组织结构树数据传输模型
 */
class OrganizationTreeDTO : public oatpp::DTO
{
	DTO_INIT(OrganizationTreeDTO, DTO);
	//组织ID
	API_DTO_FIELD_DEFAULT(Int64, id, ZH_WORDS_GETTER("organization.field.id"));
	//组织名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("organization.field.name"));
	//组织排序
	API_DTO_FIELD_DEFAULT(Int8, sort, ZH_WORDS_GETTER("organization.field.sort"));
	//所属ID(PID)
	API_DTO_FIELD_DEFAULT(Int64, pid, ZH_WORDS_GETTER("organization.field.pid"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("organization.field.data"));

};

//新增组织
class OrganizationAddDTO : public oatpp::DTO
{
	DTO_INIT(OrganizationAddDTO, DTO);
	//新添组织名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("organization.field.name"));
	//新添组织所属组织
	API_DTO_FIELD_DEFAULT(Int64, pid, ZH_WORDS_GETTER("organization.field.pid"));
	//新添组织排序
	API_DTO_FIELD_DEFAULT(Int8, sort, ZH_WORDS_GETTER("organization.field.sort"));
	//新添组织备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("organization.field.data"));
};

/*
* 组织详情数据传输模型
*/
class OrganizationDetailDTO : public OrganizationAddDTO
{
	DTO_INIT(OrganizationDetailDTO, OrganizationAddDTO);
	//组织ID
	API_DTO_FIELD_DEFAULT(String, id, ("organization.field.id"));
};


////新增组织
//class OrganizationAddDTO : public oatpp::DTO
//{
//    DTO_INIT(OrganizationAddDTO, DTO);
//    //新添组织id
//    //API_DTO_FIELD_DEFAULT(Int8, id, ZH_WORDS_GETTER("organization.field.id"));
//    //新添组织名称
//    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("organization.field.name"));
//    //新添组织所属组织
//    API_DTO_FIELD_DEFAULT(Int8, pid, ZH_WORDS_GETTER("organization.field.pid"));
//    //新添组织排序
//    API_DTO_FIELD_DEFAULT(Int8, sort, ZH_WORDS_GETTER("organization.field.sort"));
//    //新添组织备注信息
//    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("organization.field.data"));
//};

///*
//* 组织详情数据传输模型
//*/
//class OrganizationDetailDTO : public OrganizationAddDTO
//{
//    DTO_INIT(OrganizationDetailDTO, OrganizationAddDTO);
//    //组织ID
//    API_DTO_FIELD_DEFAULT(Int8, id, ZH_WORDS_GETTER("organization.field.id"));
//};



#include OATPP_CODEGEN_END(DTO)

#endif // !_OrganizationDTO_H_