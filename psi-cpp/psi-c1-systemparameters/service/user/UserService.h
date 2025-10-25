#pragma once

#ifndef _USERSERVICE_H_
#define _USERSERVICE_H_

#include "ApiHelper.h"
#include "domain/query/user/UserQuery.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/vo/user/UserVO.h"

using namespace oatpp;
class UserService 
{
public:
	UserService();
	bool checkUserExists(const String& user) const;
	bool checkTelExists(const String& user) const;
	bool checkFrameExists(const String& user) const;
	bool checkIdExists(const String& id)const;
	String getUserIdByUser(const String& user) const;
	String addUser(const UserAddDTO::Wrapper& dto)const;
};
#endif //_USERSERVICE_H_