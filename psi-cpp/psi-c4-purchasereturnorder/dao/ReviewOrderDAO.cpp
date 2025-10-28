
#include"ReviewOrderDAO.h"
#include "stdafx.h"
#include "ReviewOrderMapper.h"




PtrBreDO ReviewOrderDAO::selectById(std::string id)
{
	string sql = "SELECT id,source,money,account,examine,user FROM bre WHERE `id` =?";


	return sqlSession->executeQueryOne<PtrBreDO>(sql, PtrReviewBreMapper(), "%s", id);
}



std::list<BreInfoDO> ReviewOrderDAO::selectByPid(std::string pid)
{
	// 构建查询语句
	string sql = "SELECT id,pid,goods,warehouse,nums FROM  bre_info WHERE pid=?";

	// 执行查询
	return sqlSession->executeQuery<BreInfoDO>(sql, ReviewBreInfoMapper(), "%s", pid);
}
