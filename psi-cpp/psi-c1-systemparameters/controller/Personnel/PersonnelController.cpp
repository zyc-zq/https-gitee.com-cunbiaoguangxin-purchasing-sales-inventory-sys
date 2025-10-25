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
#include "PersonnelController.h"



PersonnelListPageJsonVO::Wrapper PersonnelController::executeQueryAll(const PersonnelQuery::Wrapper& query)
{
	return{};
}

PersonnelDetailJsonVO::Wrapper PersonnelController::executeQueryOne(const String& id)
{
	return {};
}



// 定义并空实现
PersonnelJsonVO::Wrapper PersonnelController::executeAddPersonnel(const PersonnelAddDTO::Wrapper& dto)
{
	return {};
}


PersonnelJsonVO::Wrapper PersonnelController::executeModPersonnel(const PersonnelEditDTO::Wrapper& dto)
{
	return {};
}


ListJsonVO<String>::Wrapper PersonnelController::execRemovePeople(const List<String>& ids)
{
	return {};
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> PersonnelController::execExportPeople(const List<String>& ids)
{
	auto response = createResponse(Status::CODE_200, "hello");
	return response;
}

StringJsonVO::Wrapper PersonnelController::execImportPeople(std::shared_ptr<IncomingRequest> request)
{
	return {};
}
