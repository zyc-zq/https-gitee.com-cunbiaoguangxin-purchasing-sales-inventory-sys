#ifndef _CustomerController_H_
#define _CustomerController_H_

#include <ApiHelper.h>
#include <Macros.h>

#include "ServerInfo.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/CustomerQuery/CustomerQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"



#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class CustomerController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(CustomerController);
public:
	//�����޸Ŀͻ��ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("cus.modify.summary"),modifyCustomer,StringJsonVO::Wrapper,API_TAG);
	//�����޸Ŀͻ��ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/sys/modify-customer", modifyCustomer, BODY_DTO(CustomerModifyDTO::Wrapper,dto),executeModifyCustomer(dto));

	//����ɾ���ͻ��ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("cus.delete.summary"),deleteCustomer,StringJsonVO::Wrapper,API_TAG);
	//����ɾ���ͻ��ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/sys/delete-customer", deleteCustomer,BODY_DTO(List<String>,ids), executeDeleteCustomer(ids));
public: 
	// 查询所有客户接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("cus.query-all.summary"), queryAllCus, CustomerQuery, CustomerListPageJsonVO::Wrapper, API_TAG);
	// 查询所有客户接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/cus", queryAllCus, CustomerQuery, executeQueryAll(query));
private: 
	// 查询所有客户
	CustomerListPageJsonVO::Wrapper executeQueryAll(const CustomerQuery::Wrapper& query);
};

private: 
	StringJsonVO::Wrapper executeModifyCustomer(const CustomerModifyDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeDeleteCustomer(const List<String>& ids);
};
#undef API_TAG

#include OATPP_CODEGEN_END(ApiController) //End Codegen
#endif //_CustomerController_H_ 