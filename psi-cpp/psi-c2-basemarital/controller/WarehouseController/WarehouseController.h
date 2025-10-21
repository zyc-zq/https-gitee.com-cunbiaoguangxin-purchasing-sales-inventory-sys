#ifndef _WAREHOUSECONTROLLER_H_
#define _WAREHOUSECONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/WarehouseQuery/WarehouseQuery.h"
#include "domain/vo/WarehouseVO/WarehouseVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class WarehouseController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(WarehouseController);
public:

	// 获取仓库详细信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.query-detail.summary"),
		queryWarehouseDetail,
		WarehouseDetailJsonVO::Wrapper,
		API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("ware.field.id"), "1001", true);
	);
	//获取仓库详细信息接口端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_GET,
		"ware/detail",
		queryWarehouseDetail,
		QUERY(String, id),
		executeQueryDetail(id)
	);

	// 添加仓库接口描述
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.add.summary"),
		addWare,
		StringJsonVO::Wrapper,
		API_TAG
	);
	// 添加仓库接口端点
	API_HANDLER_ENDPOINT_AUTH(
		API_M_POST,
		"/ware",
		addWare,
		BODY_DTO(WarehouseAddDTO::Wrapper, dto),
		executeAdd(dto)
	);

private: // 定义接口执行函数
	// 获取仓库详情
	WarehouseDetailJsonVO::Wrapper executeQueryDetail(const string& id);
	// 添加仓库
	StringJsonVO::Wrapper executeAdd(WarehouseAddDTO::Wrapper dto);


};

#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif