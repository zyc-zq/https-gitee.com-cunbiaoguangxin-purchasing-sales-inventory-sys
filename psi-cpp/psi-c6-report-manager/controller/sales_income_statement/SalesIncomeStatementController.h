#pragma once
#ifndef _SALESINCOMESTATEMENT_CONTROLLER_
#define _SALESINCOMESTATEMENT_CONTROLLER_
#include"ApiHelper.h"
#include"domain/vo/BaseJsonVO.h"
#include"domain/query/sales_income_statement/SalesIncomeStatementQuery.h"
#include"domain/dto/sales_income_statement/SalesIncomeStatementDTO.h"
#include"domain/vo/sales_income_statement/SalesIncomeStatementVO.h"
#include OATPP_CODEGEN_BEGIN(ApiController)
#define API_TAG ZH_WORDS_GETTER("sales_income_statement.tags.t1")
#define API_TAG2 ZH_WORDS_GETTER("sales_income_statement.tags.t2")
class SalesIncomeStatementController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(SalesIncomeStatementController);
public:
	ENDPOINT_INFO(querySalesIncomeStatement)
	{
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sales_income_statement.get.summary"));
		API_DEF_ADD_AUTH();
		API_DEF_ADD_RSP_JSON_WRAPPER(SalesIncomeStatementPageVO);
		API_DEF_ADD_TAG(API_TAG);
		API_DEF_ADD_PAGE_PARAMS();
	}
	ENDPOINT(API_M_GET, "/sales_income_statement", querySalesIncomeStatement, QUERIES(QueryParams, queryparams), API_HANDLER_AUTH_PARAME)
	{
		API_HANDLER_QUERY_PARAM(sdrQuery, SalesIncomeStatementQuery, queryParams);
		API_HANDLER_RESP_VO(execQuerySDR(sdrQuery));
	}
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(
		ZH_WORDS_GETTER("sales_income_statement.export.xlsx.summary"),
		exportSalesIncomeStatementXlsx,
		SalesIncomeStatementQuery,
		Void,
		API_TAG2
	);
	API_HANDLER_ENDPOINT_OPTION_AUTH(
		API_M_GET,
		"/sales_income_statement/export.xlsx",
		exportSalesIncomeStatementXlsx,
		QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(sdrQuery, SalesIncomeStatementQuery, queryParams);
	return execQuerySDRX(sdrQuery);
		)
private:
	SalesIncomeStatementPageVO::Wrapper execQuerySDR(const SalesIncomeStatementQuery::Wrapper& query);
	std::shared_ptr<OutgoingResponse> execQuerySDRX(const SalesIncomeStatementQuery::Wrapper& query);
};
#include OATPP_CODEGEN_END(ApiController)
#endif