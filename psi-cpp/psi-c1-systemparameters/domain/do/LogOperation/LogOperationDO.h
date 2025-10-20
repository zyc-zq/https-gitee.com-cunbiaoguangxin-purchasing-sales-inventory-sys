
#ifndef _LOGOPERATION_DO_
#define _LOGOPERATION_DO_
#include"../DoInclude.h"

class LogOperatationDO :public BaseDO
{
	MYSQL_SYNTHESIZE(string, id, Id);
	MYSQL_SYNTHESIZE(string, user, User);
	MYSQL_SYNTHESIZE(string, time, Time);
	MYSQL_SYNTHESIZE(string, info, Info);
public:
	LogOperatationDO() :BaseDO("LogOperatationDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("user", "s", user);
		MYSQL_ADD_FIELD("time", "s", time);
		MYSQL_ADD_FIELD("info", "s", info);
	}
};
using PtrLogOperationDO = std::shared_ptr<LogOperatationDO>;

#endif // !_LOGOPERATION_DO_


