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
#include "RoleController.h"
#include "../../service/Role/RoleService.h"
#include"../../domain/vo/Role/RoleVO.h"
#include "stduuid/uuid.h"
#include "ResultStatus.h"
using namespace uuids;

//增加角色
StringJsonVO::Wrapper RoleController::executeAddRole(const RoleAddDTO::Wrapper& dto, const PayloadDTO& payload)
{   
	auto jvo = StringJsonVO::createShared();

	//参数校验
	if (!dto->name || !dto->data || !dto->root || !dto->auth) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	if (dto->name->empty() || dto->data->empty() || dto->root->empty() || dto->auth->empty()) {

		jvo->setStatus(ResultStatus(u8"传入数据为空", 10001));
		return jvo;
	}

	RoleService  service;
	// 检查角色名称是否已存在
	if (service.isRoleNameExists(dto->name)) {
		jvo->setStatus(ResultStatus(u8"新增角色已存在", 10002));
		return jvo;
	}
	// 执行数据新增
	dto->setPayload(&payload);
	std::string id = service.saveData(dto);
	if (id != "") {
		jvo->success("");
	}
	else
	{
		jvo->fail("");
	}
	//响应结果
	return jvo;

}

//删除角色
ListJsonVO<DeleteResultDTO::Wrapper>::Wrapper RoleController::execRemoveRole(const List<String>& ids)
{
	// 定义返回数据对象
	auto jvo = ListJsonVO<DeleteResultDTO::Wrapper>::createShared();

	// 遍历每个ID并进行合法性验证
	for (const auto& id : *ids) {
		// 1. 检查ID是否为空
		if (id == nullptr || id->empty()) {
			jvo->setStatus(ResultStatus(u8"传入数据为空", 10001));
			return jvo;
		}
		//2. 检查ID是否是UUID格式
		if (!uuid::is_valid_uuid(*id)) {
			jvo->setStatus(ResultStatus(u8"传入ID格式不正确", 10002));
			return jvo;
		}
	}

	RoleService service;
	// 为每个删除的ID创建删除结果DTO
	for (const auto& id : *ids) {
		auto resultDTO = DeleteResultDTO::createShared();
		// 设置删除的ID
		resultDTO->deletedId = id;

		// 在删除前调用getById方法获取角色名称
		auto roleDetail = service.getById(id);
		if (roleDetail && roleDetail->name) {
			resultDTO->deletedName = roleDetail->name;
		}
		else {
			// 如果无法获取角色名称，仍使用ID作为名称
			resultDTO->deletedName = id;
		}
		// 添加到响应列表中
		jvo->addData(resultDTO);
	}


	// 执行数据删除
	if (service.removeData(ids)) {
		// 设置成功状态
		jvo->setStatus(RS_SUCCESS);
	}
	else
	{
		jvo->setStatus(ResultStatus(u8"输入的正确ID删除成功,错误ID删除失败!", 10003));
	}
	// 响应结果
	return jvo;
}

//修改角色
StringJsonVO::Wrapper RoleController::execModifyRole(const RoleListDTO::Wrapper& dto, const PayloadDTO& payload)
{
	// 定义返回数据对象
	auto jvo = StringJsonVO::createShared();
	// 参数校验
	if (!dto->id)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	RoleService service;
	// 检查角色是否已存在
	if (!service.isRoleIDExists(dto->id)) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	// 执行数据修改
	dto->setPayload(&payload);

	if (service.updateData(dto)) {
		jvo->success(dto->id);
	}
	else
	{
		jvo->fail(dto->id);
	}
	// 响应结果
	return jvo;
}
// 角色分页查询接口实现
RoleListPageJsonVO::Wrapper RoleController::executeQueryALL(const RoleQuery::Wrapper& query)
{
	auto jsonVo = RoleListPageJsonVO::createShared();

	try {
		auto roleService = std::make_shared<RoleService>();
		auto result = roleService->listByCondition(query);

		if (result) {
			jsonVo->success(result);
		}
		else {
			jsonVo->setStatus(RS_SERVER_ERROR);
		}
	}
	catch (const std::exception& /*e*/) {
		jsonVo->setStatus(RS_SERVER_ERROR);
	}

	return jsonVo;
}

// 角色详情查询接口实现
RoleDetailJsonVO::Wrapper RoleController::executeQueryDetail(const String& id)
{
	auto jsonVo = RoleDetailJsonVO::createShared();

	if (!id || id->empty()) {
		jsonVo->setStatus(RS_PARAMS_INVALID);
		return jsonVo;
	}

	try {
		auto roleService = std::make_shared<RoleService>();
		auto result = roleService->getById(id);

		if (result && result->id && !result->id->empty()) {
			jsonVo->success(result);
		}
		else {
			jsonVo->setStatus(ResultStatus("not found", 404));
		}
	}
	catch (const std::exception& /*e*/) {
		jsonVo->setStatus(RS_SERVER_ERROR);
	}

	return jsonVo;
}

// 获取角色列表
RoleNameListJsonVO::Wrapper RoleController::execGetRoleList(const RoleListQuery::Wrapper& query)
{
	auto jvo = RoleNameListJsonVO::createShared();
	
	// 参数验证
	if (!query) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	
	RoleService service;
	auto result = service.getRoleListByKeyword(query->keyword);
	
	if (result) {
		jvo->success(result);
	}
	else {
		jvo->fail(nullptr);
	}
	
	return jvo;
}

// 获取角色功能权限数据
RoleFunctionPermissionsJsonVO::Wrapper RoleController::execGetRolePermission(const String& id)
{

	return {};
}

/*
采购管理：采购订单，采购单，采购退货单
销售管理：销售订单，销售单，销售退货单
仓库管理：库存查询，批次查询，序列查询，库存盘点，调拨单，其它入库单，其他出库单
资金管理：收款单，付款单，核销单，转账单，其它收入单，其它支出单，购销费用，购销发票
报表管理：采购报表，销售报表，销售报表，仓库报表，资金报表
系统参数：基础资料，辅助资料，高级设置
*/