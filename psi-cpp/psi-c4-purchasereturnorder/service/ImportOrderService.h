#pragma once

#ifndef _FILESERVICE_H_
#define _FILESERVICE_H_
#include "../domain/dto/FileDTO.h"

/**
 * 导入文件业务操作类
 */
class ImportOrderService
{
public:
	// 导入文件,返回导入后的ID
	std::string saveFile(const FileDTO::Wrapper& data);
	// 获取文件
	FileDTO::Wrapper getFile(const std::string& id);
};

#endif // !_FILESERVICE_H_