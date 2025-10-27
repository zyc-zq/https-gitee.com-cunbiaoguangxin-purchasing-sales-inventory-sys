#pragma once
#ifndef _DINGDANCONTROLLER_H_
#define _DINGDANCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/query/DingdanQuery.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/vo/DingdanVO.h"
#include "domain/dto/DingdanExamineDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("dingdan.tag")

class DingdanController : public oatpp::web::server::api::ApiController {

	// 定义控制器访问接�?
	API_ACCESS_DECLARE(DingdanController);
public: // 定义接口
	//// 定义查询所有订单接口描�?
	//API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("dingdan.query-all.summary"), queryAllDingdan, DingdanQuery, DingdanListPageJsonVO::Wrapper, API_TAG);
	//// 定义查询所有订单接口端�?
	//API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/dingdan", queryAllDingdan, DingdanQuery, executeQueryAll(query));

	//// 定义获取订单详细信息接口描述
	//API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.query-one.summary"), queryOneDingdan, DingdanDetailJsonVO::Wrapper, API_TAG,
	//	API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("dingdan.field.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
	//);
	//// 定义获取订单详细信息接口端点
	//API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/dingdan/detail", queryOneDingdan, QUERY(String, id), executeQueryOne(id));

	// 添加订单
	/*API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.add-user.summary"), addDingdan, StringJsonVO::Wrapper, API_TAG);*/
	// 修改订单接口描述
	/*API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/dingdan", addDingdan, BODY_DTO(DingdanAddDTO::Wrapper, dto), executeAddDingdan(dto));*/
	
	// 修改订单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.modify.summary"), modifyDingdan, StringJsonVO::Wrapper, API_TAG);
	// 修改订单接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/dingdan/modify", modifyDingdan, BODY_DTO(DingdanDetailDTO::Wrapper, dto), executeModifyDingdan(dto, authObject->getPayload()));
	// 审核和反审核订单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.examine.summary"), examineDingdan, StringJsonVO::Wrapper, API_TAG);
	// 审核和反审核订单接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/dingdan/examine", examineDingdan, BODY_DTO(DingdanExamineDTO::Wrapper, dto), execExamine(dto, authObject->getPayload()));
	//// 反审核订单接口描�?
	//API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.unexamine.summary"), unexamineDingdan, StringJsonVO::Wrapper, API_TAG);
	//// 反审核订单接口端�?
	//API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/dingdan/unexamine", unexamineDingdan, BODY_DTO(DingdanExamineDTO::Wrapper, dto), execUnexamine(dto));
private: // 定义接口执行函数
	// 执行查询所有订单接�?
	DingdanListPageJsonVO::Wrapper executeQueryAll(const DingdanQuery::Wrapper &query);
	// 执行查询订单详细信息接口
	DingdanDetailJsonVO::Wrapper executeQueryOne(const String& id);
	// 添加订单
	/*StringJsonVO::Wrapper executeAddDingdan(const DingdanAddDTO::Wrapper& dto);*/
	// 修改订单
	StringJsonVO::Wrapper executeModifyDingdan(const DingdanDetailDTO::Wrapper& dto, const PayloadDTO& payload);
	// 审核订单
	StringJsonVO::Wrapper execExamine(const DingdanExamineDTO::Wrapper& dto, const PayloadDTO& payload);
	//// 反审核订�?
	//StringJsonVO::Wrapper execUnexamine(const DingdanExamineDTO::Wrapper& dto);
};



#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_DINGDANCONTROLLER_H_


