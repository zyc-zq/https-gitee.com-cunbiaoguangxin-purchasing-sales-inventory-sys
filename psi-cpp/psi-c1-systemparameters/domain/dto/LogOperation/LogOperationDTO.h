
#ifndef _LOGOPERATION_DTO_
#define _LOGOPERATION_DTO_

#include"../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)
class LogOperationAddDTO :public oatpp::DTO
{
	DTO_INIT(LogOperationAddDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("log.field.user"));
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("log.field.time"));
	API_DTO_FIELD_DEFAULT(String, info, ZH_WORDS_GETTER("log.field.info"));
};

class LogOperationDTO :public LogOperationAddDTO
{
	DTO_INIT(LogOperationDTO, LogOperationAddDTO);
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("log.field.id"));
};

class LogOperationPageDTO :public PageDTO<LogOperationDTO::Wrapper>
{
	DTO_INIT(LogOperationPageDTO, PageDTO<LogOperationDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_LOGOPERATION_DTO_


