#pragma once
#ifndef FRAME_DO_H
#define FRAME_DO_H

#ifndef _FRAMEDO_
#define _FRAMEDO_

#include "../DoInclude.h"

// 组织机构
class FrameDO : public BaseDO
{
	MYSQL_SYNTHESIZE(string, id, Id);                    // 主键ID
	MYSQL_SYNTHESIZE(string, pid, Pid);                  // 所属ID
	MYSQL_SYNTHESIZE(string, name, Name);                // 组织名称
	MYSQL_SYNTHESIZE(int, sort, Sort);                // 组织排序
	MYSQL_SYNTHESIZE(string, data, Data);                // 备注信息

public:
    FrameDO() : BaseDO("frame")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("pid", "s", pid);
		MYSQL_ADD_FIELD("name", "s", name);
		MYSQL_ADD_FIELD("sort", "i", sort);
		MYSQL_ADD_FIELD("data", "s", data);
    }
};
typedef std::shared_ptr<FrameDO> PtrFrameDO;
#endif // FRAME_DO_H