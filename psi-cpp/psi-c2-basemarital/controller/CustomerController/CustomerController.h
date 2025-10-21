#ifndef _CustomerController_H_
#define _CustomerController_H_

#include <ApiHelper.h>
#include <Macros.h>

#include "ServerInfo.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class CustomerController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(CustomerController);
public:
	//定义修改客户接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("cus.modify.summary"),modifyCustomer,StringJsonVO::Wrapper,API_TAG);
	//定义修改客户接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/sys/modify-customer", modifyCustomer, BODY_DTO(CustomerModifyDTO::Wrapper,dto),executeModifyCustomer(dto));

	//定义删除客户接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("cus.delete.summary"),deleteCustomer,StringJsonVO::Wrapper,API_TAG);
	//定义删除客户接口端点
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/sys/delete-customer", deleteCustomer,BODY_DTO(List<String>,ids), executeDeleteCustomer(ids));

private: 
	StringJsonVO::Wrapper executeModifyCustomer(const CustomerModifyDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeDeleteCustomer(const List<String>& ids);
};

#include OATPP_CODEGEN_END(ApiController) //End Codegen
#endif //_CustomerController_H_ 