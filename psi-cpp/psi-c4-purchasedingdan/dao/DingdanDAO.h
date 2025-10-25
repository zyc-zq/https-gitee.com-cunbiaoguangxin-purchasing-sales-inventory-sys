#pragma once
#ifndef _DINGDANDAO_H_
#define _DINGDANDAO_H_

#include "BaseDAO.h"
#include "../domain/do/DingdanDO.h"
#include "domain/query/DingdanQuery.h"
#include "./DingdanMapper.h"

/**
 * 采购订单数据库访问对象
 */
class DingdanDAO : public BaseDAO
{
private:
	// 查询条件构建器
	inline std::string queryConditionBuilder(const DingdanQuery::Wrapper& query, SqlParams& params);

public:
	// 统计订单数量
	uint64_t count(const DingdanQuery::Wrapper& query);

	// 分页查询订单列表
	std::list<PtrDingdanDO> selectWithPage(const DingdanQuery::Wrapper& query);

	// 根据ID查询订单详情
	PtrDingdanDO selectById(std::string id);

	//// 更新订单详情
	//bool updateDetail(const DingdanDetailDO& obj);

	// 批量审核状态更新
	bool batchUpdateExamineStatus(const oatpp::List<oatpp::String>& ids, int examineStatus);
};

#endif // !_DINGDANDAO_H_