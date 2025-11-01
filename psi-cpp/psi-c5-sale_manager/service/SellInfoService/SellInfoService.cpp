#include "stdafx.h"
#include "SellInfoService.h"
#include "dao/SellInfoDAO/SellInfoDAO.h"

PtrSellInfoDO SellInfoService::queryById(const std::string& id)
{
	SellInfoDAO dao;
	auto res = dao.selectSellInfoById(id);

	if (!res)
		return nullptr;

	return res;

}
