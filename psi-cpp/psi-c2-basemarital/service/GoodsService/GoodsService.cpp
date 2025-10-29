#include "GoodsService.h"
#include "../../Macros.h"
#include <set>
#include <string>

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

GoodsSpecDTO::Wrapper GoodsService::getSpec(const GoodsQuery::Wrapper& query) {
	GoodsDAO dao;
	std::list<GoodsDO> result = dao.selectWithPage(query);

	auto dto = GoodsSpecDTO::createShared();

	// 初始化列表
	if (!dto->specs) {
		dto->specs = oatpp::List<GoodsSpecItemDTO::Wrapper>::createShared();
	}

	// 去重 key： id|type|code
	std::set<std::string> seen;
	for (const auto &g : result) {
		std::string sid = g.getId();
		int type = g.getType();
		std::string code = g.getCode();

		std::string key = sid + "|" + std::to_string(type) + "|" + code;
		if (seen.find(key) != seen.end()) continue;
		seen.insert(key);

		auto item = GoodsSpecItemDTO::createShared();
		item->id = oatpp::String(sid);   
		item->type = type;
		item->code = oatpp::String(code);
		dto->specs->push_back(item);
	}

	return dto;
}