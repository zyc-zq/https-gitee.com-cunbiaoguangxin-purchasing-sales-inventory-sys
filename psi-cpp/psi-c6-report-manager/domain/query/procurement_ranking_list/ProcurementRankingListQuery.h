#ifndef _PROCUREMENT_RANKING_LIST_QUERY_
#define _PROCUREMENT_RANKING_LIST_QUERY_
#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"
#include "ApiHelper.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class ProcurementRankingQuery : public PageQuery
{
	DTO_INIT(ProcurementRankingQuery,PageQuery);
	
	//商品名称
	API_DTO_FIELD(String,name, ZH_WORDS_GETTER("procurement-ranking.query.name"),false,"goods");

	//商品编号
	API_DTO_FIELD(String, number, ZH_WORDS_GETTER("procurement-ranking.query.number"), false, "1");
	
	//起始时间
	API_DTO_FIELD(String, startTime, ZH_WORDS_GETTER("procurement-ranking.query.startTime"), false, "2025-10-20");

	//终止时间
	API_DTO_FIELD(String, endTime, ZH_WORDS_GETTER("procurement-ranking.query.endTime"), false, "2025-10-21");

};

#include OATPP_CODEGEN_END(DTO)
#endif