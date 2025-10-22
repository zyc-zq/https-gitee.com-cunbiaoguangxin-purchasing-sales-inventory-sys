#pragma once

#ifndef _USERVO_H_
#define _USERVO_H_

#include "../../GlobalInclude.h"
#include "../../dto/user/UserDTO.h"
using namespace oatpp;
#include OATPP_CODEGEN_BEGIN(DTO)


class UserListPageJsonVO : public JsonVO<UserListPageDTO::Wrapper>
{
	DTO_INIT(UserListPageJsonVO, JsonVO<UserListPageDTO::Wrapper>);
};

class UserJsonVO : public JsonVO<UserDTO::Wrapper>
{
	DTO_INIT(UserJsonVO, JsonVO<UserDTO::Wrapper>);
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