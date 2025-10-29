#pragma once

#ifndef _LOG_DO_
#define _LOG_DO_
#include "DoInclude.h"

/**
 * 操作日志数据库实体类
 */
class LogDO : public BaseDO
{
	// 主键ID
	MYSQL_SYNTHESIZE(string, id, Id);
	// 操作时间
	MYSQL_SYNTHESIZE(string, time, Time);
	// 所属用户
	MYSQL_SYNTHESIZE(string, user, User);
	// 操作内容
	MYSQL_SYNTHESIZE(string, info, Info);

public:
	LogDO() : BaseDO("log")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("time", "s", time);
		MYSQL_ADD_FIELD("user", "s", user);
		MYSQL_ADD_FIELD("info", "s", info);
	}
};

// 给LogDO智能指针设定一个别名方便使用
typedef std::shared_ptr<LogDO> PtrLogDO;
#endif // !_LOG_DO_