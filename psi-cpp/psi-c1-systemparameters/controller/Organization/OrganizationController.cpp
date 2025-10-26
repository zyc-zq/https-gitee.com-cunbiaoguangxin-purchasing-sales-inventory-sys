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
#include "OrganizationController.h"
#include "../../service/Organization/OrganizationService.h"

// 查询所有组织
OrganizationListJsonVO::Wrapper OrganizationController::executeQueryAll()
{
	// 定义一个JsonVO对象
	auto vo = OrganizationListJsonVO::createShared();
	// 调用组织服务
	OrganizationService ms;
	auto menu = ms.listOrganization();
	if (menu)
		vo->success(ms.listOrganization());
	else
		vo->fail({});
	// 响应结果
	return vo;
}

// 获取组织详细信息
OrganizationDetailJsonVO::Wrapper OrganizationController::executeQueryOne(const String& id)
{
	//定义一个JsonVO对象
	auto vo = OrganizationDetailJsonVO::createShared();
	//调用组织访问
	OrganizationService ms;
	auto result = ms.DatailOrganization(id);
	if (result)
		vo->success(ms.DatailOrganization(id));
	else
		vo->fail({});

	return vo;
}

//获取组织结构树
OrganizationTreeJsonVO::Wrapper OrganizationController::executeQueryTree()
{
	// 定义一个JsonVO对象
	auto vo = OrganizationTreeJsonVO::createShared();
	// 调用组织服务
	OrganizationService ms;
	auto menu = ms.treeOrganization();
	if (menu)
		vo->success(ms.treeOrganization());
	else
		vo->fail({});
	// 响应结果
	return vo;
}

StringJsonVO::Wrapper OrganizationController::execAdd(const OrganizationAddDTO::Wrapper& dto)
{
	// 定义返回数据对象
	auto jvo = StringJsonVO::createShared();
	// 参数校验
	// 非空校验
	if (!dto->pid || !dto->name || !dto->sort )
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	// 有效值校验
	if (dto->pid->empty() || dto->name->empty() || dto->sort < 0)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	// 定义一个Service
	OrganizationService service;
	// 执行数据新增
	std::string id = service.saveOrganization(dto);
	if (id != "") {
		jvo->success(id);
	}
	else
	{
		jvo->fail("");
	}
	// 响应结果
	return jvo;
	
}
StringJsonVO::Wrapper OrganizationController::execcha(const OrganizationDetailDTO::Wrapper& dto)
{
	// 定义返回数据对象
	auto jvo = StringJsonVO::createShared();
	// 参数校验
	if (!dto->id)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	// 定义一个Service
	OrganizationService service;
	// 执行数据修改
	if (service.updataOrganization(dto)) {
		jvo->success(dto->id);
	}
	else
	{
		jvo->fail(dto->id);
	}
	// 响应结果
	return jvo;
}
ListJsonVO<oatpp::web::server::api::ApiController::String>::Wrapper OrganizationController::execdel(const List<String>& ids)
{
	// 定义返回数据对象
	auto jvo = ListJsonVO<String>::createShared();
	// 参数校验
	if (ids->empty())
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	// 定义一个Service
	OrganizationService service;
	// 执行数据删除
	if (service.removeOrganization(ids)) {
		jvo->success(ids);
	}
	else
	{
		jvo->fail(nullptr);
	}
	// 响应结果
	return jvo;
}




