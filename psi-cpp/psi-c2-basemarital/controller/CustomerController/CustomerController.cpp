#include "stdafx.h"
#include "CustomerController.h"

// 查询所有客户
CustomerListPageJsonVO::Wrapper CustomerController::executeQueryAll(const CustomerQuery::Wrapper& query)
{
	return {};
}

CustomerDetailJsonVO::Wrapper CustomerController::executeQueryOne(const String& id)
{
	return {};
}

StringJsonVO::Wrapper CustomerController::executeAdd(const CustomerAddDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

StringJsonVO::Wrapper CustomerController::executeModify(const CustomerDetailDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

ListJsonVO<String>::Wrapper CustomerController::execRemove(const List<String> ids)
{
	return ListJsonVO<String>::Wrapper();
}

