#include "stdafx.h"
#include "WarehouseController.h"

StringJsonVO::Wrapper WarehouseController::execUpdate(const WarehouseUpdateDTO::Wrapper& dto, const PayloadDTO& payload)
{
	return StringJsonVO::Wrapper();
}

ListJsonVO<String>::Wrapper WarehouseController::execRemove(const List<String>& ids)
{
	return ListJsonVO<String>::Wrapper();
}
