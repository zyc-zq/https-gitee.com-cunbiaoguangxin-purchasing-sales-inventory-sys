#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"

#include "domain/query/FundsQuery/FundsQuery.h"
#include "domain/vo/FundsVO/FundsVO.h"
#include "domain/dto/FundsDTO/FundsDTO.h"


#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("funds.tag")

class FundsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(FundsController);
public:
	// 3.1 �����ѯ�ӿ�����
	ENDPOINT_INFO(queryFunds) {
		// ����ӿڱ���
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("funds.get.summary"));
		// ����Ĭ����Ȩ��������ѡ���壬��������ˣ�����ENDPOINT������Ҫ����API_HANDLER_AUTH_PARAME��
		API_DEF_ADD_AUTH();
		// ������Ӧ������ʽ
		API_DEF_ADD_RSP_JSON_WRAPPER(FundsPageJsonVO);
		// �����ǩ
		API_DEF_ADD_TAG(API_TAG);
		// �����ҳ��ѯ��������
		API_DEF_ADD_PAGE_PARAMS();
		// ����������ѯ��������
		API_DEF_ADD_QUERY_PARAMS(String, "name", ZH_WORDS_GETTER("funds.field.name"), " ", false);
		API_DEF_ADD_QUERY_PARAMS(String, "number", ZH_WORDS_GETTER("funds.field.number"), " ", false);
		API_DEF_ADD_QUERY_PARAMS(String, "data", ZH_WORDS_GETTER("funds.field.data"), " ", false);
	}
	// 3.2 �����ѯ�ӿڴ���
	ENDPOINT(API_M_GET, "/funds/get", queryFunds, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		// ������ѯ����ΪQuery����ģ��
		API_HANDLER_QUERY_PARAM(userQuery, FundsQuery, queryParams);
		// ���ִ�к�����Ӧ���
		API_HANDLER_RESP_VO(execQueryFunds(userQuery));
	}

private:
	// 3.3 ��ʾ��ҳ��ѯ����
	FundsPageJsonVO::Wrapper execQueryFunds(const FundsQuery::Wrapper& query);

};