#pragma once

#ifndef _USERVO_H_
#define _USERVO_H_

#include "../../GlobalInclude.h"
#include "../../dto/user/UserDTO.h"
using namespace oatpp;
#include OATPP_CODEGEN_BEGIN(DTO)

class UserJsonVO : public StringJsonVO
{
	DTO_INIT(UserJsonVO, StringJsonVO);
	//状态码
	API_DTO_FIELD_DEFAULT(Int32, code, 1);
	//响应消息
	API_DTO_FIELD_DEFAULT(String, message, "");
	//响应数据（id）
	API_DTO_FIELD_DEFAULT(String, data, "");
};

class UserListPageJsonVO : public JsonVO<UserListPageDTO::Wrapper>
{
	DTO_INIT(UserListPageJsonVO, JsonVO<UserListPageDTO::Wrapper>);
};

class UserDetailJsonVO : public JsonVO<UserDetailDTO::Wrapper>
{
	DTO_INIT(UserDetailJsonVO, JsonVO<UserDetailDTO::Wrapper>);
};

class UserPageJsonVO : public JsonVO<UserPageDTO::Wrapper>
{
	DTO_INIT(UserPageJsonVO, JsonVO<UserPageDTO::Wrapper>);
};



//class UserAddJsonVO : public StringJsonVO
//{
//	DTO_INIT(UserAddJsonVO, StringJsonVO);
//
//};
//
//class UserModJsonVO : public UserAddJsonVO
//{
//	DTO_INIT(UserModJsonVO, UserAddJsonVO);
//};
//
//class UserDelJsonVO : public UserAddJsonVO
//{
//	DTO_INIT(UserDelJsonVO, UserAddJsonVO);
//};


#include OATPP_CODEGEN_END(DTO)
#endif // !_USERVO_H	