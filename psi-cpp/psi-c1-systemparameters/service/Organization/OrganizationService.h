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
* ��֯ҵ���߼�
*/
class OrganizationService
{
public:
    //��ȡ��֯�б�
    oatpp::List<OrganizationListDTO::Wrapper> listOrganization();
    //��ȡ��֯����
    OrganizationDetailDTO::Wrapper DatailOrganization(const oatpp::String &id);
    //��ȡ��֯�ṹ��
    oatpp::List<OrganizationTreeDTO::Wrapper> treeOrganization();
    // ������֯
    std::string saveOrganization(const OrganizationAddDTO::Wrapper& dto);
    // 修改组织
    bool updataOrganization(const OrganizationUpdateDTO::Wrapper& dto, const oatpp::String& id);
    // ɾ����֯ - 返回值：1-删除成功，2-存在子组织，3-组织不存在，0-删除失败
    int removeOrganization(const oatpp::String& id);
    
    // 批量删除组织（保留原方法以保持兼容性）
    bool removeOrganization(const oatpp::List<oatpp::String>& ids);
};



#endif // !_ORGANIZATIONSERVICE_H_
