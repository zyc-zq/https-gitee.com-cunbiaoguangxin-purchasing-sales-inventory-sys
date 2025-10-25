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
#include "SystemController.h"

#include "./SystemController.h"

SystemJsonVO::Wrapper SystemController::executeQueryAll() {
	SystemService systemService;
	auto responseVO = SystemJsonVO::createShared();
	auto result = systemService.listAll();
	responseVO->success(result);
	return responseVO;
}
BooleanJsonVO::Wrapper SystemController::executeModifyAll(const Vector<SystemDTO::Wrapper>& dto) {
	SystemService systemService;
	auto responseVO = BooleanJsonVO::createShared();
	// 检查参数是否为空
	if (dto->empty()) {
		responseVO->init(nullptr, RS_PARAMS_INVALID);
		return responseVO;
	}
	if (systemService.updateById(dto)) {
		responseVO->success(oatpp::Boolean(true));
	}
	else {
		responseVO->fail(oatpp::Boolean(false));
	}
	return responseVO;
}