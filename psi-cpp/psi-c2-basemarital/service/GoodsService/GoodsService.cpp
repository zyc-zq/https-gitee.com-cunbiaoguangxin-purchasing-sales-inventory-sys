#include "GoodsService.h"
#include "../../Macros.h"
// 分页查询所有数据
GoodsListPageDTO::Wrapper GoodsService::listAll(const GoodsQuery::Wrapper& query) {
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
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub,name,Name,number,Number,category, Category, brand,Brand, unit, Unit);
		pages->addData(dto);
	}
	return pages;
	
}