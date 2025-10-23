#ifndef GOODSDTO_H
#define GOODSDTO_H
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 添加文件表单数据
 */
class FileAddFormDTO : public oatpp::DTO
{
	DTO_INIT(FileAddFormDTO, DTO);
	// 文件名
	API_DTO_FIELD_DEFAULT(String, filename, ZH_WORDS_GETTER("goodsfile.field.filename"));
	// 文件类型编码
	API_DTO_FIELD_REQUIRE(String, fileType, ZH_WORDS_GETTER("goodsfile.field.ft"), true);
	// 文件存储类型编码
	API_DTO_FIELD_REQUIRE(String, saveType, ZH_WORDS_GETTER("goodsfile.field.st"), true);
	// 备注
	API_DTO_FIELD_DEFAULT(String, remark, ZH_WORDS_GETTER("goodsfile.field.remark"));
};

/**
 * 添加文件数据模型
 */
class FileAddDTO : public FileAddFormDTO
{
	DTO_INIT(FileAddDTO, FileAddFormDTO);
	// 文件数据
	API_DTO_FIELD_REQUIRE(oatpp::swagger::Binary, file, ZH_WORDS_GETTER("goodsfile.field.file"), true);
};


class GoodsListDTO : public oatpp::DTO {
	DTO_INIT(GoodsListDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("goods.field.id"));
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.field.name"));
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.field.number"));
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.field.category"));
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("goods.field.unit"));
	API_DTO_FIELD_DEFAULT(String, price, ZH_WORDS_GETTER("goods.field.price"));
	API_DTO_FIELD_DEFAULT(String, sale_price, ZH_WORDS_GETTER("goods.field.sale_price"));
	API_DTO_FIELD_DEFAULT(String, capacity, ZH_WORDS_GETTER("goods.field.capacity"));
};

class GoodsListPageDTO : public PageDTO<GoodsListDTO::Wrapper> {
	DTO_INIT(GoodsListPageDTO, PageDTO<GoodsListDTO::Wrapper>);
};

// 新增商品
class GoodsAddDTO : public oatpp::DTO {
	DTO_INIT(GoodsAddDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.field.name"));
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.field.number"));
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("goods.field.category"));
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("goods.field.unit"));
	API_DTO_FIELD_DEFAULT(String, price, ZH_WORDS_GETTER("goods.field.price"));
	API_DTO_FIELD_DEFAULT(String, sale_price, ZH_WORDS_GETTER("goods.field.sale_price"));
	API_DTO_FIELD_DEFAULT(String, capacity, ZH_WORDS_GETTER("goods.field.capacity"));
};

// 商品详情
class GoodsDetailDTO : public GoodsAddDTO {
	DTO_INIT(GoodsDetailDTO, GoodsAddDTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("goods.field.id"));
};


#include OATPP_CODEGEN_END(DTO)

#endif // !_CUSTOMERDTO_H_