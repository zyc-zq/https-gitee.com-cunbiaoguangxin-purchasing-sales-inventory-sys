#include "stdafx.h"
#include "PurchaseListController.h"
#include "PurchaseDataController .h"
#include "../service/PurchaseListService.h"
#include "ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"

PurchseListJsonVO::Wrapper PurchaseListController::executeQueryAll(const PurchaseListQuery::Wrapper& query) {
	PurchaseListService us;
	auto vo = PurchseListJsonVO::createShared();
	vo->success(us.listAll(query));
	return vo;
}
