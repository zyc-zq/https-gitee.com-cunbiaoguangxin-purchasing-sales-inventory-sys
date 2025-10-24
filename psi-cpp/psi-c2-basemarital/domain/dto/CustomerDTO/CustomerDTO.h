#ifndef _CUSTOMER_DTO
#define _CUSTOMER_DTO
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 新增客户传输模型,@快乐五香蛋
 */
class CustomerAddDTO : public oatpp::DTO
{
	DTO_INIT(CustomerAddDTO, DTO);
	/// 客户名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("cus.field.name"));
	/// 客户编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("cus.field.number"));
	//所属组织
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("cus.field.frame"));
	/// 客户类别
	API_DTO_FIELD_DEFAULT(String, category, ZH_WORDS_GETTER("cus.field.category"));
	//客户等级
	API_DTO_FIELD_DEFAULT(String, grade, ZH_WORDS_GETTER("cus.field.grade"));
	//开户银行
	API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("cus.field.bank"));
	//银行账号
	API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("cus.field.account"));
	//纳税号码
	API_DTO_FIELD_DEFAULT(String, tax, ZH_WORDS_GETTER("cus.field.tax"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("cus.field.data"));
	//联系人员
	API_DTO_FIELD_DEFAULT(String, contactname, ZH_WORDS_GETTER("cus.field.contactname"));
	//联系号码
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("cus.field.tel"));
	//联系地址
	API_DTO_FIELD_DEFAULT(String, add, ZH_WORDS_GETTER("cus.field.add"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, peopledata, ZH_WORDS_GETTER("cus.field.peopledata"));
};

/**
 * 添加文件表单数据@快乐五香蛋
 */
class FileAddFormDTO : public oatpp::DTO
{
	DTO_INIT(FileAddFormDTO, DTO);
	// 文件名
	API_DTO_FIELD_DEFAULT(String, filename, ZH_WORDS_GETTER("file.field.filename"));
	// 文件类型编码
	API_DTO_FIELD_REQUIRE(String, fileType, ZH_WORDS_GETTER("file.field.ft"), true);
	// 文件存储类型编码
	API_DTO_FIELD_REQUIRE(String, saveType, ZH_WORDS_GETTER("file.field.st"), true);
	// 备注
	API_DTO_FIELD_DEFAULT(String, remark, ZH_WORDS_GETTER("file.field.remark"));
};


/**
 * 添加文件数据模型@快乐五香蛋
 */
class FileAddDTO : public FileAddFormDTO
{
	DTO_INIT(FileAddDTO, FileAddFormDTO);
	// 文件数据
	API_DTO_FIELD_REQUIRE(oatpp::swagger::Binary, file, ZH_WORDS_GETTER("file.field.file"), true);
};



#include OATPP_CODEGEN_END(DTO)
#endif // !_CUSTOMER_DTO