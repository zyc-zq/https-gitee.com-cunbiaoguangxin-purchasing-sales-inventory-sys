#pragma
#ifndef _SAMPLEVO_H_
#define _SAMPLEVO_H_

#include "../GlobalInclude.h"
#include "../dto/SampleDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class TestVO : public JsonVO<TestDTO::Wrapper> {
	DTO_INIT(TestVO, JsonVO<TestDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_SAMPLEVO_H_
