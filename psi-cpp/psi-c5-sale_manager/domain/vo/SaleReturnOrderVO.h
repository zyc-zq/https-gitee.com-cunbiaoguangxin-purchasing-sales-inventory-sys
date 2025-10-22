#pragma once

//销售退货单
#ifndef _SALERETURNORDERVO_H_
#define _SALERETURNORDERVO_H_

#include "../GlobalInclude.h"
#include "../dto/SaleReturnOrderDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售退货单列表（条件+分页）
class SreListJsonVO : public JsonVO<Object<SreListDTO>> {

	DTO_INIT(SreListJsonVO, JsonVO <Object<SreListDTO>>);
};

// 获取单条商品信息
class SingleInfoJsonVO : public JsonVO<Object<SingleInfoDTO>> {

	DTO_INIT(SingleInfoJsonVO, JsonVO<Object<SingleInfoDTO>>);
};

// 获取指定销售退货单详情
class SreDetailJsonVO : public SreListJsonVO {

	DTO_INIT(SreDetailJsonVO, SreListJsonVO);

	//退货单商品信息
	API_DTO_FIELD_REQUIRE(List<Object<SingleInfoJsonVO>>, infos, ZH_WORDS_GETTER("sre.field.infos"), false);
};

// 获取指定销售退货单详情
class SreAddJsonVO : public StringJsonVO {

	DTO_INIT(SreAddJsonVO, StringJsonVO);

	//退货单id
	API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sre.field.listid"), false);
};
//导出数据返回文件流
//导入暂时不返回vo
//其他接口可复用上面两个接口

#include OATPP_CODEGEN_END(DTO)

#endif // !_SREVO_H_