
#ifndef _RECEIPTDAO_H_
#define _RECEIPTDAO_H_
#pragma once
#include"..\..\..\lib-mysql\include\BaseDAO.h"
#include"..\..\domain\query\Receipt\ReceiptQuery.h"
#include"..\..\domain\do\Receipt\ReceiptDO.h"

//DAO层与数据库交互
class ReceiptDAO : public BaseDAO 
{
public:
	//查询总记录数√
	uint64_t count(const ReceiptQuery::Wrapper &query);

	//分页查询√
	std::list<numberDO> selectWithPage(const ReceiptQuery::Wrapper& query);
	//插入(获取)
	
	//删除

private:
	//调用queryConditionBuilder方法添加WHERE条件√
	std::string queryConditionBuilder(const ReceiptQuery::Wrapper& query,SqlParams& params);

	
//public:
//	//查询结果匹配处理
//	class ReceiptMapper
//	{
//	public:
//		numberDO mappper (const sql::ResultSet* rs) const
//		{
//			numberDO sample;
//			//开始映射
//			/*if (rs->getMetaData()->getColumnCount() > 0)
//			{
//				sample.setID(rs->getUInt64("id"));
//				sample.setNumber_type(rs->getString("number_type"));
//				sample.setCreate_time(rs->getString("create_time"));
//				sample.setNumber(rs->getInt("number"));
//
//			}*/
//			if (!rs->isNull("id"))sample.setID(rs->getUInt64("id"));
//			if (!rs->isNull("number_type"))sample.setNumber_type(rs->getString("number_type"));
//			if (!rs->isNull("create_time"))sample.setCreate_time(rs->getString("create_time"));
//			if (!rs->isNull("number"))sample.setID(rs->getInt("number"));
//			return sample;
//		}
//	};
};






#endif // !_RECEIPTDAO_H_


