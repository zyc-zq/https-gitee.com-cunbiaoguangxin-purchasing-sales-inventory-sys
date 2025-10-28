#include"ImportOrderController.h"
#include "stdafx.h"
#include <iostream>

#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"
#include "SimpleDateTimeFormat.h"
#include"../service/ImportOrderService.h"



// 文件下载地址前缀
#define DISK_FILE_SERVER_ADDR "http://127.0.0.1:"+ServerInfo::getInstance().getServerPort()+"/file/download?filename="

// 将保存文件到磁盘测试逻辑
#define SAVE_FILE_TO_DISK(file, newFileName) \
/* 获取文件后缀名 */ \
string filename = part##file->getFilename().getValue(""); \
string suffix = ""; \
size_t pos = filename.rfind("."); \
if (pos != string::npos) \
{ \
	suffix = filename.substr(pos + 1); \
} \
/* 将文件保存到磁盘上面 */ \
std::string newFileName = SimpleDateTimeFormat::formatWithMilli("%Y%m%d%H%M%S", "") + "." + suffix; \
string fullPath = "public/static/file/" + newFileName; \
file.saveToFile(fullPath.c_str())


StringJsonVO::Wrapper ImportOrderController::execImportOne(std::shared_ptr<IncomingRequest> request)
{
	return {};
}