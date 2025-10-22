#pragma once
#ifndef _EXAMINE_CONTROLLER_H_
#define _EXAMINE_CONTROLLER_H_

#include "ApiHelper.h"
#include "ServerInfo.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/dto/ExamineDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("order.tag")

class ExamineController : public oatpp::web::server::api::ApiController {

	// 定义控制器访问接口
	API_ACCESS_DECLARE(ExamineController);
public: // 定义接口
	// 审核采购单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("order.examine.summary"), examineorder, StringJsonVO::Wrapper, API_TAG);
	// 审核采购单接口端点                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/order/examine", examineorder, BODY_DTO(orderExamineDTO::Wrapper, dto), execExamine(dto));
	// 反审核采购单接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("order.unexamine.summary"), unexamineorder, StringJsonVO::Wrapper, API_TAG);
	// 反审核采购单接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/order/unexamine", unexamineorder, BODY_DTO(orderExamineDTO::Wrapper, dto), execUnexamine(dto));
private: // 定义接口执行函数
	// 审核采购单
	StringJsonVO::Wrapper execExamine(const OrderExamineDTO::Wrapper& dto);
	// 反审核采购单
	StringJsonVO::Wrapper execUnexamine(const OrderExamineDTO::Wrapper& dto);
};


#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)

#endif // !_EXAMINE_CONTROLLER_H_

