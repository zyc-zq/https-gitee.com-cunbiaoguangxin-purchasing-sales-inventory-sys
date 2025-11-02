#pragma once
#include "Mapper.h"
#include "domain/do/SreDO.h"

class SreMapper : public Mapper<SreViewDO> {
public:
	SreViewDO mapper(ResultSet* resultSet) const override {
		SreViewDO data;
		//DO本身的数据
		//属性
		data.setId(resultSet->getString("id"));
		data.setFrame(resultSet->getString("frame"));
		data.setCustomer(resultSet->getString("customer"));
		data.setTime(resultSet->getString("time"));
		data.setNumber(resultSet->getString("number"));
		data.setPeople(resultSet->getString("people"));
		data.setData(resultSet->getString("data"));
		data.setUser(resultSet->getString("user"));

		//费用相关
		data.setTotal(resultSet->getDouble("total"));
		data.setActual(resultSet->getDouble("actual"));
		data.setMoney(resultSet->getDouble("sre_money"));
		data.setCost(resultSet->getDouble("cost"));

		//状态
		data.setExamine(resultSet->getInt("examine"));
		data.setNucleus(resultSet->getInt("nucleus"));
		data.setCse(resultSet->getInt("cse"));
		data.setInvoice(resultSet->getInt("invoice"));
		data.setCheck(resultSet->getInt("check"));

		//联表数据
		data.setWriteOffMoney(resultSet->getDouble("bill_money"));
		return data;
	}
};
