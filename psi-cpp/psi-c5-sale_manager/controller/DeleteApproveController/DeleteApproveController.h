#pragma once

//销售订单
#ifndef _SORCONTROLLER_H_
#define _SORCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/SorQuery.h"
#include "domain/vo/DeleteApproveVo/DeleteApproveVo.h"
#include "domain/dto/DeleteApproveDto/DeleteApproveDto.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class DeleteApproveController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(DeleteApproveController);
public://定义接口
	// 批量删除销售订单 - 接口描述
	ENDPOINT_INFO(batchDelete) {
		API_DEF_ADD_AUTH();
		info->summary = "Batch Delete Sales Orders";
		info->addTag(API_TAG);
		info->addResponse<Object<SorDeleteResultVO>>(Status::CODE_200, "application/json");
	}
	// 批量删除销售订单 - 接口实现
	ENDPOINT(API_M_POST, "/api/sor/batch-delete", batchDelete,
		BODY_DTO(SorDeleteDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
		// 调用模拟执行函数，并用 API_HANDLER_RESP_VO 包装返回
		API_HANDLER_RESP_VO(mockBatchDelete(dto));
	}

	// 批量审核销售订单
	ENDPOINT_INFO(batchApprove) {
		API_DEF_ADD_AUTH();
		//info->summary = "批量审核销售订单";
		//info->addTag(API_TAG);
		info->addResponse<Object<SorAuditResultVO>>(Status::CODE_200, "application/json");
	}
	ENDPOINT(API_M_POST, "/api/sor/batch-approve", batchApprove,
		BODY_DTO(SorAuditDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_RESP_VO(mockBatchApprove(dto));
	}

	// 批量反审核销售订单
	ENDPOINT_INFO(batchUnapprove) {
		API_DEF_ADD_AUTH();
		//info->summary = "批量反审核销售订单";
		//info->addTag(API_TAG);
		info->addResponse<Object<SorAuditResultVO>>(Status::CODE_200, "application/json");
	}
	ENDPOINT(API_M_POST, "/api/sor/batch-unapprove", batchUnapprove,
		BODY_DTO(SorAuditDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_RESP_VO(mockBatchUnapprove(dto));
	}

private://定义接口执行函数
	// 模拟执行函数（返回 VO）
	SorDeleteResultVO::Wrapper mockBatchDelete(const SorDeleteDTO::Wrapper& dto) {
		return std::make_shared<SorDeleteResultVO>();
	}

	SorAuditResultVO::Wrapper mockBatchApprove(const SorAuditDTO::Wrapper& dto) {
		return std::make_shared<SorAuditResultVO>();
	}

	SorAuditResultVO::Wrapper mockBatchUnapprove(const SorAuditDTO::Wrapper& dto) {
		return std::make_shared<SorAuditResultVO>();
	}
};

#include OATPP_CODEGEN_END(ApiController)

#endif