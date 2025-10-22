#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 10:59:38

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
#ifndef _SAMPLE_DTO_
#define _SAMPLE_DTO_
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 示例新增数据传输对象
 */
class WareListDTO : public oatpp::DTO
{
	//初始化DTO
	DTO_INIT(WareListDTO, DTO);
	//仓库名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("ware.field.name"));
	//仓库编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("ware.field.number"));
	//所属组织
	API_DTO_FIELD_DEFAULT(Int32, frame, ZH_WORDS_GETTER("ware.field.frame"));
};

/**
 * 示例传输对象
 */
//class WareListPageDTO : public PageDTO<WareListDTO::Wrapper>
//{
//	//初始化DTO
//	DTO_INIT(WareListDTO, DTO);
//	//仓库名称
//	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("ware.field.name"));
//	//仓库编号
//	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("ware.field.number"));
//	//所属组织
//	API_DTO_FIELD_DEFAULT(int, frame, ZH_WORDS_GETTER("ware.field.frame"));
//};

/**
 * 示例分页传输对象
 */
class WareListPageDTO : public PageDTO<WareListDTO::Wrapper>
{
	//初始化DTO
	DTO_INIT(WareListPageDTO, PageDTO<WareListDTO::Wrapper>);
	
};

//定义仓库名称列表DTO
class WareNameListDTO : public oatpp::DTO
{
	//初始化DTO
	DTO_INIT(WareNameListDTO, DTO);
	//仓库名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("ware.field.name"));
	//仓库编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("ware.field.number"));
	//所属组织
	API_DTO_FIELD_DEFAULT(Int32,id, ZH_WORDS_GETTER("ware.field.id"));
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_SAMPLE_DTO_