#pragma once
#include "domain/do/SreInfoDO.h"
#include "Mapper.h"

//将单条数据库数据转化为SreInfoDO
class SreInfoMapper : public Mapper<SreInfoViewDO> {
public:
	SreInfoViewDO mapper(ResultSet* res) const override{
		SreInfoViewDO data;
		data.setGoodsName(res->getString("goods_name"));
		data.setGoodsNumber(res->getString("goods_number"));
		data.setGoodsSpec(res->getString("goods_spec"));
		data.setAttr(res->getString("attr"));
		
		return data;
	}
};