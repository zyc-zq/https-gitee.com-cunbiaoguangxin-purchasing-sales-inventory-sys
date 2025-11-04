#pragma once
#ifndef _PURCHASEORDERJDTO_H_
#define _PURCHASEORDERJDTO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 新增采购单数据传输模型
 */
class OrderAddDTO : public oatpp::DTO
{
	DTO_INIT(OrderAddDTO, DTO);
	// 供应商
	API_DTO_FIELD_REQUIRE(String, buy_supplier, ZH_WORDS_GETTER("js.buy.supplier"), true);
	// 单据时间
	API_DTO_FIELD_REQUIRE(String, buy_time, ZH_WORDS_GETTER("js.buy.time"), true);
	// 单据编号
	API_DTO_FIELD_REQUIRE(String, buy_number, ZH_WORDS_GETTER("js.buy.number"), true);

	// 商品id
	API_DTO_FIELD_REQUIRE(String, goods_id, ZH_WORDS_GETTER("js.goods.id"), true);
	// 仓库id
	API_DTO_FIELD_REQUIRE(String, warehouse_id, ZH_WORDS_GETTER("js.warehouse.id"), true);
	// 单价
	API_DTO_FIELD_REQUIRE(String, goods_buy, ZH_WORDS_GETTER("js.goods.buy"), true);
	// 数量
	API_DTO_FIELD_REQUIRE(String, goods_number, ZH_WORDS_GETTER("js.goods.number"), true);
	// 单据金额
	API_DTO_FIELD_REQUIRE(String, buy_total, ZH_WORDS_GETTER("js.buy.total"), true);
	// 实际金额
	API_DTO_FIELD_REQUIRE(String, buy_actual, ZH_WORDS_GETTER("js.buy.actual"), true);
	// 实付金额
	API_DTO_FIELD_REQUIRE(String, buy_money, ZH_WORDS_GETTER("js.buy.money"), true);
	// 单据费用										   
	API_DTO_FIELD_REQUIRE(String, buy_cost, ZH_WORDS_GETTER("js.buy.cost"), true);
	// 结算账户										   
	API_DTO_FIELD_REQUIRE(String, buy_account, ZH_WORDS_GETTER("js.buy.account"), true);
	// 关联人员									   
	API_DTO_FIELD_REQUIRE(String, buy_people, ZH_WORDS_GETTER("js.buy.people"), false);
	// 物流信息										   
	API_DTO_FIELD_REQUIRE(String, buy_logistics, ZH_WORDS_GETTER("js.buy.logistics"), false);
	// 单据附件											   
	//API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("js.buy.total"), 1);
	// 备注信息										   
	API_DTO_FIELD_REQUIRE(String, buy_data, ZH_WORDS_GETTER("js.buy.data"), false);

};




#include OATPP_CODEGEN_END(DTO)

#endif // !_PURCHASEORDERJDTO_H_