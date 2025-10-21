#pragma

#ifndef FUNDSCONTROLLER_H_
#define FUNDSCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/dto/FundsDTO/FundsDTO.h"
#include"domain/vo/FundsVO/FundsVO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("fund.tag")

class FundsController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(FundsController);
public:
//获取账户指定详情
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("fund.getDetail"), QueryAccountDetail, AccountDetailJsonVO::Wrapper, API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String,"AccountID", ZH_WORDS_GETTER("fund.AccountID"), "sa8fdshfr903", true);
	);
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/funds/query-fund-detail", QueryAccountDetail, QUERY(String, AccountID), excuteQueryDetail(AccountID));
//新增账户
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("fund.addAccount"), AddAccount,StringJsonVO::Wrapper, API_TAG);
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/funds/add-account", AddAccount, BODY_DTO(AddAccountDTO::Wrapper, dto), excuteAdd(dto));
//修改指定账户
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("fund.modify"), ModifyAccount, StringJsonVO::Wrapper, API_TAG);
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/funds/modify-account", ModifyAccount, BODY_DTO(AccountDetailDTO::Wrapper, dto), excuteModify(dto));
private:
	AccountDetailJsonVO::Wrapper excuteQueryDetail(const String& id);
	StringJsonVO::Wrapper excuteAdd(const AddAccountDTO::Wrapper& dto);
	StringJsonVO::Wrapper excuteModify(const AccountDetailDTO::Wrapper& dto);
};

#undef API_TAG
#include OATPP_CODEGEN_END(ApiController)
#endif