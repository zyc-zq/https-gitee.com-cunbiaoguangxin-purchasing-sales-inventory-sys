#pragma once

//销售单
#ifndef _SORCONTROLLER_H_
#define _SORCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/SorQuery.h"
#include "domain/vo/SalenoteDeleteApproveVo/SalenoteDeleteApproveVo.h"
#include "domain/dto/SalenoteDeleteApproveDto/SalenoteDeleteApproveDto.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class SalenoteDeleteApproveController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SalenoteDeleteApproveController);
public://定义接口
	// 批量删除销售单 - 接口描述
	ENDPOINT_INFO(batchDelete) {
		API_DEF_ADD_AUTH();
		info->summary = "Batch Delete Sales slip";
		info->addTag(API_TAG);
		info->addResponse<Object<SalenoteDeleteResultVO>>(Status::CODE_200, "application/json");
	}
	// 批量删除销售单 - 接口实现
	ENDPOINT(API_M_POST, "/api/sales-note/batch-delete", batchDelete,
		BODY_DTO(SalenoteDeleteDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
		// 调用模拟执行函数，并用 API_HANDLER_RESP_VO 包装返回
		API_HANDLER_RESP_VO(mockBatchDelete(dto));
	}

	// 批量审核销订单
	ENDPOINT_INFO(batchApprove) {
		API_DEF_ADD_AUTH();
		info->summary = "Batch audit Sales slip";
		info->addTag(API_TAG);
		info->addResponse<Object<SalenoteAuditResultVO>>(Status::CODE_200, "application/json");
	}
	ENDPOINT(API_M_POST, "/api/sales-note/batch-approve", batchApprove,
		BODY_DTO(SalenoteAuditDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_RESP_VO(mockBatchApprove(dto));
	}

	// 批量反审核销售单
	ENDPOINT_INFO(batchUnapprove) {
		API_DEF_ADD_AUTH();
		info->summary = "De-approve sales silp in batch";
		info->addTag(API_TAG);
		info->addResponse<Object<SalenoteAuditResultVO>>(Status::CODE_200, "application/json");
	}
	ENDPOINT(API_M_POST, "/api/sales-note/batch-unapprove", batchUnapprove,
		BODY_DTO(SalenoteAuditDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_RESP_VO(mockBatchUnapprove(dto));
	}

private://定义接口执行函数
	// 模拟执行函数（返回 VO）
	SalenoteDeleteResultVO::Wrapper mockBatchDelete(const SalenoteDeleteDTO::Wrapper& dto) {
		return std::make_shared<SalenoteDeleteResultVO>();
	}

	SalenoteAuditResultVO::Wrapper mockBatchApprove(const SalenoteAuditDTO::Wrapper& dto) {
		return std::make_shared<SalenoteAuditResultVO>();
	}

	SalenoteAuditResultVO::Wrapper mockBatchUnapprove(const SalenoteAuditDTO::Wrapper& dto) {
		return std::make_shared<SalenoteAuditResultVO>();
	}
};

#include OATPP_CODEGEN_END(ApiController)

#endif 