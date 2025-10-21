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
#ifndef _GOODSDTO_H_
#define _GOODSDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 客户列表数据传输模型
 */
class GoodsListDTO : public oatpp::DTO
{
	DTO_INIT(GoodsListDTO, DTO);
	// 客户ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("cus.field.id"));
	// 客户名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("cus.field.name"));
	// 客户编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.field.number"));
	// 客户类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("cus.field.category"));

	//
};

/**
 * 客户列表分页数据传输模型
 */
class GoodsListPageDTO : public PageDTO<GoodsListDTO::Wrapper>
{
	DTO_INIT(GoodsListPageDTO, PageDTO<GoodsListDTO::Wrapper>);
};

/**
 * 客户新增数据传输模型
 */
class GoodsAddDTO : public oatpp::DTO
{
	DTO_INIT(GoodsAddDTO, DTO);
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
class GoodsDetailDTO : public GoodsAddDTO
{
	DTO_INIT(GoodsDetailDTO, GoodsAddDTO);
	// 客户ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("cus.field.id"));
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_CUSTOMERDTO_H_