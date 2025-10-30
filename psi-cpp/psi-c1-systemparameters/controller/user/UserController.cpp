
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
#include "service/user/UserService.h"
#include "UserController.h"
#include<string>

//负责设置VO的失败状态
#define SET_VO_FAIL(vo, err_code, err_msg) \
    do { \
        (vo)->code = (err_code); \
        (vo)->message = ZH_WORDS_GETTER(err_msg); \
        (vo)->data = ""; \
    } while(0)
//初始化成功响应
#define INIT_VO_SUCCESS(vo) \
    do { \
        (vo)->code = 10000; \
        (vo)->message = ZH_WORDS_GETTER("user.success"); \
        (vo)->data = ""; \
    } while(0)
//检查手机号码格式--长度是否为11？第一位是否是1？是否全是数字？
#define CHECK_TEL_FORM(s_tel) \
    do { \
        std::string tel((s_tel)->c_str(), (s_tel)->size()); \
		if(tel.size()!=11){\
			SET_VO_FAIL(uvo, 9999, "user.tel.length_error"); \
            return uvo; \
		}\
        if (tel[0] != '1') { \
            SET_VO_FAIL(uvo, 9999, "user.tel.form_error"); \
            return uvo; \
        }\
        for (int i = 1; i < tel.size(); i++) { \
            if (tel[i] < '0' || tel[i] > '9') { \
                SET_VO_FAIL(uvo, 9999, "user.tel.form_error"); \
                return uvo; \
            } \
        } \
    } while(0)
//检查id是否为空？是否为32位？是否存在该id用户？
#define CHECK_ID_FORM(id) \
do{\
	if (id == nullptr || id->empty()) {\
		SET_VO_FAIL(uvo, 9999, "user.id.empty_error");\
		return uvo;\
	}\
	if (id->size() != 32) {\
		SET_VO_FAIL(uvo, 9999, "user.id.length_error");\
		return uvo;\
	}\
	if (!us.checkIdExists(id)) {\
		SET_VO_FAIL(uvo, 9999, "user.id.exist_error");\
		return uvo;\
	}\
}while(0)
//检查是否非空
#define CHECK_FIELD_NOT_EMPTY(field, err_msg) \
    do { \
        if ((dto)->field == nullptr || (dto)->field->empty()) { \
            SET_VO_FAIL(uvo, 9999, err_msg); \
            return uvo; \
        } \
    } while(0)
//检查长度是否超限
#define CHECK_FIELD_MAX_LENGTH(field, max_len, err_msg) \
    do { \
        if ((dto)->field != nullptr && (dto)->field->size() > (max_len)) { \
            SET_VO_FAIL(uvo, 9999, err_msg); \
            return uvo; \
        } \
    } while(0)
//检查该字段值是否已在数据库中存在
#define CHECK_VALUE_EXISTS(check_func, field, err_msg) \
    do { \
        if (check_func((dto)->field)) { \
            SET_VO_FAIL(uvo, 9999, err_msg); \
            return uvo; \
        } \
    } while(0)
//检查该字段值是否不在数据库中
#define CHECK_VALUE_NOT_EXISTS(check_func, field, err_msg) \
    do { \
        if (!check_func((dto)->field)) { \
            SET_VO_FAIL(uvo, 9999, err_msg); \
            return uvo; \
        } \
    } while(0)
UserJsonVO::Wrapper UserController::executeAddUser(const UserAddDTO::Wrapper& dto)
{
	//service实例
	UserService us;
	//创建响应并初始化
	auto uvo = UserJsonVO::createShared();
	INIT_VO_SUCCESS(uvo);
	//依次检查字段合法性
//---------------------------------------------------------------------------------------//	
	//检查用户名存在性和长度合法性
	{
		CHECK_FIELD_NOT_EMPTY(name, "user.name,empty_error");
		CHECK_FIELD_MAX_LENGTH(name, 32, "user.name.length_error");
	}
	//检查账号存在性、唯一性和长度合法性
	{
		/*if (dto->user == nullptr || dto->user->empty()) {
			SET_VO_FAIL(uvo, 9999, "账号不能为空");
			SET_VO_FAIL(uvo, 9999, "user empty");
			return uvo;
		}
		if (dto->user->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "账号长度超限");
			SET_VO_FAIL(uvo, 9999, "user too long");
			return uvo;
		}*/
		CHECK_FIELD_NOT_EMPTY(user, "user.user.empty_error");
		CHECK_FIELD_MAX_LENGTH(user, 32, "user.user.length_error");
		CHECK_VALUE_EXISTS(us.checkUserExists, user, "user.user.exist_error");
	}
	//检查手机号码存在性、唯一性和长度合法性
	{
		/*if (dto->tel == nullptr || dto->tel->empty()) {
			SET_VO_FAIL(uvo, 9999, "手机号码不能为空");
			SET_VO_FAIL(uvo, 9999, "tel empty");
			return uvo;
		}*/
		CHECK_FIELD_NOT_EMPTY(tel, "user.tel.empty_error");
		CHECK_TEL_FORM(dto->tel);
		CHECK_VALUE_EXISTS(us.checkTelExists, tel, "user.tel.exist_error");
		/*if (us.checkTelExists(dto->tel)) {
			SET_VO_FAIL(uvo, 9999, "手机号码已存在");
			SET_VO_FAIL(uvo, 9999, "tel already exists");
			return uvo;
		}*/
	}
	//检查组织存在性和长度合法性
	{
		/*if (dto->frame == nullptr || dto->frame->empty()) {
			SET_VO_FAIL(uvo, 9999, "组织不能为空");
			SET_VO_FAIL(uvo, 9999, "frame empty");
			return uvo;
		}
		if (dto->frame->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "组织名长度超限");
			SET_VO_FAIL(uvo, 9999, "frame too long");
			return uvo;
		}*/
		CHECK_FIELD_NOT_EMPTY(frame, "user.frame.empty_error");
		CHECK_FIELD_MAX_LENGTH(frame, 32, "user.frame.length_error");
		CHECK_VALUE_NOT_EXISTS(us.checkFrameExists, frame, "user.frame.exist_error");

	}
	//检查角色存在性和长度合法性
	{
		/*if (dto->frame == nullptr || dto->frame->empty()) {
			SET_VO_FAIL(uvo, 9999, "组织不能为空");
			SET_VO_FAIL(uvo, 9999, "frame empty");
			return uvo;
		}
		if (dto->frame->size() > 32) {
			SET_VO_FAIL(uvo, 9999, "组织名长度超限");
			SET_VO_FAIL(uvo, 9999, "frame too long");
			return uvo;
		}*/
		CHECK_FIELD_NOT_EMPTY(role,"user.role.empty_error");
		CHECK_FIELD_MAX_LENGTH(role, 32, "user.role.length_error");
		CHECK_VALUE_NOT_EXISTS(us.checkRoleExists, role, "user.role.exist_error");
	}
	//检验非必填字段是否合法
//---------------------------------------------------------------------------------------//	
	//检查密码长度合法性
	{
		if (dto->pwd != nullptr && !dto->pwd->empty()) {
			//若非空，调用宏检查长度
			CHECK_FIELD_MAX_LENGTH(pwd, 20, "user.pwd.length_error");
		}
	}
	//检查备注长度合法性
	{
		if (dto->data != nullptr && !dto->data->empty()) {
			//若非空，调用宏检查长度
			CHECK_FIELD_MAX_LENGTH(data, 256, "user.data.length_error");
		}
	}
	////检查拼音长度合法性
	//{
	//	if (dto->py != nullptr && !dto->py->empty()) {
	//		//若非空，调用宏检查长度
	//		CHECK_FIELD_MAX_LENGTH(data, 256, "user.py.length_error");
	//	}
	//}
	//用户头像检查？
	//调用service层添加用户
	String id=us.addUser(dto);
	if (id == nullptr || id->empty()) {
		SET_VO_FAIL(uvo, 9999, "user.fail");
		return uvo;
	}
	//二度确认成功响应
	INIT_VO_SUCCESS(uvo);
	uvo->data = id;
	return uvo;
}

UserJsonVO::Wrapper UserController::executeModUser(const UserModDTO::Wrapper& dto)
{
	//service实例
	UserService us;
	//创建响应并初始化
	auto uvo = UserJsonVO::createShared();
	INIT_VO_SUCCESS(uvo);
	//依次检查字段合法性(ID必填，其他字段只在有值时检验合法性,无值时统一设为nullptr，简化后续判断)
//---------------------------------------------------------------------------------------//	
	//检查id存在性和长度合法性
	{
		CHECK_ID_FORM(dto->id);
	}
	//检查用户名长度合法性
	{
		if (dto->name != nullptr && !dto->name->empty()) {
			CHECK_FIELD_MAX_LENGTH(name, 32, "user.name.length_error");
		}
		else {
			dto->name = String("");
		}
	}
	//检查账号唯一性和长度合法性
	{
		if (dto->user != nullptr && !dto->user->empty()) {
			CHECK_FIELD_MAX_LENGTH(user, 32, "user.user.length_error");
			CHECK_VALUE_EXISTS(us.checkUserExists, user, "user.user.exist_error");
		}
		else {
			dto->user = String("");
		}
	}
	//检查手机号码唯一性和长度合法性以及格式
	{
		if (dto->tel != nullptr && !dto->tel->empty()) {
			//检验手机号码格式（第一位是否为1？是否全是数字？长度是否为11？）
			CHECK_TEL_FORM(dto->tel);
			CHECK_VALUE_EXISTS(us.checkTelExists, tel, "user.tel.exist_error");
		}
		else {
			dto->tel = String("");
		}
		
	}
	//检查组织存在性和长度合法性
	{
		if (dto->frame != nullptr && !dto->frame->empty()) {
			CHECK_FIELD_MAX_LENGTH(frame, 32, "user.frame.length_error");
			CHECK_VALUE_NOT_EXISTS(us.checkFrameExists, frame, "user.frame.exist_error");
		}else {
			dto->frame = String("");
		}
	}
	//检查角色存在性和长度合法性
	{
		if (dto->role != nullptr && !dto->role->empty()) {
			CHECK_FIELD_MAX_LENGTH(role, 32, "user.role.length_error");
			CHECK_VALUE_NOT_EXISTS(us.checkRoleExists, role, "user.role.exist_error");
		}
		else {
			dto->role = String("");
		}
	}
	//检查密码长度合法性
	{
		if (dto->pwd != nullptr && !dto->pwd->empty()) {
			CHECK_FIELD_MAX_LENGTH(pwd, 20, "user.pwd.length_error");
		}else {
			dto->pwd = String("");
		}
	}
	//检查备注长度合法性
	{
		if (dto->data != nullptr && !dto->data->empty()) {
			CHECK_FIELD_MAX_LENGTH(data, 256, "user.data.length_error");
		}else {
			dto->data = String("");
		}
	}
	//用户头像检查？

	//调用service层修改用户
	if (us.modUser(dto)) {
		INIT_VO_SUCCESS(uvo);
		uvo->data = dto->id;
	}
	else {
		SET_VO_FAIL(uvo, 9999, "user.fail");
	}
	return uvo;
}

UserJsonVO::Wrapper UserController::executeDelUser(const String& id)
{
	//service实例
	UserService us;
	//创建响应
	auto uvo = UserJsonVO::createShared();
	INIT_VO_SUCCESS(uvo);
	//检查id存在性和长度合法性
	{
		CHECK_ID_FORM(id);
	}
	//调用service层删除用户
	if (us.delUser(id)) {
		INIT_VO_SUCCESS(uvo);
		uvo->data = id;
	}
	else {
		SET_VO_FAIL(uvo, 9999, "user.fail");
	}
	return uvo;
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

