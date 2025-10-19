#pragma
#ifndef _SAMPLECONTROLLER_H_
#define _SAMPLECONTROLLER_H_


#include "domain/vo/BaseJsonVO.h"
#include "domain/query/SampleQuery.h"
#include "domain/dto/SampleDTO.h"
#include "domain/vo/SampleVO.h"
#include OATPP_CODEGEN_BEGIN(ApiController)

class SampleController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(SampleController);

public:
	ENDPOINT_INFO(querySample) {
		API_DEF_ADD_TITLE("query_test");
		API_DEF_ADD_AUTH();
		API_DEF_ADD_QUERY_PARAMS(String,"test_param","you can enter any words to try the param func","hello",false);
	}
	ENDPOINT("GET", "/test", querySample, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(testQuery, TestQuery, queryParams);
		auto pa = testQuery->test_param;
		auto jvo = TestVO::createShared();
		auto dto = TestDTO::createShared();
		dto->result = "success";
		jvo->success(dto);
		API_HANDLER_RESP_VO(jvo);
	}
private:
};



#include OATPP_CODEGEN_END(ApiController)
#endif // !_SAMPLECONTROLLER_H_
