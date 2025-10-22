#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: mlg
 @Date: 2025/10/20 21:27:38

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
#ifndef _FUNDS_DTO_
#define _FUNDS_DTO_
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 示例新增数据传输对象
 */
class FundsAddDTO : public oatpp::DTO
{
	DTO_INIT(FundsAddDTO, DTO);
	// 账户名称
	DTO_FIELD(String, name);
	DTO_FIELD_INFO(name) {
		info->description = ZH_WORDS_GETTER("funds.field.name");
	}
	// 账户编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("funds.field.number");
	}
	// 所属组织
	DTO_FIELD(Int32, frame);
	DTO_FIELD_INFO(frame) {
		info->description = ZH_WORDS_GETTER("funds.field.frame");
	}

	// 余额日期
	DTO_FIELD(Int32, time);
	DTO_FIELD_INFO(time) {
		info->description = ZH_WORDS_GETTER("funds.field.time");
	}
	// 账户余额
	DTO_FIELD(Float32, balance);
	DTO_FIELD_INFO(balance) {
		info->description = ZH_WORDS_GETTER("funds.field.balance");
	}
	// 备注信息
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("funds.field.data");
	}
	

	// 关联一个PayloadDTO负载数据对象
	CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);
};

/**
 * 示例传输对象
 */
class FundsDTO : public FundsAddDTO
{
	DTO_INIT(FundsDTO, FundsAddDTO);
};

/**
 * 示例分页传输对象
 */
class FundsPageDTO : public PageDTO<FundsDTO::Wrapper>
{
	DTO_INIT(FundsPageDTO, PageDTO<FundsDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_SAMPLE_DTO_