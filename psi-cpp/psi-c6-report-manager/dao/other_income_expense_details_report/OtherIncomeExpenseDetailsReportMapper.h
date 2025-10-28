#pragma once

#ifndef _OTHERINCOMEEXPENSEDETAILSREPORTMAPPER_H_
#define _OTHERINCOMEEXPENSEDETAILSREPORTMAPPER_H_

#include "Mapper.h"
#include "../../domain/do/other_income_expense_details_report/OtherIncomeExpenseDetailsReportDO.h"

/**
 * 其他收支明细表字段匹配映射
 */
class OtherIncomeExpenseDetailsReportMapper : public Mapper<OtherIncomeExpenseDetailsReportViewDO>
{
public:
	OtherIncomeExpenseDetailsReportViewDO mapper(ResultSet* resultSet) const override
	{
		OtherIncomeExpenseDetailsReportViewDO data;
		data.setId(resultSet->getString(1));
		data.setType(resultSet->getInt(2));
		data.setFrame(resultSet->getString(3));
		data.setContact_unit(resultSet->getString(4));
		data.setTime(resultSet->getString(5));
		data.setNumber(resultSet->getString(6));
		data.setIet(resultSet->getString(7));
		data.setIce_total(resultSet->getDouble(8));
		data.setOce_total(resultSet->getDouble(9));
		data.setAccount(resultSet->getString(10));
		data.setData(resultSet->getString(11));
		return data;
	}
};

/**
 * 其他收支明细表字段匹配映射-创建智能指针对象
 */
class PtrOtherIncomeExpenseDetailsReportMapper : public Mapper<PtrOtherIncomeExpenseDetailsReportViewDO>
{
public:
	PtrOtherIncomeExpenseDetailsReportViewDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<OtherIncomeExpenseDetailsReportViewDO>();
		data->setId(resultSet->getString(1));
		data->setType(resultSet->getInt(2));
		data->setFrame(resultSet->getString(3));
		data->setContact_unit(resultSet->getString(4));
		data->setTime(resultSet->getString(5));
		data->setNumber(resultSet->getString(6));
		data->setIet(resultSet->getString(7));
		data->setIce_total(resultSet->getDouble(8));
		data->setOce_total(resultSet->getDouble(9));
		data->setAccount(resultSet->getString(10));
		data->setData(resultSet->getString(11));
		return data;
	}
};

#endif // !_OTHERINCOMEEXPENSEDETAILSREPORTMAPPER_H_