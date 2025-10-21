#ifndef _PROCUREMENT_RANKING_REPORT_QUERY_
#define _PROCUREMENT_RANKING_REPORT_QUERY_
#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"
#include "ApiHelper.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class ProcurementRankingQuery : public PageQuery
{
	DTO_INIT(ProcurementRankingQuery,PageQuery);
	
	//��Ʒ����
	API_DTO_FIELD(String,name, ZH_WORDS_GETTER("procurement_ranking.query.name"),false,"goods");

	//��Ʒ���
	API_DTO_FIELD(String, number, ZH_WORDS_GETTER("procurement_ranking.query.number"), false, "1");
	
	//��ʼʱ��
	API_DTO_FIELD(String, startTime, ZH_WORDS_GETTER("procurement_ranking.query.startTime"), false, "2025-10-20");

	//��ֹʱ��
	API_DTO_FIELD(String, endTime, ZH_WORDS_GETTER("procurement_ranking.query.endTime"), false, "2025-10-21");

};

#include OATPP_CODEGEN_END(DTO)
#endif