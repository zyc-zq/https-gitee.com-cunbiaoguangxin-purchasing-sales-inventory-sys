#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 11:36:29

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
#ifndef _SAMPLE_QUERY_
#define _SAMPLE_QUERY_

#include "../psi-c2-basemarital/domain/GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class WarehouseQuery : public PageQuery
{
	//初始化
	DTO_INIT(WarehouseQuery, PageQuery);
	//仓库名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("ware.field.name"));
	//仓库编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("ware.field.number"));
	//联系人员
	API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("ware.field.contacts"));
	//联系电话
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("ware.field.tel"));
	//仓库地址
	API_DTO_FIELD_DEFAULT(String, add, ZH_WORDS_GETTER("ware.field.add"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("ware.field.data"));



};
#include OATPP_CODEGEN_END(DTO)
#endif // !_SAMPLE_QUERY_