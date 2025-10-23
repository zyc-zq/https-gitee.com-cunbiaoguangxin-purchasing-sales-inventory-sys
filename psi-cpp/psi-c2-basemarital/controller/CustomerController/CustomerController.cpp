#include "stdafx.h"
#include "CustomerController.h"

StringJsonVO::Wrapper CustomerController::executeModifyCustomer(const CustomerModifyDTO::Wrapper& dto) {
    return {};
}

StringJsonVO::Wrapper CustomerController::executeDeleteCustomer(const List<String>& ids) {
    return {};
}


// 查询所有客户
CustomerListPageJsonVO::Wrapper CustomerController::executeQueryAll(const CustomerQuery::Wrapper& query)
{
	return {};
}
