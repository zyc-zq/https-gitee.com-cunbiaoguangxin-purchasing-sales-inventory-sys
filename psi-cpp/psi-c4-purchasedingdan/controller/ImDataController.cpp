#include "ImDataController.h"
#include "oatpp/web/server/api/ApiController.hpp"
#include "stdafx.h"
#include <iostream>
#include "../service/ImDataService.h"

// FastDFS需要导入的头
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"
#include "SimpleDateTimeFormat.h"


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
StringJsonVO::Wrapper ImDataController::execImportData(std::shared_ptr<oatpp::web::server::api::ApiController::IncomingRequest> request)
{
	// 1 初始化
	API_MULTIPART_INIT(container, reader);

	// 2 配置读取器
	API_MULTIPART_CONFIG_MEMO_DEFAULT(reader, -1);
	//API_MULTIPART_CONFIG_MEMO(reader, "file", -1);
	//API_MULTIPART_CONFIG_MEMO(reader, "nickname", -1);
	//API_MULTIPART_CONFIG_MEMO(reader, "age", -1);

	// 3 读取数据
	request->transferBody(&reader);

	/* 打印上传总部分数 */
	OATPP_LOGD("Multipart", "parts_count=%d", container->count());

	// 4 解析数据
	/* TODO: 解析的数据具体逻辑，需要根据你的业务需求来，下面是使用示例而已。 */

	// 4.1 处理文件数据，将文件上传到FastDFS上面
	/* 获取文件数据 */
	API_MULTIPART_PARSE_FILE_FIELD(container, "file", file);
	API_MULTIPART_PARSE_FORM_FIELD_STR(container, "filename", filename);
	string filepath = "";
	if (file)
	{
		// 如果没有指定文件名，则使用文件上传时指定的文件名
		string pfn = partfile->getFilename().getValue("");
		if (!filename || filename.getValue("") == "") filename = pfn;

		// 获取文件后缀名
		string suffix = "";
		size_t pos = pfn.rfind(".");
		if (pos != string::npos)
			suffix = pfn.substr(pos + 1);
		// 上传文件FastDFS
		ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
		filepath = dfs.uploadFile(file->data(), file->size(), suffix);
		// 打印文件上传成功后的下载地址
		string downloadUrl = urlPrefix + filepath;
		OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());
	}

	// 4.2 处理表单数据，存储到数据库上面
	/* 获取表单数据 */
	API_MULTIPART_PARSE_FORM_FIELD_STR(container, "fileType", fileType);
	API_MULTIPART_PARSE_FORM_FIELD_STR(container, "saveType", saveType);
	API_MULTIPART_PARSE_FORM_FIELD_STR(container, "remark", remark);
	/* 构建保存数据对象 */
	auto fileForm = ImportDataDTO::createShared();
	fileForm->savePath = filepath;
	fileForm->filename = filename;
	fileForm->fileType = fileType;
	fileForm->saveType = saveType;
	fileForm->remark = remark;
	/* 呼叫服务层保存数据 */
	std::string id = ImDataService().saveFile(fileForm);

	// 5 响应结果
	auto jvo = StringJsonVO::createShared();
	if (id != "")
		jvo->success(id);
	else
		jvo->fail("");
	return jvo;
}