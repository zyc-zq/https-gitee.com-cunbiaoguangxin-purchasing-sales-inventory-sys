#pragma once

#ifndef ORGANIZATIONDO_H
#define ORGANIZATIONDO_H

#include "../DoInclude.h"

class OrganizationDO : public BaseDO
{
	//组织id
	MYSQL_SYNTHESIZE(string, id, Id);
	//组织所属id
	MYSQL_SYNTHESIZE(string, pid, Pid);
	//组织名称
	MYSQL_SYNTHESIZE(string, name, Name);
	//组织排序
	MYSQL_SYNTHESIZE(int, sort, Sort);
	//备注信息
	MYSQL_SYNTHESIZE(string, data, Data);

public:
	OrganizationDO() : BaseDO("frame")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("pid", "s", pid);
		MYSQL_ADD_FIELD_NULLABLE("name", "s", name, false);
		MYSQL_ADD_FIELD("sort", "i", sort);
		//MYSQL_ADD_FIELD("data", "s", data);
	}

};

// 定义一个智能指针别名方便使用
typedef std::shared_ptr<OrganizationDO> PtrOrganizationDO;

#endif // !ORGANIZATIONDO_H
