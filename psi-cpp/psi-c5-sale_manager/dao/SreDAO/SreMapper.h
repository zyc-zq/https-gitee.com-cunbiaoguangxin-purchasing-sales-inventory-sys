#pragma once
#include "Mapper.h"
#include "domain/do/SreDO.h";

class SreMapper : public Mapper<PtrSreViewDO> {
public:
	PtrSreViewDO mapper(ResultSet* resultSet) const override {
		PtrSreViewDO data = make_shared<SreViewDO>();
		//DO本身的数据
		//属性
		data->setId(resultSet->getString("sre.id"));
		data->setSource(resultSet->getString("sre.source"));
		data->setFrame(resultSet->getString("sre.frame"));
		data->setCustomer(resultSet->getString("sre.customer"));
		data->setTime(resultSet->getString("sre.time"));
		data->setNumber(resultSet->getString("sre.number"));
		data->setAccount(resultSet->getString("sre.account"));
		data->setPeople(resultSet->getString("sre.people"));
		data->setLogistics(resultSet->getString("sre.logistics"));
		data->setFile(resultSet->getString("sre.file"));
		data->setData(resultSet->getString("sre.data"));
		data->setMore(resultSet->getString("sre.more"));
		data->setUser(resultSet->getString("sre.user"));

		//费用相关
		data->setTotal(resultSet->getDouble("sre.total"));
		data->setActual(resultSet->getDouble("sre.actual"));
		data->setMoney(resultSet->getDouble("sre.money"));
		data->setCost(resultSet->getDouble("sre.cost"));

		//状态
		data->setExamine(resultSet->getInt("sre.examine"));
		data->setNucleus(resultSet->getInt("sre.nucleus"));
		data->setCse(resultSet->getInt("sre.cse"));
		data->setInvoice(resultSet->getInt("sre.invoice"));
		data->setCheck(resultSet->getInt("sre.check"));

		//联表数据
		data->setWriteOffMoney(resultSet->getDouble("bill.money"));
		return data;
	}
};