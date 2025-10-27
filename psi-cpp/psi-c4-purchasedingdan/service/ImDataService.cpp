/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/07/15 16:58:02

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

#include "stdafx.h"
#include "ImDataService.h"
#include "../dao/ImDataDAO.h"
// 放到最后导入防止编译冲突
#include "id/UuidFacade.h"
#include "NacosClient.h"

std::string ImDataService::saveFile(const ImportDataDTO::Wrapper& data)
{
    // 生成唯一标识
	UuidFacade uf;
	std::string id = uf.genUuid();
	// 创建do数据对象
	ImDataDO fdo;
	ZO_STAR_DOMAIN_DTO_TO_DO(fdo, data, Name, filename, FileType, fileType, SaveType, saveType, SavePath, savePath);
	if (data->remark && data->remark.getValue("") != "")
		fdo.setRemark(data->remark.getValue(""));
	fdo.setId(id);
	fdo.setStatus(1);
	// 保存数据
	ImportDataDAO fd;
	if (fd.insert(fdo)) return id;
	return "";
}

ImportDataDTO::Wrapper ImDataService::getFile(const std::string& id)
{
	// 查询数据
	ImportDataDAO fd;
	auto res = fd.selectById(id);
	if (!res)
		return nullptr;
	auto dto = ImportDataDTO::createShared();
	dto->id = res->getId();                      // 对应API_DTO_FIELD_REQUIRE(String, id)
	dto->savePath = res->getSavePath();          // 对应API_DTO_FIELD_REQUIRE(String, savePath)
	dto->status = res->getStatus();              // 对应API_DTO_FIELD_DEFAULT(Int32, status)
	dto->fileTypeName = res->getFileTypeName();  // 对应API_DTO_FIELD_DEFAULT(String, fileTypeName)
	dto->saveTypeName = res->getSaveTypeName();  // 对应API_DTO_FIELD_DEFAULT(String, saveTypeName)

	/** 定义一个Nacos客户端对象，用于获取配置 */
	NacosClient _ns(ServerInfo::getInstance().getNacosAddr(), ServerInfo::getInstance().getNacosNs());
#ifdef LINUX
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("third-services.yaml");
#else
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("./conf/third-services.yaml");
#endif
	// 拼接上地址前缀
	std::string urlPrefix = "http://" + YamlHelper().getString(&_thirdServerConfig, "fastdfs.nginx-servers") + "/";
	dto->savePath = urlPrefix + res->getSavePath();
	return dto;
}
