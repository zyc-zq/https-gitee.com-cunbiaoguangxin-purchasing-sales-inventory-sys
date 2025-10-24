#ifndef _FUNDSCONTROLLER_H_
#define _FUNDSCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(ApiController)


#define API_TAG ZH_WORDS_GETTER("cus.tag")

class FundsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(FundsController);
public:

	//定义删除资金账户接口描述@快乐五香蛋
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("fund.delete.summary"), removeFund, ListJsonVO<String>::Wrapper, API_TAG);
	//定义删除资金账户接口处理@快乐五香蛋
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "cus/fund/delete", removeFund, BODY_DTO(List<String>, ids), execRemoveFund(ids));
private:
	//定义删除资金账户接口函数@快乐五香蛋
	ListJsonVO<String>::Wrapper execRemoveFund(const List<String>& ids);

	
};

#include OATPP_CODEGEN_END(ApiController)

#endif //!_FUNDSCONTROLLER_H_
