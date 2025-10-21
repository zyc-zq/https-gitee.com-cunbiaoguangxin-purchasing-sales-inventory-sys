#pragma once

#include"../DoInclude.h"
#include"Entry_DO.h"
class Sale_Detail_DO :public BaseDO
{
	//采购订单详情表 id
	MYSQL_SYNTHESIZE(string, id, Id);

	//所属商品
	MYSQL_SYNTHESIZE(string, object, Object);

	//关联一个其他出库单实体
	CC_SYNTHESIZE(PtrEntry_DO, entry_id, Entry_id);
public:
	Sale_Detail_DO() :BaseDO("bor_info")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("object", "s", Object);
	}
};

typedef std::shared_ptr<Sale_Detail_DO> PtrSale_Detail_DO;
