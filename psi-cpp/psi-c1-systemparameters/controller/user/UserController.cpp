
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
        (vo)->message = (err_msg); \
        (vo)->data = ""; \
    } while(0)
//初始化成功响应
#define INIT_VO_SUCCESS(vo) \
    do { \
        (vo)->code = 10000; \
        (vo)->message = "operation success"; \
        (vo)->data = ""; \
    } while(0)
//检查手机号码格式--长度是否为11？第一位是否是1？是否全是数字？
#define CHECK_TEL_FORM(s_tel) \
    do { \
        std::string tel((s_tel)->c_str(), (s_tel)->size()); \
		if(tel.size()!=11){\
			SET_VO_FAIL(uvo, 9999, "tel form wrong"); \
            return uvo; \
		}\
        if (tel[0] != '1') { \
            SET_VO_FAIL(uvo, 9999, "手机号码格式错误"); \
            SET_VO_FAIL(uvo, 9999, "tel form wrong"); \
            return uvo; \
        }\
        for (int i = 1; i < tel.size(); i++) { \
            if (tel[i] < '0' || tel[i] > '9') { \
                SET_VO_FAIL(uvo, 9999, "手机号码格式错误"); \
                SET_VO_FAIL(uvo, 9999, "tel form wrong"); \
                return uvo; \
            } \
        } \
    } while(0)
//检查id是否为空？是否为32位？是否存在该id用户？
//#define CHECK_ID_FORM(id) \
//do{\
//	if (id == nullptr || id->empty()) {\
//		SET_VO_FAIL(uvo, 9999, "ID不能为空");\
//		return uvo;\
//	}\
//	if (id->size() != 32) {\
//		SET_VO_FAIL(uvo, 9999, "ID格式错误");\
//		return uvo;\
//	}\
//	if (!us.checkIdExists(id)) {\
//		SET_VO_FAIL(uvo, 9999, "用户不存在");\
//		return uvo;\
//	}\
//}while(0)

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
		CHECK_FIELD_NOT_EMPTY(name, "name empty");
		CHECK_FIELD_MAX_LENGTH(name, 32, "name too long");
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
		CHECK_FIELD_NOT_EMPTY(user, "user empty");
		CHECK_FIELD_MAX_LENGTH(user, 32, "user too long");
		CHECK_VALUE_EXISTS(us.checkUserExists, user, "user exists");
	}
	//检查手机号码存在性、唯一性和长度合法性
	{
		/*if (dto->tel == nullptr || dto->tel->empty()) {
			SET_VO_FAIL(uvo, 9999, "手机号码不能为空");
			SET_VO_FAIL(uvo, 9999, "tel empty");
			return uvo;
		}*/
		CHECK_FIELD_NOT_EMPTY(tel, "tel empty");
		CHECK_TEL_FORM(dto->tel);
		CHECK_VALUE_EXISTS(us.checkTelExists, tel, "tel exists");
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
		CHECK_FIELD_NOT_EMPTY(frame, "frame empty");
		CHECK_FIELD_MAX_LENGTH(frame, 32, "frame too long");
		CHECK_VALUE_NOT_EXISTS(us.checkFrameExists, frame, "frame not found");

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
		CHECK_FIELD_NOT_EMPTY(role,"role empty");
		CHECK_FIELD_MAX_LENGTH(role, 32, "role too long");
		CHECK_VALUE_NOT_EXISTS(us.checkRoleExists, role, "role not found");
	}
	//检验非必填字段是否合法
//---------------------------------------------------------------------------------------//	
	//检查密码长度合法性
	{
		if (dto->pwd != nullptr && !dto->pwd->empty()) {
			//若非空，调用宏检查长度
			CHECK_FIELD_MAX_LENGTH(pwd, 20, "pwd too long");
		}
	}
	//检查备注长度合法性
	{
		if (dto->data != nullptr && !dto->data->empty()) {
			//若非空，调用宏检查长度
			CHECK_FIELD_MAX_LENGTH(data, 256, "data too long");
		}
	}
	//用户头像检查？
	//调用service层添加用户
	String id=us.addUser(dto);
	if (id == nullptr || id->empty()) {
		SET_VO_FAIL(uvo, 9999, "添加失败");
		SET_VO_FAIL(uvo, 9999, "fail adding");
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
	//{
	//	CHECK_ID_FORM(dto->id);
	//}
	//检查用户名长度合法性
	{
		if (dto->name != nullptr && !dto->name->empty()) {
			CHECK_FIELD_MAX_LENGTH(name, 32, "name too long");
		}
		else {
			dto->name = String("");
		}
	}
	//检查账号唯一性和长度合法性
	{
		if (dto->user != nullptr && !dto->user->empty()) {
			CHECK_FIELD_MAX_LENGTH(user, 32, "user too long");
			CHECK_VALUE_EXISTS(us.checkIdExists, user, "user exists");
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
			CHECK_VALUE_EXISTS(us.checkTelExists, tel, "tel exists");
		}
		else {
			dto->tel = String("");
		}
		
	}
	//检查组织存在性和长度合法性
	{
		if (dto->frame != nullptr && !dto->frame->empty()) {
			CHECK_FIELD_MAX_LENGTH(frame, 32, "frame too long");
			CHECK_VALUE_NOT_EXISTS(us.checkFrameExists, frame, "frame not found");
		}else {
			dto->frame = String("");
		}
	}
	//检查角色存在性和长度合法性
	{
		if (dto->role != nullptr && !dto->role->empty()) {
			CHECK_FIELD_MAX_LENGTH(role, 32, "role too long");
			CHECK_VALUE_NOT_EXISTS(us.checkRoleExists, role, "role not found");
		}
		else {
			dto->role = String("");
		}
	}
	//检查密码长度合法性
	{
		if (dto->pwd != nullptr && !dto->pwd->empty()) {
			CHECK_FIELD_MAX_LENGTH(pwd, 20, "pwd too long");
		}else {
			dto->pwd = String("");
		}
	}
	//检查备注长度合法性
	{
		if (dto->data != nullptr && !dto->data->empty()) {
			CHECK_FIELD_MAX_LENGTH(data, 256, "data too long");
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
		SET_VO_FAIL(uvo, 9999, "修改失败");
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
	//{
	//	CHECK_ID_FORM(id);
	//}
	//调用service层删除用户
	if (us.delUser(id)) {
		INIT_VO_SUCCESS(uvo);
		uvo->data = id;
	}
	else {
		SET_VO_FAIL(uvo, 9999, "删除失败");
	}
	return uvo;
}

UserPageJsonVO::Wrapper UserController::executeQueryAll(const UserQuery::Wrapper& query)
{
	UserService us;
	auto vo = UserPageJsonVO::createShared();

	// 输入检查逻辑
	// 1. 检查用户名称长度
	if (query->name != nullptr && !query->name->empty()) {
		if (query->name->size() > 32) {
			vo->code = 9999;
			vo->message = "用户名称过长（最大32个字符）";
			vo->data = {};
			return vo;
		}
	}

	// 2. 检查用户账号长度
	if (query->user != nullptr && !query->user->empty()) {
		if (query->user->size() > 32) {
			vo->code = 9999;
			vo->message = "用户账号过长（最大32个字符）";
			vo->data = {};
			return vo;
		}
	}

	// 3. 检查手机号码格式（非空时）
	if (query->tel != nullptr && !query->tel->empty()) {
		std::string tel(query->tel->c_str(), query->tel->size());
		// 检查长度是否为11位
		if (tel.size() > 11) {
			vo->code = 9999;
			vo->message = "手机号码格式错误（必须小于11位）";
			vo->data = {};
			return vo;
		}
		// 检查首位是否为1
		if (tel[0] != '1') {
			vo->code = 9999;
			vo->message = "手机号码格式错误（必须是1开头）";
			vo->data = {};
			return vo;
		}
		// 检查其余位是否为数字
		for (int i = 1; i < tel.size(); i++) {
			if (tel[i] < '0' || tel[i] > '9') {
				vo->code = 9999;
				vo->message = "手机号码格式错误（只能包含数字）";
				vo->data = {};
				return vo;
			}
		}
	}

	// 4. 检查备注信息长度
	if (query->data != nullptr && !query->data->empty()) {
		if (query->data->size() > 256) {
			vo->code = 9999;
			vo->message = "备注信息过长（最大256个字符）";
			vo->data = {};
			return vo;
		}
	}

	// 检查通过，执行查询
	auto result = us.listAll(query);
	// 关键修改：判断分页结果中是否无数据（total=0或rows为空）
	if (result == nullptr || result->total == 0) {
		vo->code = 9999;
		vo->message = "无符合要求的用户存在";
		vo->data = {};
	}
	else {
		vo->success(result);
	}
	return vo;
}

UserDetailJsonVO::Wrapper UserController::executeQueryOne(const String& id)
{
	UserService us;
	auto jvo = UserDetailJsonVO::createShared();

	// 输入检查逻辑
	// 1. 检查ID是否为空
	if (id == nullptr || id->empty()) {
		jvo->code = 9999;
		jvo->message = "ID必须输入";
		jvo->data = {};
		return jvo;
	}

	// 检查通过，执行查询
	auto data = us.getUserDetail(id);
	if (data) {
		jvo->success(data);
	}
	else {
		// 数据为null时返回"该用户不存在"
		jvo->code = 9999;
		jvo->message = "该用户不存在";
		jvo->data = {};
	}
	return jvo;
}