#pragma once

#ifndef _SALESORDERTRACKINGREPORTMAPPER_H_
#define _SALESORDERTRACKINGREPORTMAPPER_H_

#include "Mapper.h"
#include "../../domain/do/sales_order_tracking_report/SalesOrderTrackingReportDO.h"

/**
 * 销售订单跟踪表字段匹配映射（与DO字段顺序、SQL查询字段顺序严格对齐）
 */
class SalesOrderTrackingReportMapper : public Mapper<SalesOrderTrackingReportViewDO>
{
public:
	SalesOrderTrackingReportViewDO mapper(ResultSet* resultSet) const override
	{
		SalesOrderTrackingReportViewDO data;
		data.setId(resultSet->getString(1));
		data.setFrame(resultSet->getString(2));
		data.setCustomer(resultSet->getString(3));
		data.setTime(resultSet->getString(4));
		data.setNumber(resultSet->getString(5));
		data.setGoods(resultSet->getString(6));
		data.setAttr(resultSet->getString(7));
		data.setWarehouse(resultSet->getString(8));
		data.setUnit(resultSet->getString(9));
		data.setPrice(resultSet->getDouble(10));
		data.setNums(resultSet->getDouble(11));
		data.setTotal(resultSet->getDouble(12));
		data.setState(resultSet->getInt(13));
		data.setUnstockedQuantity(resultSet->getDouble(14));
		data.setUnstockedAmount(resultSet->getDouble(15));
		data.setArrival(resultSet->getString(16));
		data.setData(resultSet->getString(17));
		/*data.setDiscount(resultSet->getDouble(18));
		data.setDsc(resultSet->getDouble(19));
		data.setTax(resultSet->getDouble(20));
		data.setTat(resultSet->getDouble(21));
		data.setTpt(resultSet->getDouble(22));*/
		return data;
	}
};

/**
 * 销售订单跟踪表字段匹配映射-创建智能指针对象
 */
class PtrSalesOrderTrackingReportMapper : public Mapper<PtrSalesOrderTrackingReportViewDO>
{
public:
	PtrSalesOrderTrackingReportViewDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<SalesOrderTrackingReportViewDO>();
		data->setId(resultSet->getString(1));
		data->setFrame(resultSet->getString(2));
		data->setCustomer(resultSet->getString(3));
		data->setTime(resultSet->getString(4));
		data->setNumber(resultSet->getString(5));
		data->setGoods(resultSet->getString(6));
		data->setAttr(resultSet->getString(7));
		data->setWarehouse(resultSet->getString(8));
		data->setUnit(resultSet->getString(9));
		data->setPrice(resultSet->getDouble(10));
		data->setNums(resultSet->getDouble(11));
		data->setTotal(resultSet->getDouble(12));
		data->setState(resultSet->getInt(13));
		data->setUnstockedQuantity(resultSet->getDouble(14));
		data->setUnstockedAmount(resultSet->getDouble(15));
		data->setArrival(resultSet->getString(16));
		data->setData(resultSet->getString(17));
		/*data->setDiscount(resultSet->getDouble(18));
		data->setDsc(resultSet->getDouble(19));
		data->setTax(resultSet->getDouble(20));
		data->setTat(resultSet->getDouble(21));
		data->setTpt(resultSet->getDouble(22));*/
		return data;
	}
};

#endif // !_SALESORDERTRACKINGREPORTMAPPER_H_