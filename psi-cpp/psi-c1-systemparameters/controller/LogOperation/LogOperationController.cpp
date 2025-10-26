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
#include "LogOperationController.h"
#include "../../service/LogOperation/LogOperationService.h"
#include "SimpleDateTimeFormat.h"

LogOperationPageJsonVO::Wrapper LogOperationController::execQueryLog(const LogOperationQuery::Wrapper& query)
{
	//定义返回对象
	auto vo = LogOperationPageJsonVO::createShared();
	//执行
	LogOperationService service;
	auto result = service.listAll(query);
	//检验
	vo->success(result);
	//响应结果
	return vo;
}

LogOperationResponseJsonVO::Wrapper LogOperationController::execAddLog(const LogOperationAddDTO::Wrapper& dto, const PayloadDTO& payload)
{
	//定义返回对象
	auto vo = LogOperationResponseJsonVO::createShared();
	//auto vo = StringJsonVO::createShared();
	//执行
	LogOperationService service;
	dto->setPayload(&payload);
	auto res = service.saveData(dto);
	//检验
	if (res->operationTime != "")
	{
		vo->success(res);
	}
	else
	{
		vo->fail(res);
	}
	//响应结果
	return vo;
}

LogOperationResultJsonVO::Wrapper LogOperationController::execClear(const PayloadDTO& payload,const std::string& confirm)
{
	//定义返回对象
	auto vo = LogOperationResultJsonVO::createShared();
	auto test = LogOperationResultDTO::createShared();
	//校验 confirm 必需参数
	if (confirm != "true") {  // 确保 confirm 为 true
		test->clearedCount = "0";
		vo->fail(test);
		return vo;
	}

	////管理员权限控制
	if (payload.getUsername() != "admin") {
		test->clearedCount = "0";
		vo->fail(test);
		return vo;
	}
	//执行
	LogOperationService service;
	auto result = service.deleteAll();
	////检验
	if (result->clearedCount!="-1")
	{
		vo->success(result);
	}
	else {
		vo->fail(result);
	}
	//响应结果
	return vo;
}
