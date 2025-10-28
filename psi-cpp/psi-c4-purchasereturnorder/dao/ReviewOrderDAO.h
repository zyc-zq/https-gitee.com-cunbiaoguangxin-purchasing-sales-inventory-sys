#pragma once


#ifndef _REVIEWORDER_DAO_
#define _REVIEWORDER_DAO_
#include "BaseDAO.h"
#include"../domain/do/getreturnlistDO.h"
#include"../domain/do/ReturnorderInfoDO.h"

/**
 * 审核操作的数据库操作实现
 */
class ReviewOrderDAO : public BaseDAO
{
private:

public:

	// 通过ID查询采购退货单的数据
	PtrBreDO selectById(std::string id);

	// 通过Pid查询采购退货单的详情
	// 返回值是list，所以用的是BreInfoDO，而不是PtrBreInfoDO
	std::list<BreInfoDO> selectByPid(std::string pid);
};
#endif // !_REVIEWORDER_DAO_
