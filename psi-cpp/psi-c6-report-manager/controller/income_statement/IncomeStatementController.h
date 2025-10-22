#pragma once
#ifndef _INCOMESTATEMENT_CONTROLLER_
#define _INCOMESTATEMENT_CONTROLLER_
#include"ApiHelper.h"
#include"domain/vo/BaseJsonVO.h"
#include"domain/query/income_statement/IncomeStatementQuery.h"
#include"domain/dto/income_statement/IncomeStatementDTO.h"
#include"domain/vo/income_statement/IncomeStatementVO.h"
#include OATPP_CODEGEN_BEGIN(ApiController)
#define API_TAG ZH_WORDS_GETTER("income_statement.tags.t1")
#define API_TAG2 ZH_WORDS_GETTER("income_statement.tags.t2")
class IncomeStatementController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(IncomeStatementController);
public:
	ENDPOINT_INFO(queryIncomeStatement)
	{
		API_DEF_ALL_TITLE(ZH_WORDS_GETTER("income_statement.get.summary"));
		API_DEF_ADD_AUTH();
		API_DEF_ADD_RSP_JSON_WRAPPER(IncomeStatementPageVO);
		API_DEF_ADD_TAG(API_TAG);
		API_DEF_ADD_PAGE_PARAMS();
	}
	ENDPOINT(API_M_GET, "/income_statement", queryIncomeStatement, QUERIES(QueryParams, queryparams), API_HANDLER_AUTH_PARAME)
	{
		API_HANDLER_QUERY_PARAM(sdrQuery, IncomeStatementQuery, queryParams);
		API_HANDLER_RESP_VO(execQuerySDR(sdrQuery));
	}
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(
		ZH_WORDS_GETTER("income_statement.export.xlsx.summary"),
		exportIncomeStatementXlsx,
		IncomeStatementQuery,
		Void,
		API_TAG2
	);
	API_HANDLER_ENDPOINT_OPTION_AUTH(
		API_M_GET,
		"/income_statement/export.xlsx",
		exportIncomeStatementXlsx,
		QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(sdrQuery, IncomeStatementQuery, queryParams);
	return execQuerySDRX(sdrQuery);
		)
private:
	IncomeStatementPageVO::Wrapper execQuerySDR(const IncomeStatementQuery::Wrapper& query);
	std::shared_ptr<OutgoingResponse> execQuerySDRX(const IncomeStatementQuery::Wrapper& query);
};
#include OATPP_CODEGEN_END(ApiController)
#endif