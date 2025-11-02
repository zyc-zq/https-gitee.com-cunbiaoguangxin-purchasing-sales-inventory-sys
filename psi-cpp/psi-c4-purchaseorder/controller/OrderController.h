#pragma once
#ifndef _ORDERCONTROLLER_H_
#define _ORDERCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/query/OrderQuery.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/vo/OrderVO.h"
#include "domain/dto/OrderExamineDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("dingdan.tag")

class OrderController : public oatpp::web::server::api::ApiController {

	// 定义控制器访问接口
	API_ACCESS_DECLARE(OrderController);
public: // 定义接口
	// 定义查询所有订单接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("dingdan.query-all.summary"), queryAllDingdan, OrderQuery, OrderListPageJsonVO::Wrapper, API_TAG);
	// 定义查询所有订单接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/dingdan", queryAllDingdan, OrderQuery, executeQueryAll(query));

	// 定义获取订单详细信息接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.query-one.summary"), queryOneDingdan, OrderDetailJsonVO::Wrapper, API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("dingdan.field.id"), "ae65c714d48d4f34b52479f5482c0edd", true);
	);
	// 定义获取订单详细信息接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/dingdan/detail", queryOneDingdan, QUERY(String, id), executeQueryOne(id));

	// 添加订单
	/*API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.add-user.summary"), addDingdan, StringJsonVO::Wrapper, API_TAG);*/
	// 修改订单接口描述
	/*API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/dingdan", addDingdan, BODY_DTO(DingdanAddDTO::Wrapper, dto), executeAddDingdan(dto));*/

	// 修改订单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.modify.summary"), modifyDingdan, StringJsonVO::Wrapper, API_TAG);
	// 修改订单接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/dingdan/modify", modifyDingdan, BODY_DTO(OrderDetailDTO::Wrapper, dto), executeModifyDingdan(dto));
	// 审核订单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.examine.summary"), examineDingdan, StringJsonVO::Wrapper, API_TAG);
	// 审核订单接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/dingdan/examine", examineDingdan, BODY_DTO(OrderExamineDTO::Wrapper, dto), execExamine(dto));
	// 反审核订单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("dingdan.unexamine.summary"), unexamineDingdan, StringJsonVO::Wrapper, API_TAG);
	// 反审核订单接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/dingdan/unexamine", unexamineDingdan, BODY_DTO(OrderExamineDTO::Wrapper, dto), execUnexamine(dto));
private: // 定义接口执行函数
	// 执行查询所有订单接口
	OrderListPageJsonVO::Wrapper executeQueryAll(const OrderQuery::Wrapper& query);
	// 执行查询订单详细信息接口
	OrderDetailJsonVO::Wrapper executeQueryOne(const String& id);
	// 添加订单
	/*StringJsonVO::Wrapper executeAddDingdan(const DingdanAddDTO::Wrapper& dto);*/
	// 修改订单
	StringJsonVO::Wrapper executeModifyDingdan(const OrderDetailDTO::Wrapper& dto);
	// 审核订单
	StringJsonVO::Wrapper execExamine(const OrderExamineDTO::Wrapper& dto);
	// 反审核订单
	StringJsonVO::Wrapper execUnexamine(const OrderExamineDTO::Wrapper& dto);
};



#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_DINGDANCONTROLLER_H_


