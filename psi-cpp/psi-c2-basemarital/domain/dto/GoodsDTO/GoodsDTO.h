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


#include OATPP_CODEGEN_END(DTO)

#endif // !_FILEDTO_H_
