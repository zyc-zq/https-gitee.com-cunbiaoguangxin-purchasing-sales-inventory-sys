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

	//接口描述部分3个
	ENDPOINT_INFO(querySellList)
	{
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sell.get.list"));
		API_DEF_ADD_AUTH();
		API_DEF_ADD_RSP_JSON_WRAPPER(SellListJsonVO);
		API_DEF_ADD_TAG(API_TAG);
		// API_DEF_ADD_PAGE_PARAMS();

		// 查询条件参数
		API_DEF_ADD_QUERY_PARAMS(String, "name", ZH_WORDS_GETTER("goods.field.name"), "computer", false);
		API_DEF_ADD_QUERY_PARAMS(String, "number", ZH_WORDS_GETTER("sell.field.number"), "", false);
		API_DEF_ADD_QUERY_PARAMS(String, "customer", ZH_WORDS_GETTER("sell.field.customer"), "", false);
		API_DEF_ADD_QUERY_PARAMS(String, "people", ZH_WORDS_GETTER("sell.field.people"), "", false);
		API_DEF_ADD_QUERY_PARAMS(String, "begintime", ZH_WORDS_GETTER("sell.field.begintime"), "2020-01-01", false);
		API_DEF_ADD_QUERY_PARAMS(String, "endtime", ZH_WORDS_GETTER("sell.field.endtime"), "2030-01-01", false);
		API_DEF_ADD_QUERY_PARAMS(String, "user", ZH_WORDS_GETTER("sell.field.user"), "", false);
		API_DEF_ADD_QUERY_PARAMS(Int32, "examine", ZH_WORDS_GETTER("sell.field.examine"), 0, false);
		API_DEF_ADD_QUERY_PARAMS(Int32, "nucleus", ZH_WORDS_GETTER("sell.field.nucleus"), 0, false);
		API_DEF_ADD_QUERY_PARAMS(Int32, "cse", ZH_WORDS_GETTER("sell.field.cse"), 0, false);
		API_DEF_ADD_QUERY_PARAMS(Int32, "invoice", ZH_WORDS_GETTER("sell.field.invoice"), 0, false);
		API_DEF_ADD_QUERY_PARAMS(Int32, "check", ZH_WORDS_GETTER("sell.field.check"), 0, false);
		API_DEF_ADD_QUERY_PARAMS(String, "data", ZH_WORDS_GETTER("sell.field.data"), "", false);
	}

	ENDPOINT_INFO(querySellDetail)
	{
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sell.get.detail"));
		API_DEF_ADD_AUTH();
		API_DEF_ADD_RSP_JSON_WRAPPER(SellDetailJsonVO);
		API_DEF_ADD_TAG(API_TAG);
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("sell.field.listid"), "N", true);
	}

	ENDPOINT_INFO(sellAddList)
	{
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sell.post.detail"));
		API_DEF_ADD_AUTH();
		API_DEF_ADD_RSP_JSON_WRAPPER(SellAddJsonVO);
		API_DEF_ADD_TAG(API_TAG);
	}

	// 查询销售单列表
	ENDPOINT(API_M_GET, "/sell/list", querySellList, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME)
	{
		API_HANDLER_QUERY_PARAM(sellListQuery, SellListQuery, queryParams);
		API_HANDLER_RESP_VO(execSellQueryList(sellListQuery));
	}

	// 查询销售单详情
	ENDPOINT(API_M_GET, "/sell/detail", querySellDetail, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME)
	{
		API_HANDLER_QUERY_PARAM(sellDetailQuery, SellDetailQuery, queryParams);
		API_HANDLER_RESP_VO(execSellQueryDetail(sellDetailQuery));
	}

	// 新增销售单
	ENDPOINT(API_M_POST, "/sell/add", sellAddList, BODY_DTO(SellCreateDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME)
	{
		API_HANDLER_RESP_VO(execSellAddList(dto));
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

	// 导入数据
	StringJsonVO::Wrapper execImportSell(const std::shared_ptr<IncomingRequest>& request);
	SellListJsonVO::Wrapper execSellQueryList(const SellListQuery::Wrapper& query);
	SellDetailJsonVO::Wrapper execSellQueryDetail(const SellDetailQuery::Wrapper& query);
	SellAddJsonVO::Wrapper execSellAddList(const SellCreateDTO::Wrapper& dto);
};

#undef API_TAG

#include OATPP_CODEGEN_END(ApiController)

#endif