#pragma once
#include "BaseDAO.h"
#include "domain/query/SaleReturnOrderQuery.h"
#include "domain/do/SreDo.h"

class SreDAO : public BaseDAO
{
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    SreDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const SreListQuery::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据SampleQuery对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const SreListQuery::Wrapper& query, SqlParams& params);
	inline std::string queryOrderBuilder(const SreListQuery::Wrapper& query, SqlParams& params);
public:

};
