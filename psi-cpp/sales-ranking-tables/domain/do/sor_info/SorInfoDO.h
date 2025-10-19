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
#ifndef _SOR_INFO_DO_H_
#define _SOR_INFO_DO_H_

#include "../DoInclude.h"

class SorInfoDO : public BaseDO
{
	// 主键ID
	MYSQL_SYNTHESIZE(string, id, Id);
	// 所属ID
	MYSQL_SYNTHESIZE(string, pid, Pid);
	// 所属商品
	MYSQL_SYNTHESIZE(string, goods, Goods);
	// 辅助属性
	MYSQL_SYNTHESIZE(string, attr, Attr);
	// 单位
	MYSQL_SYNTHESIZE(string, unit, Unit);
	// 仓库
	MYSQL_SYNTHESIZE(string, warehouse, Warehouse);
	// 单价
	MYSQL_SYNTHESIZE(double, price, Price);
	// 数量
	MYSQL_SYNTHESIZE(double, nums, Nums);
	// 折扣率
	MYSQL_SYNTHESIZE(double, discount, Discount);
	// 折扣额
	MYSQL_SYNTHESIZE(double, dsc, Dsc);
	// 金额
	MYSQL_SYNTHESIZE(double, total, Total);
	// 税率
	MYSQL_SYNTHESIZE(double, tax, Tax);
	// 税额
	MYSQL_SYNTHESIZE(double, tat, Tat);
	// 价税合计
	MYSQL_SYNTHESIZE(double, tpt, Tpt);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
	// 出库数量
	MYSQL_SYNTHESIZE(double, handle, Handle);

public:
	SorInfoDO() : BaseDO("sor_info")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("pid", "s", pid);
		MYSQL_ADD_FIELD("goods", "s", goods);
		MYSQL_ADD_FIELD_NULLABLE("attr", "s", attr, true);
		MYSQL_ADD_FIELD("unit", "s", unit);
		MYSQL_ADD_FIELD_NULLABLE("warehouse", "s", warehouse, true);
		MYSQL_ADD_FIELD("price", "d", price);
		MYSQL_ADD_FIELD("nums", "d", nums);
		MYSQL_ADD_FIELD("discount", "d", discount);
		MYSQL_ADD_FIELD("dsc", "d", dsc);
		MYSQL_ADD_FIELD("total", "d", total);
		MYSQL_ADD_FIELD("tax", "d", tax);
		MYSQL_ADD_FIELD("tat", "d", tat);
		MYSQL_ADD_FIELD("tpt", "d", tpt);
		MYSQL_ADD_FIELD_NULLABLE("data", "s", data, true);
		MYSQL_ADD_FIELD_NULLABLE("handle", "d", handle, true);
	}
};

typedef std::shared_ptr<SorInfoDO> SorInfoDoPtr;

#endif // !_SOR_INFO_DO_H_