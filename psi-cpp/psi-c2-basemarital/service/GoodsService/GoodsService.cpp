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

// 通过ID查询详细数据
GoodsDetailDTO::Wrapper GoodsService::getById(std::string id) {
	// 查询数据
	GoodsDAO dao;
	auto res = dao.selectById(id);

	// 没有查询到数据
	if (!res)
		return nullptr;

	// 查询到数据转换成DTO
	auto dto = GoodsDetailDTO::createShared();
	ZO_STAR_DOMAIN_DO_TO_DTO_1(dto, res, id, Id,name,Name,py,Py,
		number,Number,spec,Spec,category,Category,brand,Brand,unit,Unit
	,buy,Buy,sell,Sell,code,Code,location,Location,stock,Stock,type,Type
	,data,Data1,imgs,Imgs,details,Details,units,Units, strategy, Strategy
	,serial,Serial,batch,Batch,validity, Validity,protect,Protect, threshold,
		Threshold,more,More);
	return dto;
}