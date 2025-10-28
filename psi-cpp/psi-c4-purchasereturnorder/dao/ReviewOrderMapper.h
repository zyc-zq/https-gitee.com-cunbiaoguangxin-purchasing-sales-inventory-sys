#pragma once


#ifndef _REVIEWORDER_MAPPER_
#define _REVIEWORDER_MAPPER_

#include "Mapper.h"
#include "../domain/do/getreturnlistDO.h"
#include"../domain/do/ReturnorderInfoDO.h"

/**
 * 采购退货单
 * 查看整个单据的信息
 */
class ReviewBreMapper : public Mapper<BreDO>
{
public:
	BreDO mapper(ResultSet* resultSet) const override
	{
		BreDO data;

		cout << "in Review_Mapper resultSet: ";
		cout << resultSet->getString("id") << " ";
		cout << resultSet->getString("source") << " ";
		cout << resultSet->getInt("examine") << endl;

		data.setId(resultSet->getString("id"));
		data.setSource(resultSet->getString("source"));
		data.setMoney(resultSet->getDouble("money"));

		data.setAccount(resultSet->getString("account"));

		data.setExamine(resultSet->getInt("examine"));

		data.setUser(resultSet->getString("user"));

		return data;
	}
};

/**
 * 采购退货单详情
 * 查看每个商品的详细信息
 * Pid 要和 BreDo 的 Id 对应
 */
class ReviewBreInfoMapper : public Mapper<BreInfoDO>
{
public:
	BreInfoDO mapper(ResultSet* resultSet) const override
	{
		BreInfoDO data;

		cout << "in Review_BreInfo Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl;
		cout << "pid " << resultSet->getString("pid") << endl;
		cout << "goods " << resultSet->getString("goods") << endl;
		cout << "warehouse " << resultSet->getString("warehouse") << endl;
		cout << "nums " << resultSet->getDouble("nums") << endl;


		data.setId(resultSet->getString("id"));
		data.setPid(resultSet->getString("pid"));
		data.setGoods(resultSet->getString("goods"));
		data.setWarehouse(resultSet->getString("warehouse"));
		data.setNums(resultSet->getDouble("nums"));


		return data;
	}
};


/**
 * 审核订单表字段匹配映射-创建智能指针对象
 */
class PtrReviewBreMapper : public Mapper<PtrBreDO>
{
public:
	PtrBreDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<BreDO>();

		cout << "in Ptr_Review_Bre Mapper resultSet: " << endl;


		cout << "id " << resultSet->getString("id") << endl;
		cout << "source " << resultSet->getString("source") << endl;
		cout << "money " << resultSet->getDouble("money") << endl;
		cout << "account " << resultSet->getString("account") << endl;
		cout << "examine " << resultSet->getInt("examine") << endl;
		cout << "user " << resultSet->getString("user") << endl;

		// 如果这里报错了，记得检查 DAO 里的sql语句的select段是否能和这里对应上

		data->setId(resultSet->getString("id"));
		data->setSource(resultSet->getString("source"));
		data->setMoney(resultSet->getDouble("money"));
		data->setAccount(resultSet->getString("account"));
		data->setExamine(resultSet->getInt("examine"));
		data->setUser(resultSet->getString("user"));
		return data;
	}
};



class PtrReviewBreInfoMapper : public Mapper<PtrBreInfoDO>
{
public:
	PtrBreInfoDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<BreInfoDO>();

		cout << "in Ptr_Review_BreInfo Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl;
		cout << "pid " << resultSet->getString("pid") << endl;
		cout << "goods " << resultSet->getString("goods") << endl;
		cout << "warehouse " << resultSet->getString("warehouse") << endl;
		cout << "nums " << resultSet->getDouble("nums") << endl;

		data->setId(resultSet->getString("id"));
		data->setPid(resultSet->getString("pid"));
		data->setGoods(resultSet->getString("goods"));
		data->setWarehouse(resultSet->getString("warehouse"));
		data->setNums(resultSet->getDouble("nums"));
		return data;
	}
};


#endif // !_REVIEWORDER_MAPPER_