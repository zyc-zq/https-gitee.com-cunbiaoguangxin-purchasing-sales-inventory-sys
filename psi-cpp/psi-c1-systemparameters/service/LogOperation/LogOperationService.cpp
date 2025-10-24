#include "stdafx.h"
#include "LogOperationService.h"
#include "../../dao/LogOperation/LogOperationDAO.h"


LogOperationPageDTO::Wrapper LogOperationService::listAll(const LogOperationQuery::Wrapper& query)
{
	// 构建返回对象
	auto pages = LogOperationPageDTO::createShared();
	pages->pageIndex = query->pageIndex;
	pages->pageSize = query->pageSize;
	//查询总条数
	LogOperationDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0)
	{
		return pages;
	}
	//分页查询
	pages->total = count;
	pages->calcPages();
	list<LogOperationDO> result = dao.selectWithPage(query);

	for (auto& sub : result)
	{
		auto dto = LogOperationDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, id, Id, user, User,time, Time, info, Info);
		pages->addData(dto);
	}

	return pages;
}

std::string LogOperationService::saveData(const LogOperationAddDTO::Wrapper& dto)
{
	LogOperationDO data;
	ZO_STAR_DOMAIN_DTO_TO_DO(data, dto, User, user, Info, info);
	
	return std::string();
}

bool LogOperationService::deleteAll()
{
	LogOperationDAO dao;
	dao.removeAll();
	return true;
}
