#pragma once

#include"../DoInclude.h"
class Entry_DO :public BaseDO
{
	//其他入库单 id
	MYSQL_SYNTHESIZE(string, id, Id);

	//单据编号
	MYSQL_SYNTHESIZE(string, number,Number);
public:
	Entry_DO() :BaseDO("entry")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("number", "s", Number);
	}
};
typedef std::shared_ptr<Entry_DO> PtrEntry_DO;