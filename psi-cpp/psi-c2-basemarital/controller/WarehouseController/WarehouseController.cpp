#include "stdafx.h"
#include "WarehouseController.h"

WareListPageJsonVO::Wrapper WarehouseController::executequeryWare(const WarehouseQuery::Wrapper& query)
{
	return {};
}

WareNameListJsonVO::Wrapper WarehouseController::executeWarename()
{
	return {};
}

// »ñÈ¡²Ö¿âÏêÇé
WarehouseDetailJsonVO::Wrapper WarehouseController::executeQueryDetail(const string& id)
{

	return {};
}

// Ìí¼Ó²Ö¿â
WarehouseDetailJsonVO::Wrapper WarehouseController::executeAdd(const WarehouseAddDTO::Wrapper& dto)
{
	return {};
}

// ÐÞ¸Ä²Ö¿â
WarehouseDetailJsonVO::Wrapper WarehouseController::execUpdate(const WarehouseDetailDTO::Wrapper& dto, const PayloadDTO& payload)
{
	return {};
}

// É¾³ý²Ö¿â
StringJsonVO::Wrapper WarehouseController::execRemove(const String& ids)
{
	return {};
}