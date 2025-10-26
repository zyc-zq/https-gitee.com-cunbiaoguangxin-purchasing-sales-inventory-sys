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
# ifndef _ROLEDO_H_
# define _ROLEDO_H_
# include "../DoInclude.h"
/**
 * 系统角色数据对象（DO）
 */
class RoleDO :public BaseDO
{

	// 角色 id 唯一标识
	MYSQL_SYNTHESIZE(string, id, Id);
	// 角色名称
	MYSQL_SYNTHESIZE(string, name, Name);
	// 角色备注
	MYSQL_SYNTHESIZE(string, data_, Data);
	// 角色是否有根权限
	MYSQL_SYNTHESIZE(string, root, Root);
	// 角色拥有的权限
	MYSQL_SYNTHESIZE(string, auth, Auth);
public:
	RoleDO() : BaseDO("role")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD_NULLABLE("name", "s", name, false);
		// MYSQL_ADD_FIELD("data", "s", data);
		MYSQL_ADD_FIELD("data", "s", data_);
		MYSQL_ADD_FIELD("root", "s", root);
		MYSQL_ADD_FIELD("auth", "s", auth);
	}
};
typedef std::shared_ptr<RoleDO> PtrRoleDO;
# endif // !_ROLEDO_H_
