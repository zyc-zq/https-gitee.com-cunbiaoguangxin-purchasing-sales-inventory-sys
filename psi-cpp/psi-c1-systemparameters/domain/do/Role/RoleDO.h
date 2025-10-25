#pragma once


# ifndef _ROLEDO_H_
# define _ROLEDO_H_
# include "../DoInclude.h"
/**
 * RoleDO
 */
class RoleDO :public BaseDO
{
	// id
	MYSQL_SYNTHESIZE(string, id, Id);
	// 姓名
	MYSQL_SYNTHESIZE(string, name, Name);
	// 备注
	MYSQL_SYNTHESIZE(string, data, Data);
	//功能数据
	MYSQL_SYNTHESIZE(string, root, Root);
	// 数据权限
	MYSQL_SYNTHESIZE(string, auth, Auth);
public:
	RoleDO() : BaseDO("role")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD_NULLABLE("name", "s", name, false);
		MYSQL_ADD_FIELD("data", "s", data);
		MYSQL_ADD_FIELD("root", "s", root);
		MYSQL_ADD_FIELD("auth", "s", auth);
	}
};
typedef std::shared_ptr<RoleDO> PtrRoleDO;
# endif // !_ROLEDO_H_
