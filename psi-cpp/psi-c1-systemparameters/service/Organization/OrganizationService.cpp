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

	// 将根节点存储到列表中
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
//	// 查询子组织并转换为仅含名称的DTO
//	auto childrenDO = od.selectChildren(); // 查询直接子组织
//	for (const auto& childDO : childrenDO) {
//		// 创建子节点DTO（仅含name）
//		// 直接使用OrganizationTreeDTO，确保其继承自TreeNode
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

	// 将根节点存储到列表中
	auto data = oatpp::List<OrganizationTreeDTO::Wrapper>::createShared();
	for (auto one : res)
	{
		data->push_back(OrganizationTreeDTO::Wrapper(dynamic_pointer_cast<OrganizationTreeDTO>(one), OrganizationTreeDTO::Wrapper::Class::getType()));
	}
	return data;
}
std::string OrganizationService::saveOrganization(const OrganizationAddDTO::Wrapper& dto)
{
	UuidFacade uf;
	auto id = uf.genUuid();

	OrganizationDO odo;
	odo.setId(id);
	ZO_STAR_DOMAIN_DTO_TO_DO(odo, dto, Pid, pid, Name, name, Sort, sort, Data, remark);
	OrganizationDAO od;
	if (od.insert(odo)) return id;
	return "";
}
bool OrganizationService::updataOrganization(const OrganizationDetailDTO::Wrapper& dto)
{
	OrganizationDO data;
	// Set id field - id is a direct String property
	data.setId(dto->id);
	// Map other fields from DTO to DO
	ZO_STAR_DOMAIN_DTO_TO_DO(data, dto, Pid, pid, Name, name, Sort, sort, Data, remark);

	OrganizationDAO dao;
	// Call the correct method name
	return dao.updataOrganization(data) == 1;
}
bool OrganizationService::removeOrganization(const oatpp::List<oatpp::String>& ids)
{
	OrganizationDAO dao;
	std::list<std::string> datas;
	for (auto one : *ids.get())
	{
		datas.emplace_back(one.getValue({}));
	}
	int rows = dao.deleteByIds<OrganizationDO>(datas);
	if (rows == ids->size())
	{
		return true;
	}
	return false;
}