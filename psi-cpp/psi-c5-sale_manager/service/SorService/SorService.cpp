#include "stdafx.h"
#include "SorService.h"

bool SorService::importData(const PayloadDTO& payload, const SorImportDTO::Wrapper& dto)
{
	SorDAO dao;
	return dao.importData(payload,dto);
}
