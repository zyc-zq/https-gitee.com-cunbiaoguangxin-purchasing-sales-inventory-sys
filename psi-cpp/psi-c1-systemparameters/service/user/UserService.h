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
	UserService(){}
	bool checkUserExists(const String& user) const{
		return true;
	}
	bool checkTelExists(const String& user) const{
		return true;
	}
	bool checkFrameExists(const String& user) const{
		return true; 
	}
	bool checkIdExists(const String& id)const {
		return true;
	}
	String getUserIdByUser(const String& user) const {
		return {};
	}

};
#endif //_USERSERVICE_H_