#ifndef _SUPPLIER_CONTROLLER_H
#define _SUPPLIER_CONTROLLER_H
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
	//����������������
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
	// 新增供应商描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("text.addSupplier"), addSupplier, StringJsonVO::Wrapper, API_TAG);
	// 新增供应商端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/Supplier", addSupplier, BODY_DTO(SupplierAddDTO::Wrapper, dto), executeAddSupplier(dto));

	// 修改供应商信息描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("text.updateSuppiler"), updateSupplier, StringJsonVO::Wrapper, API_TAG);
	// 修改供应商信息端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/Supplier", updateSupplier, BODY_DTO(SupplierUpdateDTO::Wrapper, dto), executeupdateSupplier(dto));
	
	//定义查询供应商的接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Supplier.query_all.summary"), queryAllSupplier, SupplierQuery, SupplierListPageJsonVO::Wrapper, API_TAG);
	//定义查询供应商的接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/Supplier", queryAllSupplier, SupplierQuery, executeQueryAll(query));

	// �����ȡ��Ӧ����ϸ����
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Supplier.detail.list"), querySupperlierDetail,SupplierQuery, SupplierDetailJsonVO::Wrapper, API_TAG);
	// �����ȡ��Ӧ������ӿ�
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/Supplier/detail", querySupperlierDetail, QUERY(String, name), executeQueryDetail(name));

private:
	//查询所有供应商
	SupplierListPageJsonVO::Wrapper executeQueryAll(const SupplierQuery::Wrapper& query);
	//获取供应商详细信息
	SupplierDetailJsonVO::Wrapper executeQueryDetail(const oatpp::String& name);
	//���빩Ӧ��
	StringJsonVO::Wrapper executeImport(std::shared_ptr<IncomingRequest> request);
	// ������Ӧ��
	std::shared_ptr<OutgoingResponse> executeExport(const SupplierQuery::Wrapper& query);
	//ɾ����Ӧ��
	ListJsonVO<String>::Wrapper execRemove(const List<String> ids);
	// 新增供应商的实现接口
	StringJsonVO::Wrapper executeAddSupplier(const SupplierAddDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeupdateSupplier(const SupplierUpdateDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController)
#undef API_TAG

#endif // !_SUPPLIER_CONTROLLER_H