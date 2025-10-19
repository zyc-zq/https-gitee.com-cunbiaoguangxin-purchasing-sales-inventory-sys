#pragma once

//销售退货单

#ifndef _SREDTO_H_
#define _SREDTO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售退货单列表（条件+分页）
class SreListDTO : public oatpp::DTO{
	DTO_INIT(SreListDTO, DTO);

	//退货单id
	API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sre.field.id"), true);
	//关联单据|SELL
	API_DTO_FIELD_DEFAULT(String,source,ZH_WORDS_GETTER("sre.field.source"));
	//所属组织
	API_DTO_FIELD_REQUIRE(String, frame, ZH_WORDS_GETTER("sre.field.frame"), true);
	//客户
	API_DTO_FIELD_REQUIRE(String, customer, ZH_WORDS_GETTER("sre.field.customer"), true);
	//单据时间
	API_DTO_FIELD_REQUIRE(String, time, ZH_WORDS_GETTER("sre.field.time"), true);
	//单据编号
	API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("sre.field.number"), true);
	//单据金额
	API_DTO_FIELD_REQUIRE(String, total, ZH_WORDS_GETTER("sre.field.number"), true);
	//实际金额
	API_DTO_FIELD_REQUIRE(Float64, actual, ZH_WORDS_GETTER("sre.field.actual"), true);
	//实付金额
	API_DTO_FIELD_REQUIRE(Float64, money, ZH_WORDS_GETTER("sre.field.money"), true);
	//单据费用
	API_DTO_FIELD_REQUIRE(Float64, cost, ZH_WORDS_GETTER("sre.field.cost"), true);
	//结算账户
	API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sre.field.account"));
	//关联人员
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("sre.field.people"));
	//物流信息
	API_DTO_FIELD_REQUIRE(String, logistics, ZH_WORDS_GETTER("sre.field.logitics"),false);
	//单据附件
	API_DTO_FIELD_REQUIRE(String, file, ZH_WORDS_GETTER("sre.field.file"), false);
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sre.field.data"));
	//扩展信息
	API_DTO_FIELD_REQUIRE(String, more, ZH_WORDS_GETTER("sre.field.more"), false);
	//审核状态[0:未审核|1:已审核]
	API_DTO_FIELD_REQUIRE(Int8, examine, ZH_WORDS_GETTER("sre.field.examine"), true);
	//核销状态[0:未核销|1:部分核销|2:已核销]
	API_DTO_FIELD_REQUIRE(Int8, nucleus, ZH_WORDS_GETTER("sre.field.nucleus"), true);
	//费用状态[0:未结算|1:部分解释|2:已结算|3:无需结算]
	API_DTO_FIELD_REQUIRE(Int8, cse, ZH_WORDS_GETTER("sre.field.cse"), true);
	//发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]
	API_DTO_FIELD_REQUIRE(Int8, invoice, ZH_WORDS_GETTER("sre.field.invoice"), true);
	//核对状态[0:未核对|1:已核对]
	API_DTO_FIELD_REQUIRE(Int8, check, ZH_WORDS_GETTER("sre.field.check"), true);
	//制单人
	API_DTO_FIELD_REQUIRE(String, user, ZH_WORDS_GETTER("sre.field.user"), true);

};

//获取前端传入的单项退货商品信息（公共接口定义的部分）
class SingleInfoDTO : public oatpp::DTO {
	DTO_INIT(SingleInfoDTO, DTO);

	//商品名称
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("sre.field.name"));
	//商品编号
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("sre.field.id"));
	//规格型号
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("sre.field.type"));
	//辅助属性
	API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("sre.field.attr"));
	//单位
	API_DTO_FIELD_REQUIRE(String, unit, ZH_WORDS_GETTER("sre.field.unit"), true);
	//仓库
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("sre.field.warehouse"));
	//单价
	API_DTO_FIELD_REQUIRE(Float64, price, ZH_WORDS_GETTER("sre.field.price"), true);
	//数量
	API_DTO_FIELD_REQUIRE(Float64, nums, ZH_WORDS_GETTER("sre.field.nums"), true);
	//折扣率
	API_DTO_FIELD_REQUIRE(Float64, discount, ZH_WORDS_GETTER("sre.field.discount"), true);
	//折扣额
	API_DTO_FIELD_REQUIRE(Float64, dsc, ZH_WORDS_GETTER("sre.field.dsc"), true);
	//金额
	API_DTO_FIELD_REQUIRE(Float64, total, ZH_WORDS_GETTER("sre.field.total"), true);
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sre.field.data"));
};

//获取数据库传出的单项退货商品信息
class SreSingleInfoDTO : public oatpp::DTO {
	DTO_INIT(SreSingleInfoDTO, DTO);

	//单条商品信息id
	API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sre.field.id"), true);
	//所属退货单的id
	API_DTO_FIELD_REQUIRE(String, pid, ZH_WORDS_GETTER("sre.field.pid"), true);
	//所属商品
	API_DTO_FIELD_REQUIRE(String, goods, ZH_WORDS_GETTER("sre.field.goods"), true);
	//辅助属性
	API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("sre.field.attr"));
	//单位
	API_DTO_FIELD_REQUIRE(String, unit, ZH_WORDS_GETTER("sre.field.unit"), true);
	//仓库
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("sre.field.warehouse"));
	//单价
	API_DTO_FIELD_REQUIRE(Float64, price, ZH_WORDS_GETTER("sre.field.price"), true);
	//数量
	API_DTO_FIELD_REQUIRE(Float64, nums, ZH_WORDS_GETTER("sre.field.nums"), true);
	//折扣率
	API_DTO_FIELD_REQUIRE(Float64, discount, ZH_WORDS_GETTER("sre.field.discount"), true);
	//折扣额
	API_DTO_FIELD_REQUIRE(Float64, dsc, ZH_WORDS_GETTER("sre.field.dsc"), true);
	//金额
	API_DTO_FIELD_REQUIRE(Float64, total, ZH_WORDS_GETTER("sre.field.total"), true);
	//税率
	API_DTO_FIELD_REQUIRE(Float64, tax, ZH_WORDS_GETTER("sre.field.tax"), true);
	//税额
	API_DTO_FIELD_REQUIRE(Float64, tat, ZH_WORDS_GETTER("sre.field.tat"), true);
	//价税合计
	API_DTO_FIELD_REQUIRE(Float64, tpt, ZH_WORDS_GETTER("sre.field.tpt"), true);
	//备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sre.field.data"));
	//出库数量
	API_DTO_FIELD_DEFAULT(Float64, handle, ZH_WORDS_GETTER("sre.field.warehouse"));
};

// 获取指定销售退货单详情
class SreDetailDTO : public oatpp::DTO{
	DTO_INIT(SreCreateDTO, DTO);

	//退货单信息
	API_DTO_FIELD_REQUIRE(Object<SreListDTO>, sreorder, ZH_WORDS_GETTER("sre.field.sreorder"), true);

	//退货单商品信息
	API_DTO_FIELD_DEFAULT(List<Object<SreSingleInfoDTO> >, infos, ZH_WORDS_GETTER("sre.field.s"), true);
};

// 新增销售退货单
class SreCreateDTO : public oatpp::DTO {
	DTO_INIT(SreCreateDTO, DTO);

	//退货单信息
	API_DTO_FIELD_REQUIRE(Object<SreListDTO>, sreorder, ZH_WORDS_GETTER("sre.field.sreorder"), true);

	//退货单商品信息
	API_DTO_FIELD_REQUIRE(List<Object<SingleInfoDTO> >, infos, ZH_WORDS_GETTER("sre.field.infos"), true);
};

// 删除销售退货单（支持批量）
class SreDeleteDTO {};

// 修改销售退货单
class SreUpdateDTO {};

// 核对/反核对（支持批量）
class SreCheckDTO {};

// 审核/反审核（支持批量）
class SreAuditDTO {};

// 导入数据
class SreImportDTO {};

// 导出简单报表
class SreExportSimpleDTO {};

// 导出详细报表
class SreExportDetailDTO {};

#include OATPP_CODEGEN_END(DTO)

#endif 