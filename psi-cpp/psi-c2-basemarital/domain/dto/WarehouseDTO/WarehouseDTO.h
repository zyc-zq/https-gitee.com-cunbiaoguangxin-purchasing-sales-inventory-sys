#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: mlg
 @Date: 2025/10/20 20:10:38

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
#ifndef _WAREHOUSE_DTO_
#define _WAREHOUSE_DTO_
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 示例新增数据传输对象
 */
class WarehouseUpdateDTO : public oatpp::DTO
{
	DTO_INIT(WarehouseUpdateDTO, DTO);
	// 仓库名称
	DTO_FIELD(String, name);
	DTO_FIELD_INFO(name) {
		info->description = ZH_WORDS_GETTER("Warehouse.field.name");
	}
	// 仓库编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("Warehouse.field.number");
	}
	// 所属组织
	DTO_FIELD(Int32, frame);
	DTO_FIELD_INFO(frame) {
		info->description = ZH_WORDS_GETTER("Warehouse.field.frame");
	}

	// 联系人员
	DTO_FIELD(String, contacts);
	DTO_FIELD_INFO(contacts) {
		info->description = ZH_WORDS_GETTER("Warehouse.field.contacts");
	}

	// 联系电话
	DTO_FIELD(String, tel);
	DTO_FIELD_INFO(tel) {
		info->description = ZH_WORDS_GETTER("Warehouse.field.tel");
	}
	// 仓库地址
	DTO_FIELD(String, add);
	DTO_FIELD_INFO(add) {
		info->description = ZH_WORDS_GETTER("Warehouse.field.add");
	}
	// 备注信息
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("Warehouse.field.data");
	}

	
	// 关联一个PayloadDTO负载数据对象
	CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);
};


#include OATPP_CODEGEN_END(DTO)
#endif // !_SAMPLE_DTO_