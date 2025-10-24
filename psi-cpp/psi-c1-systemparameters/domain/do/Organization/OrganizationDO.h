
#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/07/12 19:47:24

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

	  https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#ifndef _ORGANIZATIONDO_H_
#define _ORGANIZATIONDO_H_
#include "../DoInclude.h"

/**
 * 人员管理文件存储数据模型
 */
class OrganizationDO :public BaseDO
{
	// 组织id唯一标识
	MYSQL_SYNTHESIZE(string, id, Id);

	// 组织所属id
// QQ1766356115 修改：
	MYSQL_SYNTHESIZE(string, pid, Pid);
	// MYSQL_SYNTHESIZE(String, pid, Pid);
	
	// 组织名称
	MYSQL_SYNTHESIZE(string, name, Name);
	// 组织排序
	MYSQL_SYNTHESIZE(int, sort, Sort);

	//报错：data不明确
	//原因：data 与 oatpp 的 oatpp::data 命名空间冲突。
	//解决：将字段名改为非 data，例如 info、content、remark。

	// 备注信息
	MYSQL_SYNTHESIZE(string, data_, Data);
	// MYSQL_SYNTHESIZE(string, data, Data);
public:
	OrganizationDO() : BaseDO("organizaion")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("pid", "s", pid);
		MYSQL_ADD_FIELD_NULLABLE("name", "s", name, false);
		MYSQL_ADD_FIELD("sort", "i", sort);
		MYSQL_ADD_FIELD("data", "s", data_);
		// MYSQL_ADD_FIELD("data", "s", data);
	}
};

#endif // !_ORGANIZATIONDO_H_



/*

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














*/