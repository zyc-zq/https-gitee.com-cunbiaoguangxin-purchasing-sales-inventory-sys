#ifndef _CUSTOMERDTO_H  
#define _CUSTOMERDTO_H  

#include "../../GlobalInclude.h"  
#include "oatpp/web/protocol/http/Http.hpp"  
#include "oatpp/core/macro/codegen.hpp"  
#include "oatpp/core/Types.hpp"  

#include OATPP_CODEGEN_BEGIN(DTO)  

/**
* 客户DTO - 用于接口数据传输
*/
class CustomerDTO : public oatpp::DTO
{
	DTO_INIT(CustomerDTO, DTO);
	//自增序号(可选)
	API_DTO_FIELD_DEFAULT(oatpp::Int32, id, ZH_WORDS_GETTER("Customer.field.id"));
	// 客户编号  
	API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("Customer.field.number"), true);
	// 客户名称  
	API_DTO_FIELD_REQUIRE(String, name, ZH_WORDS_GETTER("Customer.field.name"), true);
	// 所属组织  
	API_DTO_FIELD_REQUIRE(oatpp::Int32, frame, ZH_WORDS_GETTER("Customer.field.frame"), true);
	// 所属用户群  
	API_DTO_FIELD_REQUIRE(oatpp::Int32, user, ZH_WORDS_GETTER("Customer.field.user"), true);
	// 客户类别
	API_DTO_FIELD_REQUIRE(String, category, ZH_WORDS_GETTER("Customer.field.category"), true);
	// 客户等级  
	API_DTO_FIELD_REQUIRE(String, grade, ZH_WORDS_GETTER("Customer.field.grade"), true);
	// 开户银行（可选）  
	API_DTO_FIELD_DEFAULT(String, bank, ZH_WORDS_GETTER("Customer.field.bank"));
	// 银行账号（可选）  
	API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("Customer.field.account"));
	// 纳税号码（可选）  
	API_DTO_FIELD_DEFAULT(String, tax, ZH_WORDS_GETTER("Customer.field.tax"));
	// 备注信息（可选）  
	API_DTO_FIELD_DEFAULT(String, data_, ZH_WORDS_GETTER("Customer.field.data"));
	// 联系资料（可选，JSON格式字符串）  
	API_DTO_FIELD_DEFAULT(String, contacts, ZH_WORDS_GETTER("Customer.field.contacts"));


};

/**
* 客户新增响应DTO
*/
class CustomerAddResponseDTO : public oatpp::DTO
{
	DTO_INIT(CustomerAddResponseDTO, DTO);

	DTO_FIELD(Int32, Id);
	DTO_FIELD_INFO(Id) {
		info->description = ZH_WORDS_GETTER("Customer.field.id");
		info->required = true;
	}

	//// 是否成功  
	//DTO_FIELD(Boolean, success);  
	//// 消息  
	//DTO_FIELD(String, message);  
};

/**
* 客户修改响应DTO
*/
class CustomerUpdateResponseDTO : public oatpp::DTO
{
	DTO_INIT(CustomerUpdateResponseDTO, DTO);

	//// 是否成功  
	//DTO_FIELD(Boolean, success);  
	//// 消息  
	//DTO_FIELD(String, message);  
};

#include OATPP_CODEGEN_END(DTO)  

#endif // !_CUSTOMERDTO_H
