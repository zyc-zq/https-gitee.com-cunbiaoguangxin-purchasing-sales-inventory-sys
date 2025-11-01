#include "stdafx.h"
#include "SellInfoDAO.h"
#include "SellInfoMapper.h"

PtrSellInfoDO SellInfoDAO::selectSellInfoById(const string& id)
{
	string sql = "select id,pid,source,goods,attr,unit,warehouse,batch,mfd,price,nums,serial,discount,\
				dsc,total,tax,tat,tpt,data,retreat from sell_info where id = ?";
	return sqlSession->executeQueryOne<PtrSellInfoDO>(sql, SellInfoMapper(), "%s", id);
	}
