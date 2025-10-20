#ifndef GOODS_QUERY_H
#define GOODS_QUERY_H

#include "domain/query/PageQuery.h"
#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)
class GoodsQuery: public PageQuery
{
	DTO_INIT(GoodsQuery, PageQuery);
    //商品名称  
    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.query.name"));

	//商品编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.query.number"));
	//商品型号
	API_DTO_FIELD_DEFAULT(String, spec, ZH_WORDS_GETTER("goods.query.spec"));
	//商品类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.query.category"));
	
	//商品品牌
	API_DTO_FIELD_DEFAULT(String, brand, ZH_WORDS_GETTER("goods.query.brand"));
	//商品条码
	API_DTO_FIELD_DEFAULT(String, code, ZH_WORDS_GETTER("goods.query.code"));

	//商品类型
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("goods.query.type"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("goods.query.data"));


};

#include OATPP_CODEGEN_END(DTO)
#endif 
