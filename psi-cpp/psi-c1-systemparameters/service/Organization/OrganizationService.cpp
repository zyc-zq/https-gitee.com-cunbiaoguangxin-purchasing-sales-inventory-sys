/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/07/19 16:19:31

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
#include "id/UuidFacade.h"
#include "dao/Organization/OrganizationDAO.h"
#include "NacosClient.h"
std::string OrganizationService::saveOrganization(const OrganizationAddDTO::Wrapper& dto)
{
	UuidFacade uf;
	auto id = uf.genUuid();

	OrganizationDO odo;
	odo.setId(id);
	ZO_STAR_DOMAIN_DTO_TO_DO(odo, dto, Pid, pid, Name, name, Sort, sort, Data,remark);
	OrganizationDAO od;
	if (od.insert(odo)) return id;
	return "";
}
bool OrganizationService::updataOrganization(const OrganizationDetailDTO::Wrapper& dto)
{
	OrganizationDO data;
	// Set id field - id is a direct String property
	data.setId(*dto->id);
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
