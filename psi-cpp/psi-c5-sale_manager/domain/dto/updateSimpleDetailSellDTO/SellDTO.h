#pragma once

//销售单

#ifndef _SELLDTO_H_
#define _SELLDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售单列表（条件+分页）
class SellListDTO {};

// 获取指定销售单详情
class SellDetailDTO {};

// 获取生成销售退货单数据
class SellGenerateReturnDTO {};

// 新增销售单
class SellCreateDTO {};

// 删除销售单（支持批量）
class SellDeleteDTO {};

// 修改销售单
class SellUpdateDTO :public oatpp::DTO
{
	DTO_INIT(SellUpdateDTO, oatpp::DTO);
    // 销售单id
    API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sell.field.listid"), true);
    // 关联单据|SOURCE
    API_DTO_FIELD_DEFAULT(String, source, ZH_WORDS_GETTER("sell.field.source"));
    // 所属组织
    API_DTO_FIELD_REQUIRE(String, frame, ZH_WORDS_GETTER("sell.field.frame"), true);
    // 客户
    API_DTO_FIELD_REQUIRE(String, customer, ZH_WORDS_GETTER("sell.field.customer"), true);
    // 单据时间
    API_DTO_FIELD_REQUIRE(String, time, ZH_WORDS_GETTER("sell.field.time"), true);
    // 单据编号
    API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("sell.field.number"), true);
    // 单据金额
    API_DTO_FIELD_REQUIRE(String, total, ZH_WORDS_GETTER("sell.field.total"), true);
    // 实际金额
    API_DTO_FIELD_REQUIRE(Float64, actual, ZH_WORDS_GETTER("sell.field.actual"), true);
    // 实收金额
    API_DTO_FIELD_REQUIRE(Float64, money, ZH_WORDS_GETTER("sell.field.money"), true);
    // 单据费用
    API_DTO_FIELD_REQUIRE(Float64, cost, ZH_WORDS_GETTER("sell.field.cost"), true);
    // 结算账户
    API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sell.field.account"));
    // 关联人员
    API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("sell.field.people"));
    // 物流信息
    API_DTO_FIELD_REQUIRE(String, logistics, ZH_WORDS_GETTER("sell.field.logistics"), false);
    // 单据附件
    API_DTO_FIELD_REQUIRE(String, file, ZH_WORDS_GETTER("sell.field.file"), false);
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sell.field.data"));
    // 扩展信息
    API_DTO_FIELD_REQUIRE(String, more, ZH_WORDS_GETTER("sell.field.more"), false);
    // 审核状态[0:未审核|1:已审核]
    API_DTO_FIELD_REQUIRE(Int32, examine, ZH_WORDS_GETTER("sell.field.examine"), true);
    // 核销状态[0:未核销|1:部分核销|2:已核销]
    API_DTO_FIELD_REQUIRE(Int32, nucleus, ZH_WORDS_GETTER("sell.field.nucleus"), true);
    // 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
    API_DTO_FIELD_REQUIRE(Int32, cse, ZH_WORDS_GETTER("sell.field.cse"), true);
    // 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]
    API_DTO_FIELD_REQUIRE(Int32, invoice, ZH_WORDS_GETTER("sell.field.invoice"), true);
    // 核对状态[0:未核对|1:已核对]
    API_DTO_FIELD_REQUIRE(Int32, check, ZH_WORDS_GETTER("sell.field.check"), true);
    // 制单人
    API_DTO_FIELD_REQUIRE(String, user, ZH_WORDS_GETTER("sell.field.user"), true);
};

// 核对/反核对（支持批量）
class SellCheckDTO {};

// 审核/反审核（支持批量）
class SellAuditDTO {};

// 导入数据
class SellImportDTO {}; 

// 导出简单报表
class SellExportSimpleDTO : public  SellUpdateDTO {
	DTO_INIT(SellExportSimpleDTO, SellUpdateDTO);
};

// 导出详细报表
class SellExportDetailDTO :public SellUpdateDTO {
	DTO_INIT(SellExportDetailDTO, SellUpdateDTO);
	//销售方id
	API_DTO_FIELD_DEFAULT(String, sellid, ZH_WORDS_GETTER("Sell.field.sellid"));
};
#include OATPP_CODEGEN_END(DTO)

#endif 