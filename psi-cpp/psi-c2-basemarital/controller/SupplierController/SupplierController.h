#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "Macros.h"
#include "../../domain/dto/SupplierDTO/SupplierDTO.h"
#include "../../domain/vo/SupplierVO/SupplierVO.h"
#include "../../domain/query/SupplierQuery/SupplierQuery.h"




#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("sup.tag")

class SupplierController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(SupplierController);
public:
	// ���빩Ӧ�̽ӿ�����
	API_DEF_ENDPOINT_INFO_FILE_AUTH(ZH_WORDS_GETTER("sup.import.summary"), imSup, oatpp::Vector<SupplierDTO::Wrapper>, StringJsonVO::Wrapper, API_TAG);
	// ���빩Ӧ�̽ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/sup/import", imSup, REQUEST(std::shared_ptr<IncomingRequest>, request), executeImport(request));
	// ������Ӧ����Ϣ�ӿ�����
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("sup.export.summary"), exSup, SupplierQuery, Void, API_TAG);	
	// ������Ӧ����Ϣ�ӿڶ˵�
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/sup/export", exSup, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(SupQuery, SupplierQuery, queryParams);return executeExport(SupQuery););
	// ɾ����Ӧ�̽ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("sup.delete.summary"), removeSup, ListJsonVO<String>::Wrapper, API_TAG);
	// ɾ����Ӧ�̽ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/sup", removeSup, BODY_DTO(List<String>, ids), execRemove(ids));

private:
	//���빩Ӧ��
	StringJsonVO::Wrapper executeImport(std::shared_ptr<IncomingRequest> request);
	// ������Ӧ��
	std::shared_ptr<OutgoingResponse> executeExport(const SupplierQuery::Wrapper& query);
	//ɾ����Ӧ��
	ListJsonVO<String>::Wrapper execRemove(const List<String> ids);
};

#include OATPP_CODEGEN_END(ApiController)