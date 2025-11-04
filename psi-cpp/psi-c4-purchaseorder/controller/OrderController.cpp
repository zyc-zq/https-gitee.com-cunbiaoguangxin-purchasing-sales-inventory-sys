#include "stdafx.h"
#include "OrderController.h"

OrderListPageJsonVO::Wrapper OrderController::executeQueryAll(const OrderQuery::Wrapper& query) {
	return {};
}

OrderDetailJsonVO::Wrapper OrderController::executeQueryOne(const String& id)
{
	return {};
}

StringJsonVO::Wrapper OrderController::executeModifyDingdan(const OrderDetailDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper OrderController::execExamine(const OrderExamineDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper OrderController::execUnexamine(const OrderExamineDTO::Wrapper& dto)
{
	return {};
}
