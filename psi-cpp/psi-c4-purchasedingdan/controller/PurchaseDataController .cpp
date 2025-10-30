#include "stdafx.h"
#include "PurchaseDataController .h"
#include "../service/PurchaseDetailService.h"
#include "ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"

PurchaseDataJsonVO::Wrapper PurchaseDataController::executeQueryAll(const PurchaseDataQuery::Wrapper& query)
{
	PurchaseDetailService us;
	auto vo = PurchaseDataJsonVO::createShared();
	vo->success(us.listAll(query));
	return vo;

}
