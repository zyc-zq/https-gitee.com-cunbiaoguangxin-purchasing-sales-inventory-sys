#ifndef _LOGOPERATION_QUERY
#define _LOGOPERATION_QUERY

#include"GlobalInclude.h"
#include"domain/query/PageQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class LogOperationQuery :public PageQuery
{
	DTO_INIT(LogOperationQuery, PageQuery);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER(""));
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER(""));
	API_DTO_FIELD_DEFAULT(String, begintime, ZH_WORDS_GETTER(""));
	API_DTO_FIELD_DEFAULT(String, endtime, ZH_WORDS_GETTER(""));
	API_DTO_FIELD_DEFAULT(String, operation, ZH_WORDS_GETTER(""));
};
#include OATPP_CODEGEN_END(DTO)

#endif // !_LOGOPERATION_QUERY

