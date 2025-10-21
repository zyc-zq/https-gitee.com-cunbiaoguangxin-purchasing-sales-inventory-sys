#ifndef GOODSDTO_H
#define GOODSDTO_H
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)
class GoodsListDTO : public oatpp::DTO
{
	DTO_INIT(GoodsListDTO, DTO);
	//商品名称  
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.field.name"));
	//商品编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.field.number"));
	//商品型号
	API_DTO_FIELD_DEFAULT(String, spec, ZH_WORDS_GETTER("goods.field.spec"));
	//商品类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.field.category"));
	//商品品牌
	API_DTO_FIELD_DEFAULT(String, brand, ZH_WORDS_GETTER("goods.field.brand"));
	//商品单位
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("goods.field.unit"));
	//商品条码
	API_DTO_FIELD_DEFAULT(String, code, ZH_WORDS_GETTER("goods.field.code"));
	//商品类型
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("goods.field.type"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("goods.field.data"));
};
//分页查询
class GoodsListPageDTO : public PageDTO<GoodsListDTO::Wrapper>
{
	DTO_INIT(GoodsListPageDTO, PageDTO<GoodsListDTO::Wrapper>);
	
};
//新增
class GoodsAddDTO : public oatpp::DTO
{
	DTO_INIT(GoodsAddDTO, DTO);
	//商品名称  
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.field.name"));
	//商品编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.field.number"));
	//商品型号
	API_DTO_FIELD_DEFAULT(String, spec, ZH_WORDS_GETTER("goods.field.spec"));
	//商品类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.field.category"));
	//商品品牌
	API_DTO_FIELD_DEFAULT(String, brand, ZH_WORDS_GETTER("goods.field.brand"));
	//商品单位
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("goods.field.unit"));
	//商品条码
	API_DTO_FIELD_DEFAULT(String, code, ZH_WORDS_GETTER("goods.field.code"));
	//商品类型
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("goods.field.type"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("goods.field.data"));
};
//详情
class GoodsDetailDTO :public GoodsAddDTO
{
	DTO_INIT(GoodsDetailDTO, GoodsAddDTO);
	//商品ID
	API_DTO_FIELD_DEFAULT(Int32, id, ZH_WORDS_GETTER("goods.field.id"));

};
#include OATPP_CODEGEN_END(DTO)
#endif