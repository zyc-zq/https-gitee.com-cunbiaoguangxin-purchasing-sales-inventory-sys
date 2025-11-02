#pragma once
#ifndef _POTABLE_INFO_DO_
#define _POTABLE_INFO_DO_
#include "DoInclude.h"

//采购单详情数据库实体类
class PotableInfoDO :public BaseDO
{
	//商品名称
	MYSQL_SYNTHESIZE(string, name, Name);
	//辅助属性
	MYSQL_SYNTHESIZE(string,attr,Attr);

	//单位
	MYSQL_SYNTHESIZE(string,unit, Unit);


	//仓库
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);

	//批次号
	MYSQL_SYNTHESIZE(string, batch, Batch);
	//生产日期
	MYSQL_SYNTHESIZE(string, mfd, mfd);

	//单价
	MYSQL_SYNTHESIZE(double, price, Price);

	//数量
	MYSQL_SYNTHESIZE(double,nums,Nums);

	//折扣率
	MYSQL_SYNTHESIZE(double, discount, Discount);
	//折扣额
	MYSQL_SYNTHESIZE(double, dsc, Dsc);
	//税率
	MYSQL_SYNTHESIZE(double,tax, Tax);
	//税额
	MYSQL_SYNTHESIZE(double, tat, Tat);
	//税价合计
	MYSQL_SYNTHESIZE(double, tpt, Tpt);
	//金额
	MYSQL_SYNTHESIZE(double, total, Total);
	//退货数量
	MYSQL_SYNTHESIZE(double, retreat, Retreat);

	//备注信息
	MYSQL_SYNTHESIZE(string, data, Data);

public:
	PotableInfoDo() :BaseDO("potableInfo")
	{
		MYSQL_ADD_FIELD("name", "s", name);
		MYSQL_ADD_FIELD("attr", "s", attr);
		MYSQL_ADD_FIELD("unit", "s", unit);
		MYSQL_ADD_FIELD("warehouse", "s", warehouse);
		MYSQL_ADD_FIELD("price", "d", price);
		MYSQL_ADD_FIELD("nums", "d", nums);
		MYSQL_ADD_FIELD("discount", "d", discount);
		MYSQL_ADD_FIELD("dsc", "d", dsc);
		MYSQL_ADD_FIELD("total", "d", total);
		MYSQL_ADD_FIELD("data", "s", data);
		MYSQL_ADD_FIELD("mfd", "s",mfd);
		MYSQL_ADD_FIELD("tax", "d", tax);
		MYSQL_ADD_FIELD("tat", "d", tat);
		MYSQL_ADD_FIELD("tpt", "d", tpt);
	}

    // 定义智能指针别名
    typedef std::shared_ptr<PotableInfoDO> PtrBuyInfoDo;
};
#endif // !_BUY_INFO_DO_