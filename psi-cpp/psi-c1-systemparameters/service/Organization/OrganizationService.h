#pragma once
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
#ifndef _ORGANIZATIONSERVICE_H_
#define _ORGANIZATIONSERVICE_H_

#include "../../dao/Organization/OrganizationDAO.h"
#include "../../domain/dto/Organization/OrganizationDTO.h"

/*
* 组织业务逻辑
*/
class OrganizationService
{
public:
    //获取组织列表
    oatpp::List<OrganizationListDTO::Wrapper> listOrganization();
    //获取组织详情
    OrganizationDetailDTO::Wrapper DatailOrganization(const oatpp::String &id);
    //获取组织结构树
    oatpp::List<OrganizationTreeDTO::Wrapper> treeOrganization();
    // 添加组织
    std::string saveOrganization(const OrganizationAddDTO::Wrapper& dto);
    // 修改组织
    bool updataOrganization(const OrganizationDetailDTO::Wrapper& dto);
    // 删除组织
    bool removeOrganization(const oatpp::List<oatpp::String>& ids);
};



#endif // !_ORGANIZATIONSERVICE_H_
