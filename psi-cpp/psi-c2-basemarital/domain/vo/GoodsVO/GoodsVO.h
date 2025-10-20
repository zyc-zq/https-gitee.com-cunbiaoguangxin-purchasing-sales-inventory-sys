#ifndef GOODSVO_H
#define GOODSVO_H
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)
class GoodsListJsonVO : public oatpp::DTO
{
	DTO_INIT(GoodsListJsonVO, DTO);
	//商品名称  
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.dto.name"));
	//商品编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.dto.number"));
	//商品型号
	API_DTO_FIELD_DEFAULT(String, spec, ZH_WORDS_GETTER("goods.dto.spec"));
	//商品类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.dto.category"));
	//商品品牌
	API_DTO_FIELD_DEFAULT(String, brand, ZH_WORDS_GETTER("goods.dto.brand"));
	//商品单位
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("goods.dto.unit"));
	//商品条码
	API_DTO_FIELD_DEFAULT(String, code, ZH_WORDS_GETTER("goods.dto.code"));
	//商品类型
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("goods.dto.type"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("goods.dto.data"));
};
class GoodsListPageJsonVO : public JsonVO<GoodsListPageDTO::Wrapper>
{
	DTO_INIT(GoodsListPageJsonVO, JsonVO<GoodsListPageDTO::Wrapper>);

};

class GoodsDetailJsonVO : public JsonVO<GoodsDetailDTO::Wrapper>
{
	DTO_INIT(GoodsDetailJsonVO, JsonVO<GoodsDetailDTO::Wrapper>);
	
};
#include OATPP_CODEGEN_END(DTO)
#endif