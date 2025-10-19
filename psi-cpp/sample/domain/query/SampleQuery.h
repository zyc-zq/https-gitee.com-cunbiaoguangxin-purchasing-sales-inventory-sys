#pragma
#ifndef _SAMPLEQUERY_H_
#define _SAMPLEQUERY_H_
#include "oatpp/core/macro/codegen.hpp"
#include "oatpp/core/Types.hpp"

#include OATPP_CODEGEN_BEGIN(DTO)
class TestQuery : public oatpp::DTO
{
	// 初始化定义
	DTO_INIT(TestQuery, DTO);

	DTO_FIELD(String, test_param);
	DTO_FIELD_INFO(test_param) {
		info->description = "just for testing";
	}
};






#include OATPP_CODEGEN_END(DTO)

#endif // !_SAMPLEQUERY_H_
