#pragma once

#ifndef _FILEDAO_H_
#define _FILEDAO_H_
#include "BaseDAO.h"
#include "../domain/do/FileDO.h"
#include "../domain/dto/FileDTO.h"
/**
 * 文件数据操作类
 */
class FileDAO : public BaseDAO
{
public:
	// 通过id查询数据
	PtrFileViewDO selectById(const string& id);
};

#endif // !_FILEDAO_H_