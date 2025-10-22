#include "stdafx.h"
#include "WarehouseController.h"

// »ñÈ¡²Ö¿âÏêÇé
WarehouseDetailJsonVO::Wrapper WarehouseController::executeQueryDetail(const string& id)
{

	return {};
}

// Ìí¼Ó²Ö¿â
WarehouseAddJsonVO::Wrapper WarehouseController::executeAdd(const WarehouseAddDTO::Wrapper dto)
{
	return {};
}

// ÐÞ¸Ä²Ö¿â
WarehouseDetailJsonVO::Wrapper WarehouseController::execUpdate(const WarehouseDetailDTO::Wrapper& dto, const PayloadDTO& payload)
{
	return {};
}

// É¾³ý²Ö¿â
ListJsonVO<String>::Wrapper WarehouseController::execRemove(List<String> ids)
{
	return {};
}