#pragma once


#ifndef _REVIEWORDER_MAPPER_
#define _REVIEWORDER_MAPPER_

#include "Mapper.h"
#include "../domain/do/getreturnlistDO.h"
#include"../domain/do/BreInfoDO.h"
#include"domain/do/RoomDO.h"
#include"domain/do/AccountInfoDO.h"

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

		//cout << "in Review_Mapper resultSet: ";
		//cout << resultSet->getString("id") << " ";
		//cout << resultSet->getString("source") << " ";
		//cout << resultSet->getInt("examine") << endl;

		data.setId(resultSet->getString("id"));
		data.setSource(resultSet->getString("source"));
		data.setMoney(resultSet->getDouble("money"));

		data.setAccount(resultSet->getString("account"));

		data.setExamine(resultSet->getInt("examine"));

		data.setUser(resultSet->getString("user"));
		data.setNumber(resultSet->getString("number"));
		return data;
	}
};

/**
 * 采购退货单详情
 * 查看单据中每个商品的详细信息
 */
class ReviewBreInfoMapper : public Mapper<BreInfoDO>
{
public:
	BreInfoDO mapper(ResultSet* resultSet) const override
	{
		BreInfoDO data;

		/*cout << "in Review_BreInfo Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl;
		cout << "pid " << resultSet->getString("pid") << endl;
		cout << "goods " << resultSet->getString("goods") << endl;
		cout << "warehouse " << resultSet->getString("warehouse") << endl;
		cout << "nums " << resultSet->getDouble("nums") << endl << endl;*/


		data.setId(resultSet->getString("id"));
		data.setPid(resultSet->getString("pid"));
		data.setGoods(resultSet->getString("goods"));
		data.setWarehouse(resultSet->getString("warehouse"));
		data.setNums(resultSet->getDouble("nums"));


		return data;
	}
};

/**
 * 仓库详情
 * 查看每个商品的库存
 */
class ReviewRoomMapper : public Mapper<RoomDO>
{
public:
	RoomDO mapper(ResultSet* resultSet) const override
	{
		RoomDO data;

		/*cout << "in Review_Room Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl;
		cout << "goods " << resultSet->getString("goods") << endl;
		cout << "warehouse " << resultSet->getString("warehouse") << endl;
		cout << "nums " << resultSet->getDouble("nums") << endl << endl;*/


		data.setId(resultSet->getString("id"));
		data.setGoods(resultSet->getString("goods"));
		data.setWarehouse(resultSet->getString("warehouse"));
		data.setNums(resultSet->getDouble("nums"));


		return data;
	}
};

/**
 * 资金详情
 */
class ReviewAccountInfoMapper : public Mapper<AccountInfoDO>
{
public:
	AccountInfoDO mapper(ResultSet* resultSet) const override
	{
		AccountInfoDO data;

		cout << "in Review_Account_Info Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl;


		/*cout << "pid " << resultSet->getString("pid") << endl;
		cout << "type " << resultSet->getString("type") << endl;
		cout << "class " << resultSet->getString("class") << endl;
		cout << "direction " << resultSet->getInt("direction") << endl;
		cout << "money " << resultSet->getDouble("money") << endl << endl;*/


		data.setId(resultSet->getString("id"));
		/*data.setPid(resultSet->getString("pid"));
		data.setType(resultSet->getString("type"));
		data.setCid(resultSet->getString("class"));
		data.setTime(resultSet->getString("time"));
		data.setDirection(resultSet->getInt("direction"));
		data.setMoney(resultSet->getDouble("money"));*/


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
		cout << "user " << resultSet->getString("user") << endl << endl;

		// 如果这里报错了，记得检查 DAO 里的sql语句的select段是否能和这里对应上

		data->setId(resultSet->getString("id"));
		data->setSource(resultSet->getString("source"));
		data->setMoney(resultSet->getDouble("money"));
		data->setAccount(resultSet->getString("account"));
		data->setExamine(resultSet->getInt("examine"));
		data->setUser(resultSet->getString("user"));
		data->setNumber(resultSet->getString("number"));
		return data;
	}
};



class PtrReviewBreInfoMapper : public Mapper<PtrBreInfoDO>
{
public:
	PtrBreInfoDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<BreInfoDO>();

		/*cout << "in Ptr_Review_BreInfo Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl;
		cout << "pid " << resultSet->getString("pid") << endl;
		cout << "goods " << resultSet->getString("goods") << endl;
		cout << "warehouse " << resultSet->getString("warehouse") << endl;
		cout << "nums " << resultSet->getDouble("nums") << endl << endl;*/

		data->setId(resultSet->getString("id"));
		data->setPid(resultSet->getString("pid"));
		data->setGoods(resultSet->getString("goods"));
		data->setWarehouse(resultSet->getString("warehouse"));
		data->setNums(resultSet->getDouble("nums"));
		return data;
	}
};

class PtrReviewRoomMapper : public Mapper<PtrRoomDO>
{
public:
	PtrRoomDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<RoomDO>();

		/*cout << "in Ptr_Review_Room Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl;
		cout << "goods " << resultSet->getString("goods") << endl;
		cout << "warehouse " << resultSet->getString("warehouse") << endl;
		cout << "nums " << resultSet->getDouble("nums") << endl << endl;*/

		data->setId(resultSet->getString("id"));
		data->setGoods(resultSet->getString("goods"));
		data->setWarehouse(resultSet->getString("warehouse"));
		data->setNums(resultSet->getDouble("nums"));
		return data;
	}
};

class PtrReviewAccountInfoMapper : public Mapper<PtrAccountInfoDO>
{
public:
	PtrAccountInfoDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<AccountInfoDO>();

		cout << "in Review_Account_Info Mapper resultSet: ";
		cout << "id " << resultSet->getString("id") << endl << endl;


		/*cout << "pid " << resultSet->getString("pid") << endl;
		cout << "type " << resultSet->getString("type") << endl;
		cout << "class " << resultSet->getString("class") << endl;
		cout << "direction " << resultSet->getInt("direction") << endl;
		cout << "money " << resultSet->getDouble("money") << endl << endl;*/


		data->setId(resultSet->getString("id"));


		/*data->setPid(resultSet->getString("pid"));
		data->setType(resultSet->getString("type"));
		data->setCid(resultSet->getString("class"));
		data->setTime(resultSet->getString("time"));
		data->setDirection(resultSet->getInt("direction"));
		data->setMoney(resultSet->getDouble("money"));*/

		return data;
	}
};


#endif // !_REVIEWORDER_MAPPER_