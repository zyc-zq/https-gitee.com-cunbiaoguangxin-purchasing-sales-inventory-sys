#include"ImportOrderService.h"
#include "stdafx.h"
#include "../dao/FileDAO.h"
#include "id/UuidFacade.h"
// 放到最后导入防止编译冲突
#include "NacosClient.h"


std::string ImportOrderService::saveFile(const FileDTO::Wrapper& data)
{
	// 生成唯一标识
	UuidFacade uf;
	std::string id = uf.genUuid();
	// 创建do数据对象
	FileDO fdo;
	ZO_STAR_DOMAIN_DTO_TO_DO(fdo, data, Name, filename, FileType, fileType, SaveType, saveType, SavePath, savePath);
	if (data->remark && data->remark.getValue("") != "")
		fdo.setRemark(data->remark.getValue(""));
	fdo.setId(id);
	fdo.setStatus(1);
	// 保存数据
	FileDAO fd;
	if (fd.insert(fdo)) return id;
	return "";
}





FileDTO::Wrapper ImportOrderService::getFile(const std::string& id)
{
	// 查询数据
	FileDAO fd;
	auto res = fd.selectById(id);
	if (!res)
		return nullptr;
	auto dto = FileDTO::createShared();
	dto->id = res->getId();
	dto->filename = res->getName();
	dto->fileType = res->getFileType();
	dto->saveType = res->getSaveType();
	dto->remark = res->getRemark();
	dto->status = res->getStatus();
	dto->fileTypeName = res->getFileTypeName();
	dto->saveTypeName = res->getSaveTypeName();

	/** 定义一个Nacos客户端对象，用于获取配置 */
	NacosClient _ns(ServerInfo::getInstance().getNacosAddr(), ServerInfo::getInstance().getNacosNs());
#ifdef LINUX
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("third-services.yaml");
#else
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("../conf/third-services.yaml");
#endif
	// 拼接上地址前缀
	std::string urlPrefix = "http://" + YamlHelper().getString(&_thirdServerConfig, "fastdfs.nginx-servers") + "/";
	dto->savePath = urlPrefix + res->getSavePath();
	return dto;
}

