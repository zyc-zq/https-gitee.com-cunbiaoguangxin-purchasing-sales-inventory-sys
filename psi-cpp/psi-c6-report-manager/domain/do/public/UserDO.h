#pragma once
#ifndef USER_DO_H
#define USER_DO_H

#include "../DoInclude.h"

class UserDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 用户姓名
    MYSQL_SYNTHESIZE(string, name, Name);

public:
    UserDO() : BaseDO("user")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("name", "s", name);  // 制单人姓名
    }
};
typedef std::shared_ptr<UserDO> PtrUserDO;
#endif // USER_DO_H