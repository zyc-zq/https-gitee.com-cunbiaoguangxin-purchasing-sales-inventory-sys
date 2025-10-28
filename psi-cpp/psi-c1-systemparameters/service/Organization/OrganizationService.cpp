/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/18 19:25:14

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
#include "OrganizationService.h"
#include "tree/TreeUtil.h"
#include "../../dao/Organization/OrganizationDAO.h"
#include "TreeOrganizationMapper.h"

oatpp::List<OrganizationListDTO::Wrapper> OrganizationService::listOrganization()
{
	// 获取组织数据
	std::list<PtrOrganizationDO> listData = OrganizationDAO().selectAll();

	// 转换为树形结构
	std::list<shared_ptr<TreeNode>> res = TreeUtil::listToTree<PtrOrganizationDO>(listData, TreeOrganizationMapper());

	// 将节点存储到列表中
	auto data = oatpp::List<OrganizationListDTO::Wrapper>::createShared();
	for (auto one : res)
	{
		data->push_back(OrganizationListDTO::Wrapper(dynamic_pointer_cast<OrganizationListDTO>(one), OrganizationListDTO::Wrapper::Class::getType()));
	}
	return data;
}

OrganizationDetailDTO::Wrapper OrganizationService::DatailOrganization(const oatpp::String& id)
{
	OrganizationDAO od;
	auto data = od.selectById(id.getValue(""));

	if (!data) return nullptr;

	auto dto = OrganizationDetailDTO::createShared();
	ZO_STAR_DOMAIN_DO_TO_DTO_1(dto, data, id, Id, pid, Pid, name, Name, sort, Sort, remark, Data);

	return dto;
}

//OrganizationDetailDTO::Wrapper OrganizationService::DatailOrganization(const oatpp::String& id) {
//	OrganizationDAO od;
//	auto data = od.selectById(id.getValue(""));
//	if (!data) return nullptr;
//
//	auto dto = OrganizationDetailDTO::createShared();
//	// 映射当前组织的基本字段（id、name、pid等）
//	dto->id = data->getId();
//	dto->name = data->getName();
//	dto->pid = data->getPid();
//	dto->sort = data->getSort();
//	dto->remark = data->getData();
//
//	// 查询子组织并转换为树结构的DTO
//	auto childrenDO = od.selectChildren(); // 查询直接子组织
//	for (const auto& childDO : childrenDO) {
//		// 创建子节点DTO并设置name
//		// 直接使用OrganizationTreeDTO确保正确继承TreeNode
//		auto childDTO = OrganizationTreeDTO::createShared();
//		childDTO->name = childDO->getName();
//		auto treeNode = dynamic_pointer_cast<TreeNode>(childDTO);
//		if (treeNode) {
//			dto->addChild(treeNode);
//		}
//	}
//
//	return dto;
//}

oatpp::List<OrganizationTreeDTO::Wrapper> OrganizationService::treeOrganization()
{
	// 获取组织数据
	std::list<PtrOrganizationDO> listData = OrganizationDAO().selectAll();

	// 转换为树形结构
	std::list<shared_ptr<TreeNode>> res = TreeUtil::listToTree<PtrOrganizationDO>(listData, TreeOrganizationMapper1());

	// 将节点存储到列表中
	auto data = oatpp::List<OrganizationTreeDTO::Wrapper>::createShared();
	for (auto one : res)
	{
		data->push_back(OrganizationTreeDTO::Wrapper(dynamic_pointer_cast<OrganizationTreeDTO>(one), OrganizationTreeDTO::Wrapper::Class::getType()));
	}
	return data;
}
std::string OrganizationService::saveOrganization(const OrganizationAddDTO::Wrapper& dto)
{
	// 业务逻辑验证：检查父组织是否存在
	if (dto->pid && !dto->pid->empty()) {
		OrganizationDAO dao;
		auto parentOrg = dao.selectById(dto->pid.getValue(""));
		if (!parentOrg) {
			// 父组织不存在
			return ""; // 返回空表示验证失败
		}
	}

	// 生成唯一ID
	UuidFacade uf;
	auto id = uf.genUuid();

	// 数据传输与保存
	OrganizationDO odo;
	odo.setId(id);
	ZO_STAR_DOMAIN_DTO_TO_DO(odo, dto, Pid, pid, Name, name, Sort, sort, Data, remark);
	OrganizationDAO od;
	if (od.insertOrganization(odo)) return id;
	return "";
}
bool OrganizationService::updataOrganization(const OrganizationUpdateDTO::Wrapper& dto, const oatpp::String& id)
{
	// 字段验证
	// 验证组织名称
	if (!dto->name || dto->name->empty()) {
		return false; // 组织名称不能为空
	}
	
	// 验证排序值
	if (dto->sort && (dto->sort < 1 || dto->sort > 9999)) {
		return false; // 排序值必须在1-9999之间
	}
	
	// 业务逻辑验证：检查父组织是否存在
	if (dto->pid && !dto->pid->empty()) {
		OrganizationDAO dao;
		auto parentOrg = dao.selectById(dto->pid.getValue(""));
		if (!parentOrg) {
			// 父组织不存在
			return false; // 返回false表示验证失败
		}
	}

	OrganizationDO data;
	// Set id field from URL parameter
	data.setId(id);
	// Map other fields from DTO to DO
	ZO_STAR_DOMAIN_DTO_TO_DO(data, dto, Pid, pid, Name, name, Sort, sort, Data, remark);

	OrganizationDAO dao;
	// Call the correct method name
	return dao.updataOrganization(data) == 1;
}
int OrganizationService::removeOrganization(const oatpp::String& id)
{
	OrganizationDAO dao;
	std::string orgId = id.getValue("");
	
	// 检查组织是否存在
	PtrOrganizationDO organization = dao.selectById(orgId);
	if (!organization) {
		return 3; // 组织不存在
	}
	
	// 检查是否有子组织
	std::list<PtrOrganizationDO> allOrgs = dao.selectAll();
	for (const auto& org : allOrgs) {
		if (org->getPid() == orgId) {
			return 2; // 存在子组织
		}
	}
	
	// 执行删除操作
	int rows = dao.removeOrganization(orgId);
	if (rows > 0) {
		return 1; // 删除成功
	}
	
	return 0; // 删除失败
}

bool OrganizationService::removeOrganization(const oatpp::List<oatpp::String>& ids)
{
	// 保留原方法以保持兼容性，但在内部使用新的单ID删除逻辑
	// 注意：批量删除时，如果有任何一个组织存在子组织或不存在，整个操作将失败
	for (auto one : *ids.get()) {
		int result = removeOrganization(one);
		if (result != 1) {
			return false; // 任何一个删除失败，整个批量操作失败
		}
	}
	return true;
}