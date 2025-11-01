#pragma once
#ifndef _SAMPLE_DAO_
#define _SAMPLE_DAO_
#include "BaseDAO.h"
#include "../../domain/do/SellInfoDO.h"
#include "../../domain/query/SellQuery.h"

class SellInfoDAO : public BaseDAO
{
private:

public:
	PtrSellInfoDO selectSellInfoById(const string& id);

	PtrSellInfoDO selectSellInfoByPid(const string& pid);
};
#endif