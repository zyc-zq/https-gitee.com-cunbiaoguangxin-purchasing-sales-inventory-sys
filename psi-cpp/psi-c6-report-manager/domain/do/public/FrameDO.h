#pragma once
#ifndef FRAME_DO_H
#define FRAME_DO_H

#include "../DoInclude.h"

class FrameDO : public BaseDO
{
    // 主键ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 组织名称
    MYSQL_SYNTHESIZE(string, name, Name);

public:
    FrameDO() : BaseDO("frame")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("name", "s", name);  // 组织名称展示
    }
};
typedef std::shared_ptr<FrameDO> PtrFrameDO;
#endif // FRAME_DO_H