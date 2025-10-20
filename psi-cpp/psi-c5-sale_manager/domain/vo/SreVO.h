#pragma once

//销售退货单
#ifndef _SREVO_H_
#define _SREVO_H_

#include "../GlobalInclude.h"
#include "../dto/SreDTO.h"
#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售退货单列表（条件+分页）
class SreListJsonVO : public JsonVO<Object<PageQuery>>{

	DTO_INIT(SreListJsonVO, JsonVO <Object<PageQuery>>);

	//所属组织
	API_DTO_FIELD_REQUIRE(String, frame, ZH_WORDS_GETTER("sre.field.frame"), true);
	//客户
	API_DTO_FIELD_REQUIRE(String, customer, ZH_WORDS_GETTER("sre.field.customer"), true);
	//单据时间
	API_DTO_FIELD_REQUIRE(String, time, ZH_WORDS_GETTER("sre.field.time"), true);
	//单据编号
	API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("sre.field.number"), true);
	//单据金额
	API_DTO_FIELD_REQUIRE(String, total, ZH_WORDS_GETTER("sre.field.number"), true);
	//实际金额
	API_DTO_FIELD_REQUIRE(Float64, actual, ZH_WORDS_GETTER("sre.field.actual"), true);
	//实付金额
	API_DTO_FIELD_REQUIRE(Float64, money, ZH_WORDS_GETTER("sre.field.money"), true);
	//单据费用
	API_DTO_FIELD_REQUIRE(Float64, cost, ZH_WORDS_GETTER("sre.field.cost"), true);
	//结算账户
	API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sre.field.account"));
	//关联人员
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("sre.field.people"));
	//物流信息
	API_DTO_FIELD_REQUIRE(String, logistics, ZH_WORDS_GETTER("sre.field.logitics"), false);
	//单据附件
	API_DTO_FIELD_REQUIRE(String, file, ZH_WORDS_GETTER("sre.field.file"), false);
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sre.field.data"));
	//扩展信息
	API_DTO_FIELD_REQUIRE(String, more, ZH_WORDS_GETTER("sre.field.more"), false);
	//审核状态[0:未审核|1:已审核]
	API_DTO_FIELD_REQUIRE(Int8, examine, ZH_WORDS_GETTER("sre.field.examine"), true);
	//核销状态[0:未核销|1:部分核销|2:已核销]
	API_DTO_FIELD_REQUIRE(Int8, nucleus, ZH_WORDS_GETTER("sre.field.nucleus"), true);
	//费用状态[0:未结算|1:部分解释|2:已结算|3:无需结算]
	API_DTO_FIELD_REQUIRE(Int8, cse, ZH_WORDS_GETTER("sre.field.cse"), true);
	//发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]
	API_DTO_FIELD_REQUIRE(Int8, invoice, ZH_WORDS_GETTER("sre.field.invoice"), true);
	//核对状态[0:未核对|1:已核对]
	API_DTO_FIELD_REQUIRE(Int8, check, ZH_WORDS_GETTER("sre.field.check"), true);
	//制单人
	API_DTO_FIELD_REQUIRE(String, user, ZH_WORDS_GETTER("sre.field.user"), true);
};

 // 获取单条商品信息
class SingleInfoJsonVO : public JsonVO<Object<SingleInfoDTO>> {

	DTO_INIT(SingleInfoJsonVO, JsonVO<Object<SingleInfoDTO>>);
};

// 获取指定销售退货单详情
class SreDetailJsonVO : public SreListJsonVO{
	
	DTO_INIT(SreDetailJsonVO, SreListJsonVO);

	//退货单商品信息
	API_DTO_FIELD_REQUIRE(List<Object<SingleInfoJsonVO>>, infos, ZH_WORDS_GETTER("sre.field.infos"), false);
};

//导出数据返回文件流
//导入暂时不返回vo
//其他接口可复用上面两个接口

#include OATPP_CODEGEN_END(DTO)

#endif // !_SREVO_H_