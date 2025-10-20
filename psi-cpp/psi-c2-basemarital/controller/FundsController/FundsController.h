#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/FundsQuery/FundsQuery.h"
#include "domain/vo/FundsVO/FundsVO.h"
#include "domain/dto/FundsDTO/FundsDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class FundsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(FundsController);
public:
	// 3.1 定义查询接口描述
	ENDPOINT_INFO(queryFunds) {
		// 定义接口标题
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("basemarital.funds.get"));
		// 定义默认授权参数（可选定义，如果定义了，下面ENDPOINT里面需要加入API_HANDLER_AUTH_PARAME）
		API_DEF_ADD_AUTH();
		// 定义响应参数格式
		API_DEF_ADD_RSP_JSON_WRAPPER(FundsPageJsonVO);
		// 定义标签
		API_DEF_ADD_TAG(API_TAG);
		// 定义分页查询参数描述
		API_DEF_ADD_PAGE_PARAMS();
		// 定义其他查询参数描述
		API_DEF_ADD_QUERY_PARAMS(String, "name", ZH_WORDS_GETTER("funds.field.name"), " ", false);
		API_DEF_ADD_QUERY_PARAMS(String, "number", ZH_WORDS_GETTER("funds.field.number"), " ", false);
		API_DEF_ADD_QUERY_PARAMS(String, "data", ZH_WORDS_GETTER("funds.field.data"), " ", false);
	}
	// 3.2 定义查询接口处理
	ENDPOINT(API_M_GET, "/psi-c2-basemarital/funds/get", queryFunds, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		// 解析查询参数为Query领域模型
		API_HANDLER_QUERY_PARAM(userQuery, FundsQuery, queryParams);
		// 呼叫执行函数响应结果
		API_HANDLER_RESP_VO(execQueryFunds(userQuery));
	}

private:
	// 3.3 演示分页查询数据
	FundsPageJsonVO::Wrapper execQueryFunds(const FundsQuery::Wrapper& query);

};