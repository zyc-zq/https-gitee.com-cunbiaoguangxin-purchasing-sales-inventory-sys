#pragma once

#ifndef _DETAILSALEORDER_DAO_
#define _DETAILSALEORDER_DAO_
#include "BaseDAO.h"
#include "../../domain/do/sor_infoDO.h"
#include "../../domain/query/DetailSaleOrderQuery.h"


/*
	销售订单详情数据表操作实现
*/
class DetailSaleOrder : public BaseDAO
{
	//************************************
	// Method:      queryConditionBuilder
	// FullName:    SampleDAO::queryConditionBuilder
	// Access:      private 
	// Returns:     std::string 返回条件SQL语句，即WHERE部分的语句
	// Parameter:   const queryConditionBuilder::Wrapper& query 查询数据对象
	// Parameter:   SqlParams& params 存放查询数据的参数对象
	// Description: 查询条件构建器，根据queryConditionBuilder对象动态构建查询条件相关参数
	//************************************
	inline std::string queryConditionBuilder(const DetailSaleOrderQuery::Wrapper& query, SqlParams& params);

public:
	// 像数据表中插入信息
	bool insertdetailsaleorder(const Sor_infoDO& soiDO);
	// 根据ID查询记录
	Sor_infoDO queryDetailByID(const string& id);
	// 查询总记录数
	int64_t queryAll();
	// 根据销售订单ID删除对应记录
	bool deleteDetailByID(const string& id);

}




#endif // !_DETAILSALEORDER_DAO_
