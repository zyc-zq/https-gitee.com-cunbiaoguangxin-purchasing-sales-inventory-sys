#include "stdafx.h"
#include "SorService.h"
#include"dao/SorDAO/SorDAO.h"
#include"dao/SorInfoDAO/SorInfoDAO.h"

bool SorService::importData(const PayloadDTO& payload, const SorImportDTO::Wrapper& dto)
{
	SorDAO sordao;
	SorInfoDAO sorinfodao;
	std::string sor_uuid;
	return sordao.importData(payload,dto,sor_uuid)&&sorinfodao.importData(payload,dto,sor_uuid);
}
