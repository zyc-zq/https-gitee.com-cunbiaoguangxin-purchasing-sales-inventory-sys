#include "stdafx.h"
#include "PurchaseDetailController.h"
#include "PurchaseDataController .h"
#include "../service/PurchaseDetailService.h"
#include "ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"

PurchaseDetailJsonVO::Wrapper PurchaseDetailController::executeQueryAll(const PurchaseDetailQuery::Wrapper& query)
{
	PurchaseDetailService us;
	auto vo = PurchaseDetailJsonVO::createShared();
	vo->success(us.listAll(query));
	return vo;
}
