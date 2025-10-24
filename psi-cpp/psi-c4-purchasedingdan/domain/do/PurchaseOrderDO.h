#ifndef _PURCHASEORDERDO_H_
#define _PURCHASEORDERDO_H_

#include "DoInclude.h"

class PurchaseOrderDO : public BaseDO {

	MYSQL_SYNTHESIZE(string,	id, Id);
	MYSQL_SYNTHESIZE(int,		source, Source);
	MYSQL_SYNTHESIZE(int,		frame, Frame);
	MYSQL_SYNTHESIZE(int,		supplier, Supplier);
	MYSQL_SYNTHESIZE(string,	time, Time);
	MYSQL_SYNTHESIZE(int,		number, Number);
	MYSQL_SYNTHESIZE(int,		total, Total);
	MYSQL_SYNTHESIZE(int,		actual, Actual);
	MYSQL_SYNTHESIZE(int,		people, People);
	MYSQL_SYNTHESIZE(string,	arrival, Arrival);
	MYSQL_SYNTHESIZE(string,	logistics, Logistics);
	MYSQL_SYNTHESIZE(string,	file, File);
	MYSQL_SYNTHESIZE(int,		data, Data);
	MYSQL_SYNTHESIZE(string,	more, More);
	MYSQL_SYNTHESIZE(int,		examine, Examine);
	MYSQL_SYNTHESIZE(int,		state, State);
	MYSQL_SYNTHESIZE(string,	user, User);

public:
	PurchaseOrderDO() : BaseDO("jfsdi") {
		MYSQL_ADD_FIELD_PK("id",		 "s", id);
		MYSQL_ADD_FIELD("source",	 "i", source);
		MYSQL_ADD_FIELD("frame",	 "i", frame);
		MYSQL_ADD_FIELD("supplier",  "i", supplier);
        MYSQL_ADD_FIELD("time",      "s", time);
        MYSQL_ADD_FIELD("number",    "i", number);
        MYSQL_ADD_FIELD("total",     "i", total);
        MYSQL_ADD_FIELD("actual",    "i", actual);
        MYSQL_ADD_FIELD_NULLABLE("people",    "i", people);
        MYSQL_ADD_FIELD_NULLABLE("arrival",   "s", arrival);
        MYSQL_ADD_FIELD_NULLABLE("logistics", "s", logistics);
        MYSQL_ADD_FIELD("file",      "s", file);
        MYSQL_ADD_FIELD_NULLABLE("data",      "i", data);
        MYSQL_ADD_FIELD("more",      "s", more);
        MYSQL_ADD_FIELD("examine",   "i", examine);
        MYSQL_ADD_FIELD("state",     "i", state);
        MYSQL_ADD_FIELD("user",      "s", user);

	}

};

typedef std::shared_ptr<PurchaseOrderDO> PtrPurchaseOrderDO;


#endif // _PURCHASEORDERDO_H_
