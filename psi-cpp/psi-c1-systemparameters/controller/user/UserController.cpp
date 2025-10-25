/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/13 21:38:24

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

	  https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#include "stdafx.h"
#include "UserController.h"
#include "service/user/UserService.h"
#include "UserController.h"

UserListPageJsonVO::Wrapper UserController::executeQueryAll(const UserQuery::Wrapper& query)
UserJsonVO::Wrapper UserController::executeAddUser(const UserAddDTO::Wrapper& dto)


{
	return {};
}

UserDetailJsonVO::Wrapper UserController::executeQueryOne(const String& id)
UserJsonVO::Wrapper UserController::executeModUser(const UserModDTO::Wrapper& dto)















{
	return {};
}

UserJsonVO::Wrapper UserController::executeDelUser(const String& id)
{
	return {};
}

UserPageJsonVO::Wrapper UserController::executeQueryAll(const UserQuery::Wrapper& query)
{
	UserService us;
	auto vo = UserPageJsonVO::createShared();
	vo->success(us.listAll(query));
	return vo;
}

UserDetailJsonVO::Wrapper UserController::executeQueryOne(const String& id)
{
	UserService us;
	auto jvo = UserDetailJsonVO::createShared();
	auto data = us.getUserDetail(id);
	if (data)
		jvo->success(data);
	else
		jvo->fail({});
	return jvo;
}

