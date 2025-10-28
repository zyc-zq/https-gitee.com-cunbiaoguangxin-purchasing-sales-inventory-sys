
#include"ReviewOrderDAO.h"
#include "stdafx.h"
#include "ReviewOrderMapper.h"




PtrBreDO ReviewOrderDAO::selectById(std::string id)
{
	string sql = "SELECT id,source,examine FROM bre WHERE `id` =?";


	return sqlSession->executeQueryOne<PtrBreDO>(sql, PtrReviewOrderMapper(), "%s", id);
}
