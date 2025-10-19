#pragma once

#ifndef _USERVO_H_
#define _USERVO_H_

#include "../../GlobalInclude.h"
#include "../../dto/user/UserDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class UserListPageJsonVO : public JsonVO<UserListPageDTO::Wrapper> 
{
	DTO_INIT(UserListPageJsonVO, JsonVO<UserListPageDTO::Wrapper>);
};

class UserDetailJsonVO: public JsonVO<UserDetailDTO::Wrapper>
{
	DTO_INIT(UserDetailJsonVO, JsonVO<UserDetailDTO::Wrapper>);
};

class UserPageJsonVO : public JsonVO<UserPageDTO::Wrapper>
{
	DTO_INIT(UserPageJsonVO, JsonVO<UserPageDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_USERVO_H