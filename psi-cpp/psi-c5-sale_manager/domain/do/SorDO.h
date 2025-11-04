#pragma once

#ifndef _SORDO_H_
#define _SORDO_H_

#include "DoInclude.h"

class SorDO : public BaseDO {
	MYSQL_SYNTHESIZE(string, id, Id);
	MYSQL_SYNTHESIZE(string, frame, Frame);
	MYSQL_SYNTHESIZE(string, customer, Customer);
	MYSQL_SYNTHESIZE(string, time, Time);
	MYSQL_SYNTHESIZE(string, number, Number);
	MYSQL_SYNTHESIZE(string, total, Total);
	MYSQL_SYNTHESIZE(string, actual, Actual);
	MYSQL_SYNTHESIZE(string, people, People);
	MYSQL_SYNTHESIZE(string, arrival, Arrival);
	MYSQL_SYNTHESIZE(string, logistics, Logistics);
	MYSQL_SYNTHESIZE(string, data, Data);
	MYSQL_SYNTHESIZE(string, more, More);
	MYSQL_SYNTHESIZE(string, examine, Examine);
	MYSQL_SYNTHESIZE(string, state, State);
	MYSQL_SYNTHESIZE(string, user, User);
	MYSQL_SYNTHESIZE(string, file, File);
public:
	SorDO() : BaseDO("sor") {
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD_PK("frame", "s", frame);
		MYSQL_ADD_FIELD_PK("customer", "s", customer);
		MYSQL_ADD_FIELD_PK("time", "s", time);
		MYSQL_ADD_FIELD_PK("number", "s", number);
		MYSQL_ADD_FIELD_PK("total", "s", total);
		MYSQL_ADD_FIELD_PK("actual", "s", actual);
		MYSQL_ADD_FIELD_PK("people", "s", people);
		MYSQL_ADD_FIELD_PK("arrival", "s", arrival);
		MYSQL_ADD_FIELD_PK("logistics", "s", logistics);
		MYSQL_ADD_FIELD_PK("data", "s", data);
		MYSQL_ADD_FIELD_PK("more", "s", more);
		MYSQL_ADD_FIELD_PK("examine", "s", examine);
		MYSQL_ADD_FIELD_PK("state", "s", state);
		MYSQL_ADD_FIELD_PK("user", "s", user);
		MYSQL_ADD_FIELD_PK("file", "s", file);
	}
};

typedef std::shared_ptr<SorDO> PtrSorDO;

#endif