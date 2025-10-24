#include "stdafx.h"
#include "DingdanController.h"
#include "../service/DingdanService.h"

DingdanListPageJsonVO::Wrapper DingdanController::executeQueryAll(const DingdanQuery::Wrapper& query) {
	DingdanService us;
	auto result = us.queryAllDingdan(query);
	return result;
}

DingdanDetailJsonVO::Wrapper DingdanController::executeQueryOne(const String& id)
{
	return {};
}

StringJsonVO::Wrapper DingdanController::executeModifyDingdan(const DingdanDetailDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper DingdanController::execExamine(const DingdanExamineDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper DingdanController::execUnexamine(const DingdanExamineDTO::Wrapper& dto)
{
	return {};
}
