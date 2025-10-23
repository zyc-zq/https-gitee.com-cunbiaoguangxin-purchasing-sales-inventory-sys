#pragma once

#ifndef _SELLCONTROLLER_H_
#define _SELLCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/PageQuery.h"
#include "../../Macros.h"
#include "ServerInfo.h"
#include "domain/dto/SellDTO.h"
#include "domain/query/SellQuery.h"
#include "domain/vo/SellVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("sell.tag")

class SellController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SellController);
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

	// 定义导入数据接口描述
	API_DEF_ENDPOINT_INFO_FILE_AUTH(ZH_WORDS_GETTER("sell.import.summary"), importSell, SellimportDTO::Wrapper, StringJsonVO::Wrapper, API_TAG);
	// 定义导入数据处理端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/sell", importSell, REQUEST(shared_ptr<IncomingRequest>, request), execImportSell(request));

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

	// 导入数据
	StringJsonVO::Wrapper execImportSell(const std::shared_ptr<IncomingRequest>& request);
};

#undef API_TAG

#include OATPP_CODEGEN_END(ApiController)

#endif