#include <stdafx.h>
#include "DingdanService.h"
#include "id/UuidFacade.h"
#include "../dao/DingdanDAO.h"
#include "domain/dto/DingdanDTO.h"

std::string DingdanService::getDfsServerAddrssUrl()
{
	/** 定义一个Nacos客户端对象，用于获取配置 */
	NacosClient _ns(ServerInfo::getInstance().getNacosAddr(), ServerInfo::getInstance().getNacosNs());
#ifdef LINUX
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("third-services.yaml");
#else
	/** 读取配置数据节点 */
	auto _thirdServerConfig = _ns.getConfig("./conf/third-services.yaml");
#endif
	return "http://" + YamlHelper().getString(&_thirdServerConfig, "fastdfs.nginx-servers") + "/";
}

DingdanListPageJsonVO::Wrapper DingdanService::queryAllDingdan(const DingdanQuery::Wrapper& query)
{
	// 定义一个分页对象
	auto page = DingdanListPageDTO::createShared();
	page->pageIndex = query->pageIndex;
	page->pageSize = query->pageSize;

	// 获取总记录数
	DingdanDAO ud;
	auto count = ud.count(query);
	if (count <= 0) {                                                                            
		//return page;
		auto result = DingdanListPageJsonVO::createShared();                                                   
		return result;                                                                                        
	}
	page->total = count;
	page->calcPages();

	// 获取文件服务器地址
	std::string urlPrefix = getDfsServerAddrssUrl();
	// 查询分页数据
	auto list = ud.selectWithPage(query);
	for (auto one : list)
	{
		auto dingdan = DingdanListDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO_1(dingdan, one, id, Id, source, Source, frame, Frame, supplier, Supplier, time, Time, number, Number, total, Total, actual, Actual, people, People, arrival, Arrival, logistics, Logistics, file, File, data, Data, more, More, examine, Examine, state, State, user, User);
		/*if (one->getFile())
		{
			dingdan->file = urlPrefix + one->getFile()->getSavePath();
		}*/
		// 处理文件URL
		auto fileObj = one->getFileUrl();
		if (fileObj != nullptr && !fileObj->getSavePath().empty()) {
			dingdan->fileUrl = urlPrefix + fileObj->getSavePath();
		}
		page->addData(dingdan);
	}
	/*auto result = DingdanListPageJsonVO::createShared();                                                     
	result->success = true;   
	result->data = page;                                                                                     
	return result;*/
	
	auto result = DingdanListPageJsonVO::createShared();
	result->success(page);
	return result;
}
