#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/07/19 16:18:58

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
#ifndef _ORGANIZATIONRSERVICE_H_
#define _ORGANIZATIONRSERVICE_H_
#include "domain/query/Organization/OrganizationQuery.h"
#include "domain/dto/Organization/OrganizationDTO.h"

/**
 * 组织业务逻辑类
 */
class OrganizationService
{
private:
	// 获取文件服务器地址
	inline string getDfsServerAddrssUrl();
public:
	
	// 添加组织
	std::string saveOrganization(const OrganizationAddDTO::Wrapper& dto);
	// 修改组织
	bool updataOrganization(const OrganizationDetailDTO::Wrapper& dto);
	// 删除组织
	bool removeOrganization(const oatpp::List<oatpp::String>& ids);
};

#endif // !_ORGANIZATIONRSERVICE_H_