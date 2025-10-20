#ifndef _BILL_DO_H_
#define _BILL_DO_H_
#include "../DoInclude.h"
class Bill_DO :public BaseDO
{
	//唯一id
	MYSQL_SYNTHESIZE(string, id, Id);

	//单据编号
	MYSQL_SYNTHESIZE(string,number ,Number);
public:
	Bill_DO() :BaseDO("customer")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("Number", "s", Number);
	}
};

typedef std::shared_ptr<Bill_DO> PtrBill_DO;
#endif