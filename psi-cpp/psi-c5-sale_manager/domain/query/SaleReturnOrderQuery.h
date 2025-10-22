#pragma once

//销售退货单
#ifndef _SALERETURNORDERQUERY_H_
#define _SALERETURNORDERQUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售退货单列表（条件+分页）
class SreListQuery : public PageQuery {

	DTO_INIT(SreListQuery, PageQuery);

	//商品名称
	API_DTO_FIELD_REQUIRE(String, name, ZH_WORDS_GETTER("goods.field.name"), false);
	//单据编号
	API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("sre.field.number"), false);
	//客户
	API_DTO_FIELD_REQUIRE(String, customer, ZH_WORDS_GETTER("sre.field.customer"), false);
	//关联人员
	API_DTO_FIELD_REQUIRE(String, people, ZH_WORDS_GETTER("sre.field.people"), false);
	//搜索开始时间
	API_DTO_FIELD_REQUIRE(String, begintime, ZH_WORDS_GETTER("sre.field.begintime"), false);
	//搜索结束时间
	API_DTO_FIELD_REQUIRE(String, endtime, ZH_WORDS_GETTER("sre.field.endtime"), false);
	//制单人
	API_DTO_FIELD_REQUIRE(String, user, ZH_WORDS_GETTER("sre.field.user"), false);
	//审核状态[0:未审核|1:已审核]
	API_DTO_FIELD_REQUIRE(Int8, examine, ZH_WORDS_GETTER("sre.field.examine"), false);
	//核销状态[0:未核销|1:部分核销|2:已核销]
	API_DTO_FIELD_REQUIRE(Int8, nucleus, ZH_WORDS_GETTER("sre.field.nucleus"), false);
	//费用状态[0:未结算|1:部分解释|2:已结算|3:无需结算]
	API_DTO_FIELD_REQUIRE(Int8, cse, ZH_WORDS_GETTER("sre.field.cse"), false);
	//发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]
	API_DTO_FIELD_REQUIRE(Int8, invoice, ZH_WORDS_GETTER("sre.field.invoice"), false);
	//核对状态[0:未核对|1:已核对]
	API_DTO_FIELD_REQUIRE(Int8, check, ZH_WORDS_GETTER("sre.field.check"), false);
	//备注信息
	API_DTO_FIELD_REQUIRE(String, data, ZH_WORDS_GETTER("sre.field.data"), false);
};

// 获取退货单详情
class SreDetailQuery : public oatpp::DTO {

	DTO_INIT(SreDetailQuery, DTO);

	// 退货单id
	API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sre.field.listid"), true);
};

#include OATPP_CODEGEN_END(DTO)

#endif