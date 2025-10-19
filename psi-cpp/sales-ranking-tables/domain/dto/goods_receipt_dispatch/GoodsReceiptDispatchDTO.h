#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 11:16:58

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
#ifndef _GOODS_RECEIPT_DISPATCH_DTO_
#define _GOODS_RECEIPT_DISPATCH_DTO_

#include "oatpp/core/macro/codegen.hpp"
#include "oatpp/core/Types.hpp"
#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 商品数据DTO
 */
class GoodsInfoDTO : public oatpp::DTO
{
	// 初始化
	DTO_INIT(GoodsInfoDTO, DTO);

	// 商品ID
	DTO_FIELD(Int64, id);
	DTO_FIELD_INFO(id) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.id");
	}

	// 商品名称
	DTO_FIELD(String, name);
	DTO_FIELD_INFO(name) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.name");
	}

	// 拼音
	DTO_FIELD(String, py);
	DTO_FIELD_INFO(py) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.py");
	}

	// 商品编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.number");
	}

	// 规格型号
	DTO_FIELD(String, spec);
	DTO_FIELD_INFO(spec) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.spec");
	}

	// 分类
	DTO_FIELD(Int32, category);
	DTO_FIELD_INFO(category) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.category");
	}

	// 品牌
	DTO_FIELD(String, brand);
	DTO_FIELD_INFO(brand) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.brand");
	}

	// 单位
	DTO_FIELD(String, unit);
	DTO_FIELD_INFO(unit) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.unit");
	}

	// 进价
	DTO_FIELD(Float64, buy);
	DTO_FIELD_INFO(buy) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.buy");
	}

	// 售价
	DTO_FIELD(Float64, sell);
	DTO_FIELD_INFO(sell) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.sell");
	}

	// 条形码
	DTO_FIELD(String, code);
	DTO_FIELD_INFO(code) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.code");
	}

	// 存放位置
	DTO_FIELD(String, location);
	DTO_FIELD_INFO(location) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.location");
	}

	// 库存
	DTO_FIELD(Int32, stock);
	DTO_FIELD_INFO(stock) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.stock");
	}

	// 类型
	DTO_FIELD(Int32, type);
	DTO_FIELD_INFO(type) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.type");
	}

	// 扩展数据
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.data");
	}

	// 图片列表
	DTO_FIELD(List<String>, imgs);
	DTO_FIELD_INFO(imgs) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.imgs");
	}

	// 详情
	DTO_FIELD(String, details);
	DTO_FIELD_INFO(details) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.details");
	}

	// 单位列表
	DTO_FIELD(List<String>, units);
	DTO_FIELD_INFO(units) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.units");
	}

	// 策略
	DTO_FIELD(List<String>, strategy);
	DTO_FIELD_INFO(strategy) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.strategy");
	}

	// 是否序列号管理
	DTO_FIELD(Boolean, serial);
	DTO_FIELD_INFO(serial) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.serial");
	}

	// 是否批次管理
	DTO_FIELD(Boolean, batch);
	DTO_FIELD_INFO(batch) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.batch");
	}

	// 是否有效期管理
	DTO_FIELD(Boolean, validity);
	DTO_FIELD_INFO(validity) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.validity");
	}

	// 保护期
	DTO_FIELD(Int32, protect);
	DTO_FIELD_INFO(protect) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.protect");
	}

	// 阈值
	DTO_FIELD(Int32, threshold);
	DTO_FIELD_INFO(threshold) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods.threshold");
	}
};

/**
 * 仓库数据DTO
 */
class WarehouseInfoDTO : public oatpp::DTO
{
	// 初始化
	DTO_INIT(WarehouseInfoDTO, DTO);

	// 仓库ID
	DTO_FIELD(Int64, id);
	DTO_FIELD_INFO(id) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.id");
	}

	// 仓库名称
	DTO_FIELD(String, name);
	DTO_FIELD_INFO(name) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.name");
	}

	// 仓库编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.number");
	}

	// 框架
	DTO_FIELD(Int32, frame);
	DTO_FIELD_INFO(frame) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.frame");
	}

	// 联系人
	DTO_FIELD(String, contacts);
	DTO_FIELD_INFO(contacts) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.contacts");
	}

	// 电话
	DTO_FIELD(String, tel);
	DTO_FIELD_INFO(tel) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.tel");
	}

	// 地址
	DTO_FIELD(String, add);
	DTO_FIELD_INFO(add) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.add");
	}

	// 扩展数据
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse.data");
	}
};

/**
 * 余额统计DTO
 */
class BalanceDTO : public oatpp::DTO
{
	// 初始化
	DTO_INIT(BalanceDTO, DTO);

	// 单位成本
	DTO_FIELD(Float64, uct);
	DTO_FIELD_INFO(uct) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.balance.uct");
	}

	// 数量
	DTO_FIELD(Int64, uns);
	DTO_FIELD_INFO(uns) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.balance.uns");
	}

	// 成本总额
	DTO_FIELD(Float64, bct);
	DTO_FIELD_INFO(bct) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.balance.bct");
	}
};

/**
 * 商品收发汇总表数据DTO
 */
class GoodsReceiptDispatchDTO : public oatpp::DTO
{
	// 初始化
	DTO_INIT(GoodsReceiptDispatchDTO, DTO);

	// 记录ID
	DTO_FIELD(Int64, id);
	DTO_FIELD_INFO(id) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.id");
	}

	// 父ID
	DTO_FIELD(Int64, pid);
	DTO_FIELD_INFO(pid) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.pid");
	}

	// 类型
	DTO_FIELD(String, type);
	DTO_FIELD_INFO(type) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.type");
	}

	// 分类
	DTO_FIELD(Int32, _class);
	DTO_FIELD_INFO(_class) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.class");
	}

	// 信息ID
	DTO_FIELD(Int64, info);
	DTO_FIELD_INFO(info) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.info");
	}

	// 时间
	DTO_FIELD(String, time);
	DTO_FIELD_INFO(time) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.time");
	}

	// 商品ID
	DTO_FIELD(Int64, goods);
	DTO_FIELD_INFO(goods) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goods");
	}

	// 属性
	DTO_FIELD(String, attr);
	DTO_FIELD_INFO(attr) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.attr");
	}

	// 仓库ID
	DTO_FIELD(Int64, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouse");
	}

	// 批次
	DTO_FIELD(String, batch);
	DTO_FIELD_INFO(batch) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.batch");
	}

	// 生产日期
	DTO_FIELD(Int64, mfd);
	DTO_FIELD_INFO(mfd) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.mfd");
	}

	// 序列号
	DTO_FIELD(String, serial);
	DTO_FIELD_INFO(serial) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.serial");
	}

	// 方向
	DTO_FIELD(Int32, direction);
	DTO_FIELD_INFO(direction) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.direction");
	}

	// 价格
	DTO_FIELD(Float64, price);
	DTO_FIELD_INFO(price) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.price");
	}

	// 数量
	DTO_FIELD(Int64, nums);
	DTO_FIELD_INFO(nums) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.nums");
	}

	// 单位成本
	DTO_FIELD(Float64, uct);
	DTO_FIELD_INFO(uct) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.uct");
	}

	// 成本总额
	DTO_FIELD(Float64, bct);
	DTO_FIELD_INFO(bct) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.bct");
	}

	// 现存
	DTO_FIELD(String, exist);
	DTO_FIELD_INFO(exist) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.exist");
	}

	// 余额
	DTO_FIELD(Object<BalanceDTO>, balance);
	DTO_FIELD_INFO(balance) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.balance");
	}

	// 手续费
	DTO_FIELD(String, handle);
	DTO_FIELD_INFO(handle) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.handle");
	}

	// 商品数据
	DTO_FIELD(Object<GoodsInfoDTO>, goodsData);
	DTO_FIELD_INFO(goodsData) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.goodsData");
	}

	// 仓库数据
	DTO_FIELD(Object<WarehouseInfoDTO>, warehouseData);
	DTO_FIELD_INFO(warehouseData) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.warehouseData");
	}

	// 单位
	DTO_FIELD(String, unit);
	DTO_FIELD_INFO(unit) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.unit");
	}

	// 期初
	DTO_FIELD(Object<BalanceDTO>, state);
	DTO_FIELD_INFO(state) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.state");
	}

	// 采购统计
	DTO_FIELD(Object<BalanceDTO>, buy);
	DTO_FIELD_INFO(buy) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.buy");
	}

	// 采购退货统计
	DTO_FIELD(Object<BalanceDTO>, bre);
	DTO_FIELD_INFO(bre) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.bre");
	}

	// 销售统计
	DTO_FIELD(Object<BalanceDTO>, sell);
	DTO_FIELD_INFO(sell) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.sell");
	}

	// 销售退货统计
	DTO_FIELD(Object<BalanceDTO>, sre);
	DTO_FIELD_INFO(sre) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.sre");
	}

	// 调拨出库统计
	DTO_FIELD(Object<BalanceDTO>, swapOut);
	DTO_FIELD_INFO(swapOut) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.swapOut");
	}

	// 调拨入库统计
	DTO_FIELD(Object<BalanceDTO>, swapEnter);
	DTO_FIELD_INFO(swapEnter) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.swapEnter");
	}

	// 其它入库
	DTO_FIELD(Object<BalanceDTO>, entry);
	DTO_FIELD_INFO(entry) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.entry");
	}

	// 其它出库
	DTO_FIELD(Object<BalanceDTO>, extry);
	DTO_FIELD_INFO(extry) {
		info->description = ZH_WORDS_GETTER("goods_receipt_dispatch.field.extry");
	}
};

// 分页DTO
class GoodsReceiptDispatchPageDTO : public PageDTO<GoodsReceiptDispatchDTO::Wrapper>
{
	DTO_INIT(GoodsReceiptDispatchPageDTO, PageDTO<GoodsReceiptDispatchDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // _GOODS_RECEIPT_DISPATCH_DTO_