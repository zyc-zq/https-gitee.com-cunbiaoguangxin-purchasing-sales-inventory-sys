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
#include "domain/vo/BaseJsonVO.h"

// ��ѯ������֯
OrganizationListJsonVO::Wrapper OrganizationController::executeQueryAll()
{
	// ����һ��JsonVO����
	auto vo = OrganizationListJsonVO::createShared();
	// ������֯����
	OrganizationService ms;
	auto menu = ms.listOrganization();
	if (menu)
		vo->success(ms.listOrganization());
	else
		vo->fail({});
	// ��Ӧ���
	return vo;
}

// ��ȡ��֯��ϸ��Ϣ
OrganizationDetailJsonVO::Wrapper OrganizationController::executeQueryOne(const String& id)
{
	//����һ��JsonVO����
	auto vo = OrganizationDetailJsonVO::createShared();
	//������֯����
	OrganizationService ms;
	auto result = ms.DatailOrganization(id);
	if (result)
		vo->success(ms.DatailOrganization(id));
	else
		vo->fail({});

	return vo;
}

//��ȡ��֯�ṹ��
OrganizationTreeJsonVO::Wrapper OrganizationController::executeQueryTree()
{
	// ����һ��JsonVO����
	auto vo = OrganizationTreeJsonVO::createShared();
	// ������֯����
	OrganizationService ms;
	auto menu = ms.treeOrganization();
	if (menu)
		vo->success(ms.treeOrganization());
	else
		vo->fail({});
	// ��Ӧ���
	return vo;
}

StringJsonVO::Wrapper OrganizationController::execAdd(const OrganizationAddDTO::Wrapper& dto)
{
	
	auto jvo = StringJsonVO::createShared();
	
	if (!dto->pid || !dto->name || !dto->sort )
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	if (dto->pid->empty() || dto->name->empty() || dto->sort < 0)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	OrganizationService service;

	std::string id = service.saveOrganization(dto);
	if (id != "") {
		jvo->success(id);
	}
	else
	{
		jvo->fail("");
	}

	return jvo;
	
}
StringJsonVO::Wrapper OrganizationController::execcha(const String& id, const OrganizationDetailDTO::Wrapper& dto)
{
    
	auto jvo = StringJsonVO::createShared();

	if (id->empty())
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	// 确保dto中的id与URL路径中的id一致
	dto->id = id;

	OrganizationService service;

	if (service.updataOrganization(dto)) {
		jvo->success(id);
	}
	else
	{
		jvo->fail(id);
	}
	
	return jvo;
}
BooleanJsonVO::Wrapper OrganizationController::execdel(const String& id)
{
    auto jvo = BooleanJsonVO::createShared();
    
    if (id->empty())
    {
        jvo->init(nullptr, RS_PARAMS_INVALID);
        jvo->message = "Organization ID cannot be empty";
        return jvo;
    }
    
    OrganizationService service;
    
    try {
        int result = service.removeOrganization(id);
        if (result == 1) {
            jvo->init(true, RS_SUCCESS);
            jvo->message = "Delete successful";
        } else if (result == 2) {
            jvo->init(false, RS_FAIL);
            jvo->message = "Cannot delete because there are sub-organizations";
        } else {
            jvo->init(false, RS_FAIL);
            jvo->message = "Organization does not exist";
        }
    } catch (const std::exception& e) {
        jvo->init(false, RS_SERVER_ERROR);
        jvo->message = "Delete failed: " + std::string(e.what());
    }
    // 返回结果
    return jvo;
}




