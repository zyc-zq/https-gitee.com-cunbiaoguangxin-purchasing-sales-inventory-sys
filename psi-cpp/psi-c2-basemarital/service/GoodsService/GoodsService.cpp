#include "stdafx.h"
#include "GoodsService.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"

GoodsListPageDTO::Wrapper GoodsService::listAll(const GoodsQuery::Wrapper& query)
{
	// 构建返回对象
	auto pages = GoodsListPageDTO::createShared();
	pages->pageIndex = query->pageIndex;
	pages->pageSize = query->pageSize;

	// 查询数据总条数
	GoodsDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0)
	{
		return pages;
	}

	// 分页查询数据
	pages->total = count;
	pages->calcPages();
	list<GoodsDO> result = dao.selectWithPage(query);
	// 将DO转换成DTO
	for (GoodsDO& sub : result)
	{
		auto dto = GoodsListDTO::createShared();
	
		ZO_STAR_DOMAIN_DO_TO_DTO(
			dto, sub, number, Number, name, Name,spec,Spec,
			category,Category,brand,Brand,unit,Unit,
			code,Code,data,Data,type,Type);

		pages->addData(dto);
	}
	return pages;
}
