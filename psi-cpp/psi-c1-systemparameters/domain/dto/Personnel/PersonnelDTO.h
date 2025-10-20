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
#ifndef _PERSONNELDTO_H_
#define _PERSONNELDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)
/**
 * 上传人员信息文件对象
 */
class PersonnelExeclAddDTO : public oatpp::DTO
{
	DTO_INIT(PersonnelExeclAddDTO, DTO);
	// 人员名称
	API_DTO_FIELD_REQUIRE(oatpp::swagger::Binary, filename, ZH_WORDS_GETTER("personnel.file.name"), true);
};
/**
 * 文件导入时所用人员信息对象
 */
class PersonnelImportDTO : public oatpp::DTO
{
	DTO_INIT(PersonnelImportDTO, DTO);
	// 人员名称
	API_DTO_FIELD_REQUIRE(String, name, ZH_WORDS_GETTER("personnel.field.name"), true);
	// 拼音信息
	API_DTO_FIELD_REQUIRE(String, py, ZH_WORDS_GETTER("personnel.field.py"), false);
	// 人员编号
	API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("personnel.field.number"), true);
	// 所属组织
	API_DTO_FIELD_REQUIRE(String, frame, ZH_WORDS_GETTER("personnel.field.frame"), true);
	// 人员性别
	API_DTO_FIELD_REQUIRE(Int32, sex, ZH_WORDS_GETTER("personnel.field.sex"), false);
	// 联系电话
	API_DTO_FIELD_REQUIRE(String, tel, ZH_WORDS_GETTER("personnel.field.tel"), false);
	// 联系地址
	API_DTO_FIELD_REQUIRE(String, add, ZH_WORDS_GETTER("personnel.field.add"), false);
	// 身份证号
	API_DTO_FIELD_REQUIRE(String, card, ZH_WORDS_GETTER("personnel.field.card"), false);
	// 备注信息
	API_DTO_FIELD_REQUIRE(String, data, ZH_WORDS_GETTER("personnel.field.data"), false);
	// 扩展信息
	API_DTO_FIELD_REQUIRE(String, more, ZH_WORDS_GETTER("personnel.field.more"), false);
};

/**
 * 文件导出时所用人员信息对象
 */
class PersonnelExportDTO : public PersonnelImportDTO
{
	DTO_INIT(PersonnelExportDTO, PersonnelImportDTO);
	// 人员ID
	API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("personnel.field.id"), true);
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_PERSONNELDTO_H_