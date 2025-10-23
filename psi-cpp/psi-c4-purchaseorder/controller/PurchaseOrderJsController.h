#pragma once
#ifndef _PURCHASEORDERJSCONTROLLER_H_
#define _PURCHASEORDERJSCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "../domain/dto/PurchaseOrderJsDTO.h"
//#include "domain/query/sample/SampleQuery.h"
//#include "domain/dto/sample/SampleDTO.h"
//#include "domain/vo/sample/SampleVO.h"

// 0 定义API控制器使用宏
#include OATPP_CODEGEN_BEGIN(ApiController) //<- Begin Codegen

#define API_TAG ZH_WORDS_GETTER("js.tags.t1")
#define API_TAG2 ZH_WORDS_GETTER("js.tags.t2")

class PurchaseOrderJsController : public oatpp::web::server::api::ApiController
{
	//定义控制器访问入口
	API_ACCESS_DECLARE(PurchaseOrderJsController);
public://定义接口

	// 新增采购单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("js.buy.add"), addOrder, StringJsonVO::Wrapper, API_TAG);
	// 添加客户接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/addPurchaseOrder", addOrder, BODY_DTO(OrderAddDTO::Wrapper, dto), executeAddJsOrder(dto));

	// 删除采购单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("js.buy.delete"), removeOrder, ListJsonVO<String>::Wrapper, API_TAG2);
	// 删除采购单接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/removePurchaseOrder", removeOrder, BODY_DTO(List<String>, ids), execRemoveJsOrder(ids));


private://定义接口执行函数

	// 新增采购单
	StringJsonVO::Wrapper executeAddJsOrder(const OrderAddDTO::Wrapper& dto);
	// 删除采购单
	ListJsonVO<String>::Wrapper execRemoveJsOrder(const List<String> ids);
};



#undef API_TAG
#undef API_TAG2

// 0 取消API控制器使用宏
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif // _PURCHASEORDERJSCONTROLLER_H_