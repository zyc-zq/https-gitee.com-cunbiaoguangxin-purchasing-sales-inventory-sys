#pragma
#ifndef _SAMPLEDTO_H_
#define _SAMPLEDTO_H_
#include "../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class TestDTO : public oatpp::DTO
{
	DTO_INIT(TestDTO, DTO);
	
	DTO_FIELD(String, result);
	DTO_FIELD_INFO(result) {
		info->description = "test result";
	}


};


#include OATPP_CODEGEN_END(DTO)
#endif // !_SAMPLEDTO_H_
