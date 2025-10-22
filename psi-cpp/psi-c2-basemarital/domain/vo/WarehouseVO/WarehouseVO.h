#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 11:34:14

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
#ifndef _SAMPLE_VO_
#define _SAMPLE_VO_

#include "../../GlobalInclude.h"
#include "../../dto/WarehouseDTO/WarehouseDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 仓库列表显示JsonVO，用于响应给客户端的Json对象
 */
class WareListJsonVO : public JsonVO<WareListDTO::Wrapper> {
	DTO_INIT(WareListJsonVO, JsonVO<WareListDTO::Wrapper>);
};

/**
 * 仓库列表分页显示JsonVO，用于响应给客户端的Json对象
 */
class WareListPageJsonVO : public JsonVO<WareListPageDTO::Wrapper> {
	DTO_INIT(WareListPageJsonVO, JsonVO<WareListPageDTO::Wrapper>);
};

/**
 * 仓库名称列表显示JsonVO，用于响应给客户端的Json对象
 */
class WareNameListJsonVO : public JsonVO<WareNameListDTO::Wrapper> {
	DTO_INIT(WareNameListJsonVO, JsonVO<WareNameListDTO::Wrapper>);
};


#include OATPP_CODEGEN_END(DTO)

#endif // !_SAMPLE_VO_