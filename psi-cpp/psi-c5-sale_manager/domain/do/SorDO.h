#pragma once

#ifndef _SORDO_H_
#define _SORDO_H_

#include "DoInclude.h"
#include "AnnexDO.h"

class SorDO : public BaseDO {
	MYSQL_SYNTHESIZE(string, id, Id);
	MYSQL_SYNTHESIZE(string, frame, Frame);
	MYSQL_SYNTHESIZE(string, customer, Customer);
	MYSQL_SYNTHESIZE(string, time, Time);
	MYSQL_SYNTHESIZE(string, number, Number);
	MYSQL_SYNTHESIZE(double, total, Total);
	MYSQL_SYNTHESIZE(double, actual, Actual);
	MYSQL_SYNTHESIZE(string, people, People);
	MYSQL_SYNTHESIZE(string, arrival, Arrival);
	MYSQL_SYNTHESIZE(string, logistics, Logistics);
	MYSQL_SYNTHESIZE(string, file, File);
	MYSQL_SYNTHESIZE(string, data, Data);
	MYSQL_SYNTHESIZE(string, more, More);
	MYSQL_SYNTHESIZE(int, examine, Examine);
	MYSQL_SYNTHESIZE(int, state, State);
	MYSQL_SYNTHESIZE(string, user, User);
	CC_SYNTHESIZE(PtrAnnexDO, annex, Annex);
public:
	SorDO() : BaseDO("sor") {
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD_PK("frame", "s", frame);
		MYSQL_ADD_FIELD_PK("customer", "s", customer);
		MYSQL_ADD_FIELD_PK("time", "s", time);
		MYSQL_ADD_FIELD_PK("number", "s", number);
		MYSQL_ADD_FIELD_PK("total", "d", total);
		MYSQL_ADD_FIELD_PK("actual", "d", actual);
		MYSQL_ADD_FIELD_PK("people", "s", people);
		MYSQL_ADD_FIELD_PK("arrival", "s", arrival);
		MYSQL_ADD_FIELD_PK("logistics", "s", logistics);
		MYSQL_ADD_FIELD_PK("data", "s", data);
		MYSQL_ADD_FIELD_PK("more", "s", more);
		MYSQL_ADD_FIELD_PK("examine", "c", examine);
		MYSQL_ADD_FIELD_PK("state", "c", state);
		MYSQL_ADD_FIELD_PK("user", "s", user);
	}
};

typedef std::shared_ptr<SorDO> PtrSorDO;

#endif