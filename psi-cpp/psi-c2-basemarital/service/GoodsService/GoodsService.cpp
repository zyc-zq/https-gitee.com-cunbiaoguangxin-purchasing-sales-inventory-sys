#include "stdafx.h"
#include "GoodsService.h"
#include "../dao/GoodsDAO/GoodsDAO.h"

std::string GoodsService::saveGoods(const GoodsAddDTO::Wrapper& dto)
{
	// 组装DO数据
	GoodsDO goods;
	ZO_STAR_DOMAIN_DTO_TO_DO(goods, dto, Name, name, Py, py, Number, number, Spec, spec,
		Category, category, Brand, brand, Unit, unit, Buy, buy, Sell, sell, Code, code,
		Location, location, Stock, stock, Type, type, Data, data1, Imgs, imgs, Details, details,
		Units, units, Strategy, strategy, Serial, serial, Batch, batch, Validity, validity,
		Protect, protect, Threshold, threshold, More, more);
	// 生成ID
	UuidFacade uf;
	goods.setId(uf.genUuid());
	// 执行数据添加
	GoodsDAO dao;
	return dao.insert(goods) == 1 ? goods.getId() : "";
}

bool GoodsService::updateGoods(const GoodsDetailDTO::Wrapper& dto)
{
	// 组装DO数据
	GoodsDO goodsDetail;
	ZO_STAR_DOMAIN_DTO_TO_DO(goodsDetail, dto, Name, name, Py, py, Number, number, Spec, spec,
		Category, category, Brand, brand, Unit, unit, Buy, buy, Sell, sell, Code, code,
		Location, location, Stock, stock, Type, type, Data, data1, Imgs, imgs, Details, details,
		Units, units, Strategy, strategy, Serial, serial, Batch, batch, Validity, validity,
		Protect, protect, Threshold, threshold, More, more, Id, id);
	// 执行数据添加
	GoodsDAO dao;
	return dao.update(goodsDetail) == 1;
}
