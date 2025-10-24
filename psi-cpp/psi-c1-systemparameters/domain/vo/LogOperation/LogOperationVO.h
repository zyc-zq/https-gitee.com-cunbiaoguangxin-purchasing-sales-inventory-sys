#ifndef _LOGOPERATION_VO
#define _LOGOPERATION_VO

#include"../../GlobalInclude.h"
#include"../../dto/LogOperation/LogOperationDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class LogOperationJsonVO : public JsonVO<LogOperationResponseDTO::Wrapper> {
	DTO_INIT(LogOperationJsonVO, JsonVO<LogOperationResponseDTO::Wrapper>);
};

class LogOperationPageJsonVO : public JsonVO<LogOperationPageDTO::Wrapper>
{
	DTO_INIT(LogOperationPageJsonVO, JsonVO<LogOperationPageDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)


#endif // !_LOGOPERATION_VO