#ifndef _USERDTO_H_
#define _USERDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class UserPageDTO :public oatpp :: DTO
{
	DTO_INIT(UserPageDTO,DTO);
	//客户ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("user.field.id"));
	//所属架构
	API_DTO_FIELD_DEFAULT(String, frame,ZH_WORDS_GETTER("user.field.frame"));
	//用户角色
	API_DTO_FIELD_DEFAULT(String, role, ZH_WORDS_GETTER("user.field.role"));
	//用户名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("user.field.name"));
	//用户账号
	API_DTO_FIELD_DEFAULT(String, user,ZH_WORDS_GETTER("user.field.user"));
	//手机号码
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("user.field.tel"));
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("user.field.data"));
};

class UserListPageDTO : public PageDTO<UserPageDTO::Wrapper>
{
	DTO_INIT(UserListPageDTO, PageDTO<UserPageDTO::Wrapper>);
};

class UserDetailDTO :public oatpp::DTO
{
	DTO_INIT(UserDetailDTO, DTO);
	//客户ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("user.field.id"));
	//所属架构
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("user.field.frame"));
	//用户角色
	API_DTO_FIELD_DEFAULT(String, role, ZH_WORDS_GETTER("user.field.role"));
	//用户名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("user.field.name"));
	//用户账号
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("user.field.user"));
	//手机号码
	API_DTO_FIELD_DEFAULT(String, tel, ZH_WORDS_GETTER("user.field.tel"));
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_USERDTO_H
