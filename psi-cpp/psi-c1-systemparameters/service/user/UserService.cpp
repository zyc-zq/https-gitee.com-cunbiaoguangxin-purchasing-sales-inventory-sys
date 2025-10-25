#include "ApiHelper.h"
#include "domain/query/user/UserQuery.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/vo/user/UserVO.h"
#include"UserService.h"

UserService::UserService() {}
bool UserService::checkUserExists(const String& user) const {
	return true;
}
bool UserService::checkTelExists(const String& user) const {
	return true;
}
bool UserService::checkFrameExists(const String& user) const {
	return true;
}
bool UserService::checkIdExists(const String& id)const {
	return true;
}
String UserService::getUserIdByUser(const String& user) const {
	return {};
}
String UserService::addUser(const UserAddDTO::Wrapper& dto)const {
	return {};
}