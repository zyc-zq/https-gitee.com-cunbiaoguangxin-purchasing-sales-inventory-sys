#ifndef _WAREHOUSECONTROLLER_H_
#define _WAREHOUSECONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/WarehouseQuery/WarehouseQuery.h"
#include "domain/dto/WarehouseDTO/WarehouseDTO.h"
#include "domain/vo/WarehouseVO/WarehouseVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("ware.tag")

class WarehouseController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(WarehouseController);
public:


	// 获取仓库详细信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.query-detail.summary"),
		queryWarehouseDetail,
		WarehouseDetailJsonVO::Wrapper, // 要包含所有信息，以便修改接口
		API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("ware.field.id"), "1001", true);
	);
	//获取仓库详细信息接口端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_GET,
		"/ware/detail",
		queryWarehouseDetail,
		QUERY(String, id),
		executeQueryDetail(id) 
	);
	
	// 添加仓库接口描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.add.summary"),
		addWare,
		WarehouseDetailJsonVO::Wrapper, // 新增之后需要把id一起返回，所以用detail的vo
		API_TAG
	);
	// 添加仓库接口端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_POST,
		"/ware/add",
		addWare,
		BODY_DTO(WarehouseAddDTO::Wrapper, dto),
		executeAdd(dto)
	);

	/*		修改仓库信息		*/
	// 3.1 定义修改接口描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.update.summary"), 
		update, 
		//StringJsonVO::Wrapper, 
		WarehouseDetailJsonVO::Wrapper, // 更新也需要把id一并返回
		API_TAG
	);
	// 3.2 定义修改接口处理
	API_HANDLER_ENDPOINT_AUTH(
		API_M_PUT, 
		"/ware/update", 
		update, 
		BODY_DTO(WarehouseDetailDTO::Wrapper, dto),  //需要把id以及要修改的信息都传过去
		execUpdate(dto, authObject->getPayload())
	);

	/*		删除仓库信息		*/
	// 3.1 定义删除接口描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.remove.summary"), 
		remove,
		ListJsonVO<String>::Wrapper,
		API_TAG
	);
	// 3.2 定义删除接口处理
	API_HANDLER_ENDPOINT_AUTH(
		API_M_DEL, 
		"/ware/remove",
		remove, 
		BODY_DTO(List<String>, ids),
		execRemove(ids)
	);

private: // 定义接口执行函数
	// 获取仓库详情
	WarehouseDetailJsonVO::Wrapper executeQueryDetail(const string& id);
	// 添加仓库
	WarehouseAddJsonVO::Wrapper executeAdd(const WarehouseAddDTO::Wrapper dto);

	// 3.3 演示修改数据
	WarehouseDetailJsonVO::Wrapper execUpdate(const WarehouseDetailDTO::Wrapper& dto, const PayloadDTO& payload);
	// 3.3 演示删除数据
	ListJsonVO<String>::Wrapper execRemove(List<String> ids);

};

#undef API_TAG

#include OATPP_CODEGEN_END(ApiController)

#endif