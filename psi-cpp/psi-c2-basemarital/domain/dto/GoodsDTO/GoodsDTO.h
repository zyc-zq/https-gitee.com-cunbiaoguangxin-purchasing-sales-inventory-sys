#pragma once

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class GoodsListDTO : public oatpp::DTO {
	DTO_INIT(GoodsListDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("goods.fieald.id"));
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.fieald.name"));
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.fieald.number"));
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.fieald.category"));
};

class GoodsListPageDTO : public PageDTO<GoodsListDTO::Wrapper> {
	DTO_INIT(GoodsListPageDTO, PageDTO<GoodsListDTO::Wrapper>);
};

// 新增客户
class GoodsAddDTO : public oatpp::DTO {
	DTO_INIT(GoodsAddDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.fieald.name"));
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.fieald.number"));
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.fieald.category"));
};

// 客户详情
class GoodsDetailDTO : public GoodsAddDTO {
	DTO_INIT(GoodsDetailDTO, GoodsAddDTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("goods.fieald.id"));
};


#include OATPP_CODEGEN_END(DTO)
