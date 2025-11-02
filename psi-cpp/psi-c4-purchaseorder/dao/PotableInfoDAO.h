#pragma once
#ifndef _POTABLE_INFO_DAO_
#define _POTABLE_INFO_DAO_
#include "BaseDAO.h"
#include"../domain/query/PotableInfoQuery.h"
#include"../domain/do/PotableInfoDO.h"
//分页条件获取采购单列表的数据库操作
class PotableInfoDAO :public BaseDAO
{
public:
	// 查询数据
<<<<<<< HEAD
	std::list<PotableInfoDO> selectPotableInfoPID(const PotableInfoQuery::Wrapper& query);
	// 统计数据条数
	uint64_t count(const PotableInfoQuery::Wrapper& query);
=======
	std::list<PotableInfoDo> selectPotableInfoPID(const PotableInfoQuery::Wrapper& query);
>>>>>>> origin/c4-鏈堝澶?
};

#endif