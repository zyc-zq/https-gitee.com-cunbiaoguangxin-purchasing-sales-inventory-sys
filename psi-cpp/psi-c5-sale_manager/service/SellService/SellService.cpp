#include "stdafx.h"
#include "SellService.h"

bool SellService::importData(const PayloadDTO& payload, const SellImportDTO::Wrapper& dto) {
	// TODO: 参数校验（必填项、取值范围、时间格式等）
	SellDAO dao;
	std::string sell_uuid;
	return dao.importData(payload, dto, sell_uuid);
}