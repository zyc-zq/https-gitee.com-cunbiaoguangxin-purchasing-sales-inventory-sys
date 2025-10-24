#ifndef _WAREHOUSECONTROLLER_H_
#define _WAREHOUSECONTROLLER_H_

#include "ApiHelper.h"

#include "domain/vo/BaseJsonVO.h"
#include "domain/query/WarehouseQuery/WarehouseQuery.h"
#include "domain/dto/WarehouseDTO/WarehouseDTO.h"
#include "domain/vo/WarehouseVO/WarehouseVO.h"


#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("ware.tag")

class WarehouseController : public oatpp::web::server::api::ApiController
{

	API_ACCESS_DECLARE(WarehouseController);

public:
	// 3.1 �����ѯ�ֿ��б��ӿ�����
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(
		ZH_WORDS_GETTER("ware.get.summary"), 
		queryWarehouse,
		WarehouseQuery, 
		WareListPageJsonVO::Wrapper, 
		API_TAG
	);
	// 3.2 �����ѯ��ѯ�ֿ��б��ӿڴ���
	API_HANDLER_ENDPOINT_QUERY_AUTH(
		API_M_GET, 
		"/ware/query", 
		queryWarehouse, 
		WarehouseQuery,
		executequeryWare(query)
	);

	// 3.1 �����ȡ�ֿ������б��ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.get.name.summary"),
		queryWarename,
		WareNameListJsonVO::Wrapper, 
		API_TAG
	);
	// 3.2 �����ȡ�ֿ������б��ӿڴ���
	API_HANDLER_ENDPOINT_NOPARAM_AUTH(
		API_M_GET, 
		"/ware/getname", 
		queryWarename, 
		executeWarename()
	);


	// ��ȡ�ֿ���ϸ��Ϣ�ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.query-detail.summary"),
		queryWarehouseDetail,
		WarehouseDetailJsonVO::Wrapper, // Ҫ����������Ϣ���Ա��޸Ľӿ�
		API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("ware.field.id"), "1001", true);
	);
	// ��ȡ�ֿ���ϸ��Ϣ�ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(
		API_M_GET,
		"/ware/detail",
		queryWarehouseDetail,
		QUERY(String, id),
		executeQueryDetail(id) 
	);
	
	// ���Ӳֿ�ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.add.summary"),
		addWare,
		WarehouseDetailJsonVO::Wrapper, // ����֮����Ҫ��idһ�𷵻أ�������detail��vo
		API_TAG
	);
	// ���Ӳֿ�ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(
		API_M_POST,
		"/ware/add",
		addWare,
		BODY_DTO(WarehouseAddDTO::Wrapper, dto),
		executeAdd(dto)
	);

	/*		�޸Ĳֿ���Ϣ		*/
	// 3.1 �����޸Ľӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.update.summary"), 
		update, 
		//StringJsonVO::Wrapper, 
		WarehouseDetailJsonVO::Wrapper, // ����Ҳ��Ҫ��idһ������
		API_TAG
	);
	// 3.2 �����޸Ľӿڴ���
	API_HANDLER_ENDPOINT_AUTH(
		API_M_PUT, 
		"/ware/update", 
		update, 
		BODY_DTO(WarehouseDetailDTO::Wrapper, dto),  //��Ҫ��id�Լ�Ҫ�޸ĵ���Ϣ������ȥ
		execUpdate(dto, authObject->getPayload())
	);

	/*		ɾ���ֿ���Ϣ		*/
	// 3.1 ����ɾ���ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(
		ZH_WORDS_GETTER("ware.remove.summary"), 
		remove,
		StringJsonVO::Wrapper,
		API_TAG
	);
	// 3.2 ����ɾ���ӿڴ���
	API_HANDLER_ENDPOINT_AUTH(
		API_M_DEL, 
		"/ware/remove",
		remove, 
		BODY_DTO(String, ids),
		execRemove(ids)
	);

private: // ����ӿ�ִ�к���
	// ��ȡ�ֿ��б�������+��ҳ��
	WareListPageJsonVO::Wrapper executequeryWare(const WarehouseQuery::Wrapper& query);
	//��ȡ�ֿ������б�
	WareNameListJsonVO::Wrapper executeWarename();

	// ��ȡ�ֿ�����
	WarehouseDetailJsonVO::Wrapper executeQueryDetail(const string& id);
	// ���Ӳֿ�
	WarehouseDetailJsonVO::Wrapper executeAdd(const WarehouseAddDTO::Wrapper& dto);

	// 3.3 ��ʾ�޸�����
	WarehouseDetailJsonVO::Wrapper execUpdate(const WarehouseDetailDTO::Wrapper& dto, const PayloadDTO& payload);
	// 3.3 ��ʾɾ������
	StringJsonVO::Wrapper execRemove(const String& ids);
};

#undef API_TAG

#include OATPP_CODEGEN_END(ApiController)

#endif