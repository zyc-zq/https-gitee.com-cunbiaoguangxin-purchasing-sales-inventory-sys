#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 0:27:04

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
#ifndef _SAMPLE_CONTROLLER_
#define _SAMPLE_CONTROLLER_

#include "domain/vo/BaseJsonVO.h"
#include "ApiHelper.h"
#include "../../domain/query/WarehouseQuery/WarehouseQuery.h"
#include "../../domain/dto/WarehouseDTO/WarehouseDTO.h"
#include "../../domain/vo/WarehouseVO/WarehouseVO.h"

// 0 定义API控制器使用宏
#include OATPP_CODEGEN_BEGIN(ApiController) //<- Begin Codegen

#define API_TAG ZH_WORDS_GETTER("sample.tags.t1")
#define API_TAG2 ZH_WORDS_GETTER("sample.tags.t2")

/**
 * 示例控制器，演示基础接口的使用
 */
class WarehouseController : public oatpp::web::server::api::ApiController // 1 继承控制器
{
	// 2 定义控制器访问入口
	API_ACCESS_DECLARE(WarehouseController);
	// 3 定义接口
public:
	// 3.1 定义查询仓库列表接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("ware.field.summary"), queryWarehouse, WarehouseQuery, WareListJsonVO::Wrapper, API_TAG);
	// 3.2 定义查询查询仓库列表接口处理
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/ware", queryWarehouse, WarehouseQuery, executequeryWare(query));


	
	//// 3.1 定义获取仓库名称列表接口描述
	//API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("ware.get.names.summary"), querywarename, WareNameListJsonVO::Wrapper, API_TAG);
	//// 3.2 定义获取仓库名称列表接口处理
	//API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/warename", querywarename, BODY_DTO(WareNameListDTO::Wrapper, names), executeWarename(names));

	// 3.1 定义获取仓库名称列表接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("ware.get.names.summary"), querywarename, WareNameListJsonVO::Wrapper, API_TAG);
	// 3.2 定义获取仓库名称列表接口处理
	API_HANDLER_ENDPOINT_NOPARAM_AUTH(API_M_GET, "/warename", querywarename, executeWarename());

private:
	 
	WareListPageDTO::Wrapper executequeryWare(const WarehouseQuery ::Wrapper& query);
	WareNameListDTO::Wrapper executeWarename();
	/*void executeWarename();*/
};

#undef API_TAG
#undef API_TAG2

// 0 取消API控制器使用宏
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif // _SAMPLE_CONTROLLER_