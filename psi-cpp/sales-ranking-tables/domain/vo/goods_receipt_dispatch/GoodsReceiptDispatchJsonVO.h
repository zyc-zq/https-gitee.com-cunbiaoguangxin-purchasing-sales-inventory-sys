#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 11:16:58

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
#ifndef _GOODS_RECEIPT_DISPATCH_JSON_VO_
#define _GOODS_RECEIPT_DISPATCH_JSON_VO_

#include "../../GlobalInclude.h"
#include "../../dto/goods_receipt_dispatch/GoodsReceiptDispatchDTO.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 商品收发汇总表分页响应VO
 */
class GoodsReceiptDispatchJsonVO : public JsonVO<GoodsReceiptDispatchPageDTO::Wrapper>
{
	// 初始化
	DTO_INIT(GoodsReceiptDispatchJsonVO, JsonVO<GoodsReceiptDispatchPageDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_GOODS_RECEIPT_DISPATCH_JSON_VO_