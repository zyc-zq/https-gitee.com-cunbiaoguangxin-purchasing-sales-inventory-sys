#ifndef _GOODSDAO_H_
#define _GOODSDAO_H_

#include "stdafx.h"
#include "domain/do/GoodsDO.h"
#include "../../domain/query/GoodsQuery/GoodsQuery.h"
#include <list>
#include"BaseDAO.h"

/**
 * 商品数据访问接口
 */
class GoodsDAO : public BaseDAO
{
private:
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    GoodsDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const GoodsQuery::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据GoodsQuery对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const GoodsQuery::Wrapper& query, SqlParams& params);

public:
	// 统计数据条数
	uint64_t count(const GoodsQuery::Wrapper& query);

	 // 分页查询数据
	std::list<GoodsDO> selectWithPage(const GoodsQuery::Wrapper& query);


};



#endif // !_CUSTOMERDAO_H
