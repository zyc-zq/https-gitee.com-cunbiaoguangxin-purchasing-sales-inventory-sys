#include "stdafx.h"
#include "CashBankListController.h"
#include "ApiHelper.h"
CashBankListPageJsonVO::Wrapper CashBankListController::execQueryCashBankList(const CashBankListQuery::Wrapper& query)
{
	// 定义返回数据对象
	auto jvo = CashBankListPageJsonVO::createShared();

	// 参数校验
	// 非空校验
	if (!query)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	//响应结果
	return jvo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CashBankListController::execExportCashBankList(const CashBankListQuery::Wrapper& query)
{
	// 参数非空校验
	if (!query)
	{
		return createResponse(Status::CODE_400, "参数无效：查询条件不能为空");
	}

	return createResponse(Status::CODE_200, "导出成功");
}