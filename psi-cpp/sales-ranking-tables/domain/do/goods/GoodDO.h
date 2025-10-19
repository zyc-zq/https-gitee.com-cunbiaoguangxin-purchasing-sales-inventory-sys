#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 11:51:41

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

	  https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#ifndef _GOOD_DO_H_
#define _GOOD_DO_H_

#include "../DoInclude.h"

class GoodDO : public BaseDO
{
	// 商品ID
	MYSQL_SYNTHESIZE(string, id, Id);
	// 商品名称
	MYSQL_SYNTHESIZE(string, name, Name);
	// 拼音信息
	MYSQL_SYNTHESIZE(string, py, Py);
	// 商品编号
	MYSQL_SYNTHESIZE(string, number, Number);
	// 规格型号
	MYSQL_SYNTHESIZE(string, spec, Spec);
	// 商品类别
	MYSQL_SYNTHESIZE(string, category, Category);
	// 商品品牌
	MYSQL_SYNTHESIZE(string, brand, Brand);
	// 商品单位[*:常规单位|-1:多单位]
	MYSQL_SYNTHESIZE(string, unit, Unit);
	// 采购价格
	MYSQL_SYNTHESIZE(double, buy, Buy);
	// 销售价格
	MYSQL_SYNTHESIZE(double, sell, Sell);
	// 商品条码
	MYSQL_SYNTHESIZE(string, code, Code);
	// 商品货位
	MYSQL_SYNTHESIZE(string, location, Location);
	// 库存阈值
	MYSQL_SYNTHESIZE(double, stock, Stock);
	// 产品类型[0:常规商品|1:服务商品]
	MYSQL_SYNTHESIZE(int, type, Type);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
	// 商品图像
	MYSQL_SYNTHESIZE(string, imgs, Imgs);
	// 图文详情
	MYSQL_SYNTHESIZE(string, details, Details);
	// 多单位配置
	MYSQL_SYNTHESIZE(string, units, Units);
	// 折扣策略
	MYSQL_SYNTHESIZE(string, strategy, Strategy);
	// 序列产品[0:关闭|1:启用]
	MYSQL_SYNTHESIZE(int, serial, Serial);
	// 批次产品[0:关闭|1:启用]
	MYSQL_SYNTHESIZE(int, batch, Batch);
	// 有效期[0:关闭|1:启用]
	MYSQL_SYNTHESIZE(int, validity, Validity);
	// 保质期
	MYSQL_SYNTHESIZE(int, protect, Protect);
	// 预警阀值
	MYSQL_SYNTHESIZE(int, threshold, Threshold);
	// 扩展信息
	MYSQL_SYNTHESIZE(string, more, More);

public:
	GoodDO() : BaseDO("goods")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("name", "s", name);
		MYSQL_ADD_FIELD("py", "s", py);
		MYSQL_ADD_FIELD("number", "s", number);
		MYSQL_ADD_FIELD_NULLABLE("spec", "s", spec, true);
		MYSQL_ADD_FIELD("category", "s", category);
		MYSQL_ADD_FIELD_NULLABLE("brand", "s", brand, true);
		MYSQL_ADD_FIELD("unit", "s", unit);
		MYSQL_ADD_FIELD("buy", "d", buy);
		MYSQL_ADD_FIELD("sell", "d", sell);
		MYSQL_ADD_FIELD_NULLABLE("code", "s", code, true);
		MYSQL_ADD_FIELD_NULLABLE("location", "s", location, true);
		MYSQL_ADD_FIELD("stock", "d", stock);
		MYSQL_ADD_FIELD("type", "i", type);
		MYSQL_ADD_FIELD_NULLABLE("data", "s", data, true);
		MYSQL_ADD_FIELD_NULLABLE("imgs", "s", imgs, true);
		MYSQL_ADD_FIELD_NULLABLE("details", "s", details, true);
		MYSQL_ADD_FIELD_NULLABLE("units", "s", units, true);
		MYSQL_ADD_FIELD_NULLABLE("strategy", "s", strategy, true);
		MYSQL_ADD_FIELD_NULLABLE("serial", "i", serial, true);
		MYSQL_ADD_FIELD_NULLABLE("batch", "i", batch, true);
		MYSQL_ADD_FIELD_NULLABLE("validity", "i", validity, true);
		MYSQL_ADD_FIELD_NULLABLE("protect", "i", protect, true);
		MYSQL_ADD_FIELD_NULLABLE("threshold", "i", threshold, true);
		MYSQL_ADD_FIELD("more", "s", more);
	}
};

typedef std::shared_ptr<GoodDO> GoodDoPtr;

#endif // !_GOOD_DO_H_