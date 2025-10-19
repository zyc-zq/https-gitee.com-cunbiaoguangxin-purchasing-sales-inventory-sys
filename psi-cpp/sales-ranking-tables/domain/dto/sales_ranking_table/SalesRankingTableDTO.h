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
#ifndef _SALES_RANKING_TABLE_DTO_
#define _SALES_RANKING_TABLE_DTO_

#include "oatpp/core/macro/codegen.hpp"
#include "oatpp/core/Types.hpp"
#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 销售排行表格数据DTO
 */
class GoodsData : public oatpp::DTO
{
	// 初始化
	DTO_INIT(GoodsData, DTO);

	/**
	 * 商品名称
	 */
	DTO_FIELD(String, name);
	DTO_FIELD_INFO(name) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.name");
	}

	/**
	 * 辅助属性
	 */
	DTO_FIELD(String, auxiliary);
	DTO_FIELD_INFO(auxiliary) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.auxiliary");
	}

	/**
	 * 商品编号
	 */
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.number");
	}

	/**
	 * 规格型号
	 */
	DTO_FIELD(String, spec);
	DTO_FIELD_INFO(spec) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.spec");
	}

	/**
	 * 单位
	 */
	DTO_FIELD(String, unit);
	DTO_FIELD_INFO(unit) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.unit");
	}

	/**
	 * 数量
	 */
	DTO_FIELD(String, quantity);
	DTO_FIELD_INFO(quantity) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.quantity");
	}

	/**
	 * 折扣额
	 */
	DTO_FIELD(String, discount);
	DTO_FIELD_INFO(discount) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.discount");
	}

	/**
	 * 税额
	 */
	DTO_FIELD(String, tax);
	DTO_FIELD_INFO(tax) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.tax");
	}

	/**
	 * 价税合计
	 */
	DTO_FIELD(String, total);
	DTO_FIELD_INFO(total) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.total");
	}

	/**
	 * 成本
	 */
	DTO_FIELD(String, cost);
	DTO_FIELD_INFO(cost) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.cost");
	}

	/**
	 * 总成本
	 */
	DTO_FIELD(String, totalCost);
	DTO_FIELD_INFO(totalCost) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.total_cost");
	}

	/**
	 * 毛利润
	 */
	DTO_FIELD(String, profit);
	DTO_FIELD_INFO(profit) {
		info->description = ZH_WORDS_GETTER("sales_ranking_table.field.profit");
	}
};

class SalesRankingTablePageDTO: public PageDTO<GoodsData::Wrapper>
{
	DTO_INIT(SalesRankingTablePageDTO,PageDTO<GoodsData::Wrapper>)
};


#include OATPP_CODEGEN_END(DTO)

#endif // _SALES_RANKING_TABLE_DTO_