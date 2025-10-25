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

#include "../../service/user/UserService.h"

//void fail(UserJsonVO::Wrapper& uvo, const String& msg) {
//	uvo->code = 9999;
//	uvo->message = msg;
//	uvo->data = "";
//}
//自定义宏，负责设置VO的失败状态
#define SET_VO_FAIL(vo, err_code, err_msg) { \
  (vo)->code = (err_code); \
  (vo)->message = (err_msg); \
  (vo)->data = ""; \
}

UserJsonVO::Wrapper UserController::executeAddUser(const UserAddDTO::Wrapper& dto)
{
	//service实例
	UserService us;
	//创建响应
	auto uvo = UserJsonVO::createShared();
	//必填字段是否为空？
	if(dto->name->empty()||dto->user->empty()||dto->tel->empty()||dto->frame->empty()){
		SET_VO_FAIL(uvo, 9999, "必填字段为空");
		return uvo;
	}
	//必填字段非空，依次检查字段合法性
//---------------------------------------------------------------------------------------//	
	//检查用户名长度合法性
	if (dto->name->size() > 32) {
		SET_VO_FAIL(uvo, 9999, "用户名长度超限");
		return uvo;
	}
	//检查账号唯一性和长度合法性
	{
		if (dto->user->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "账号长度超限");
			return uvo;
		}
		if (us.checkUserExists(dto->user)) {
			SET_VO_FAIL(uvo, 9999, "账号已存在");
			return uvo;
		}
	}
	//检查手机号码唯一性和长度合法性
	{
		if (dto->name->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "手机号码长度超限");
			return uvo;
		}
		if (us.checkTelExists(dto->tel)) {
			SET_VO_FAIL(uvo, 9999, "手机号码已存在");
			return uvo;
		}
	}
	//检查组织存在性和长度合法性
	{
		if (dto->frame->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "组织名长度超限");
			return uvo;
		}
		if (!us.checkFrameExists(dto->tel)) {
			SET_VO_FAIL(uvo, 9999, "组织不存在");
			return uvo;
		}
	}

	//检验非必填字段是否合法
//---------------------------------------------------------------------------------------//	
	//检查密码长度合法性
	if (!dto->pwd->empty() && dto->pwd->size() > 255) {
		SET_VO_FAIL(uvo, 9999, "密码长度超限");
	}
	//检查备注长度合法性
	if (!dto->data->empty() && dto->data->size() > 256) {
		SET_VO_FAIL(uvo, 9999, "备注长度超限");
	}
	//用户头像检查？

	//若状态码为10000，则设置data为用户id
	if (uvo->code == 10000) {
		uvo->message = "操作成功";
		uvo->data = us.getUserIdByUser(dto->user);
	}
	return uvo;
	//return {};
}

UserJsonVO::Wrapper UserController::executeModUser(const UserModDTO::Wrapper& dto)
{
	//service实例
	UserService us;
	//创建响应
	auto uvo = UserJsonVO::createShared();
	//必填字段是否为空？
	if (dto->name->empty() || dto->user->empty() || dto->tel->empty() || dto->frame->empty()) {
		SET_VO_FAIL(uvo, 9999, "必填字段为空");
		return uvo;
	}
	//必填字段非空，依次检查字段合法性
//---------------------------------------------------------------------------------------//	
	//检查用户名长度合法性
	if (dto->name->size() > 32) {
		SET_VO_FAIL(uvo, 9999, "用户名长度超限");
		return uvo;
	}
	//检查账号唯一性和长度合法性
	{
		if (dto->user->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "账号长度超限");
			return uvo;
		}
		if (us.checkUserExists(dto->user)) {
			SET_VO_FAIL(uvo, 9999, "账号已存在");
			return uvo;
		}
	}
	//检查手机号码唯一性和长度合法性
	{
		if (dto->name->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "手机号码长度超限");
			return uvo;
		}
		if (us.checkTelExists(dto->tel)) {
			SET_VO_FAIL(uvo, 9999, "手机号码已存在");
			return uvo;
		}
	}
	//检查组织存在性和长度合法性
	{
		if (dto->frame->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "组织名长度超限");
			return uvo;
		}
		if (!us.checkFrameExists(dto->tel)) {
			SET_VO_FAIL(uvo, 9999, "组织不存在");
			return uvo;
		}
	}

	//检验非必填字段是否合法
//---------------------------------------------------------------------------------------//	
	//检查密码长度合法性
	if (!dto->pwd->empty() && dto->pwd->size() > 255) {
		SET_VO_FAIL(uvo, 9999, "密码长度超限");
	}
	//检查备注长度合法性
	if (!dto->data->empty() && dto->data->size() > 256) {
		SET_VO_FAIL(uvo, 9999, "备注长度超限");
	}
	//用户头像检查？
	
	//若状态码为10000，则设置data为用户id
	if (uvo->code == 10000) {
		uvo->message = "操作成功";
		uvo->data = us.getUserIdByUser(dto->user);
	}
	return uvo;
	//return {};
}

UserJsonVO::Wrapper UserController::executeDelUser(const String& id)
{
	//service实例
	UserService us;
	//创建响应
	auto uvo = UserJsonVO::createShared();

	//检查用户是否存在
	if (!us.checkIdExists(id)) {

	}
	
	return {};
}

UserPageJsonVO::Wrapper UserController::executeQueryAll(const UserQuery::Wrapper& query)
{
	return {};
}

UserDetailJsonVO::Wrapper UserController::executeQueryOne(const String& id)
{
	return {};
}

