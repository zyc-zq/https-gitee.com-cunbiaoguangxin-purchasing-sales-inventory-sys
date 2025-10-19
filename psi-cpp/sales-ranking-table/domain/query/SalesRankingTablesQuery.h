#ifndef _SalesRankingTablesQuery_H_
#define _SalesRankingTablesQuery_H_
#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class SalesRankingTablesQuery :public PageQuery {
	DTO_INIT(SampleQuery, PageQuery);
	//商品名字
	DTO_FIELD(String,name);
	DTO_FIELD_INFO(name) {
		//info->description = ZH_WORDS_GETTER("sales_ranking_table.field.name");
	}

	//商品编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		//info->description = ZH_WORDS_GETTER("sales_ranking_table.field.number");
	}
	//开始时间(时间格式YYYY-MM-DD)
	DTO_FIELD(String, startTime);
	DTO_FIELD_INFO(startTime) {
		//info->description = ZH_WORDS_GETTER("sales_ranking_table.field.startTime");
	}
	//截至时间(格式同上)
	DTO_FIELD(String, endTime);
	DTO_FIELD_INFO(endTime) {
		//info->description = ZH_WORDS_GETTER("sales_ranking_table.field.endTime");
	}
};


#include OATPP_CODEGEN_END(DTO)
#endif // !_SalesRankingTablesQuery_H_
