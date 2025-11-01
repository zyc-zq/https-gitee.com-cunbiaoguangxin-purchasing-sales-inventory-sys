#pragma once
#ifndef _SRE_BILL_MAPPER_H_
#define _SRE_BILL_MAPPER_H_

#include "Mapper.h"
#include "domain/do/SrebillDO.h"

class SrebillMapper : public Mapper<PtSrebillDO> {
public:
	PtSrebillDO mapper(ResultSet* resultSet) const override {
		auto bill = std::make_shared<SrebillDO>();
		// map columns: id, pid, type, source, time, money
		bill->setId(resultSet->getString("id"));
		bill->setPid(resultSet->getString("pid"));
		bill->setType(resultSet->getString("type"));
		bill->setSource(resultSet->getString("source"));
		bill->setTime(resultSet->getString("time"));
		bill->setMoney(resultSet->getDouble("money"));
		return bill;
	}
};

#endif // _SRE_BILL_MAPPER_H_
