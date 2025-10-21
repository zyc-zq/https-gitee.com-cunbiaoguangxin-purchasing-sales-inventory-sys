#ifndef GOODSVO_H
#define GOODSVO_H
#include "../../GlobalInclude.h"
#include "domain/dto/GoodsDTO/GoodsDTO.h"
#include OATPP_CODEGEN_BEGIN(DTO)
class GoodsListJsonVO : public oatpp::DTO
{
	DTO_INIT(GoodsListJsonVO, DTO);
	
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