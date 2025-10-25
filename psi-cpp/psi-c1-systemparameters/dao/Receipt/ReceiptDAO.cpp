#include "ReceiptDAO.h"
#include "ReceiptMapper.h"

//查询总记录数
int ReceiptDAO::count(const ReceiptQuery::Wrapper &query)
{
	//创建sql参数（用于参数查询，防止sql注入）
	SqlParams params;
	//构建sql语句
	string sql = "SELECT COUNT(*) FROM Number ";

	//调用queryConditionBuilder方法添加WHERE条件
	//此方法会根据query中的条件动态添加sql条件
	//同时将参数添加到params中
	sql += queryConditionBuilder(query, params);

	//执行sql语句
	CountMapper mapper;
	auto result = sqlSession->executeQueryOne<int>(sql,mapper,params);// 问题在这
	if (result)
	{
		return result;
	}
	return 0;
}
//分页查询
std::list<numberDO> ReceiptDAO::selectWithPage(const ReceiptQuery::Wrapper& query)
{
	//创建sql参数列表（用于参数查询，防止sql注入）
	SqlParams params;
	//构建sql语句（选择字段）
	string sql = "SELECT number_type,create_time,number FROM Number ";

	//调用queryConditionBuilder方法添加WHERE条件
	//此方法会根据query中的条件动态添加sql条件
	//同时将参数添加到params中
	sql += queryConditionBuilder(query, params);
	
	//添加排序规则
	sql += " ORDER BY create_time DESC, number DESC ";
	
	//添加分页限制
	sql += " LIMIT " + std::to_string(((query->pageIndex.getValue(1) - 1) * query->pageSize.getValue(10))) + "," + std::to_string(query->pageSize.getValue(10));
	
	//执行查询
	ReceiptMapper mapper;
	return sqlSession->executeQuery<numberDO>(sql,mapper, params);
}


std::string ReceiptDAO::queryConditionBuilder(const ReceiptQuery::Wrapper& query, SqlParams& params)
{
	stringstream sqlCondition;
	if (query->NumberType)
	{
		sqlCondition << " WHERE number_type=? ";
		SQLPARAMS_PUSH(params, "s", std::string, query->NumberType.getValue(""));
	}
	
	return sqlCondition.str();
}
