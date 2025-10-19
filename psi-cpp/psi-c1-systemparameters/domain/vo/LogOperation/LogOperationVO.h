#ifndef _LOGOPERATION_VO
#define _LOGOPERATION_VO

#include"GlobalInclude.h"
#include"../../dto/LogOperation/LogOperationDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class LogOperationVO : public JsonVO<LogOperationDTO::Wrapper>
{
	DTO_INIT(LogOperationVO, JsonVO<LogOperationDTO::Wrapper>);

};

class LogOperationPageVO : public JsonVO<LogOperationPageDTO::Wrapper>
{
	DTO_INIT(LogOperationPageVO, JsonVO<LogOperationPageDTO::Wrapper>);

};

#include OATPP_CODEGEN_END(DTO)


#endif // !_LOGOPERATION_VO