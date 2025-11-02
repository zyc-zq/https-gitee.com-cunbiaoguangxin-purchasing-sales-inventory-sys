#pragma once

//销售单

#ifndef _SELLDTO_H_
#define _SELLDTO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售单列表（条件 + 分页）
class SellListDTO : public oatpp::DTO
{

    DTO_INIT(SellListDTO, DTO);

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

// 单项销售信息（前端传入）
class OneSingleInfoDTO : public oatpp::DTO
{

    DTO_INIT(OneSingleInfoDTO, DTO);

    // 商品名称
    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.field.name"));
    // 商品编号
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("goods.field.id"));
    // 规格型号
    API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("goods.field.type"));
    // 辅助属性
    API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("goods.field.attr"));
    // 单位
    API_DTO_FIELD_REQUIRE(String, unit, ZH_WORDS_GETTER("goods.field.unit"), true);
    // 仓库
    API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("goods.field.warehouse"));
    // 单价
    API_DTO_FIELD_REQUIRE(Float64, price, ZH_WORDS_GETTER("goods.field.price"), true);
    // 数量
    API_DTO_FIELD_REQUIRE(Float64, nums, ZH_WORDS_GETTER("goods.field.nums"), true);
    // 折扣率
    API_DTO_FIELD_REQUIRE(Float64, discount, ZH_WORDS_GETTER("goods.field.discount"), true);
    // 折扣额
    API_DTO_FIELD_REQUIRE(Float64, dsc, ZH_WORDS_GETTER("goods.field.dsc"), true);
    // 金额
    API_DTO_FIELD_REQUIRE(Float64, total, ZH_WORDS_GETTER("sell.field.total"), true);
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sell.field.data"));
};

// 单项销售信息（数据库传出）
class SellSingleInfoDTO : public oatpp::DTO
{

    DTO_INIT(SellSingleInfoDTO, DTO);

    // 单条商品信息id
    API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sell.field.singleid"), true);
    // 所属销售单的id
    API_DTO_FIELD_REQUIRE(String, pid, ZH_WORDS_GETTER("sell.field.listid"), true);
    // 所属商品
    API_DTO_FIELD_REQUIRE(String, goods, ZH_WORDS_GETTER("goods.field.goods"), true);
    // 辅助属性
    API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("goods.field.attr"));
    // 单位
    API_DTO_FIELD_REQUIRE(String, unit, ZH_WORDS_GETTER("goods.field.unit"), true);
    // 仓库
    API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("goods.field.warehouse"));
    // 单价
    API_DTO_FIELD_REQUIRE(Float64, price, ZH_WORDS_GETTER("goods.field.price"), true);
    // 数量
    API_DTO_FIELD_REQUIRE(Float64, nums, ZH_WORDS_GETTER("goods.field.nums"), true);
    // 折扣率
    API_DTO_FIELD_REQUIRE(Float64, discount, ZH_WORDS_GETTER("goods.field.discount"), true);
    // 折扣额
    API_DTO_FIELD_REQUIRE(Float64, dsc, ZH_WORDS_GETTER("goods.field.dsc"), true);
    // 金额
    API_DTO_FIELD_REQUIRE(Float64, total, ZH_WORDS_GETTER("sell.field.total"), true);
    // 税率
    API_DTO_FIELD_REQUIRE(Float64, tax, ZH_WORDS_GETTER("sell.field.tax"), true);
    // 税额
    API_DTO_FIELD_REQUIRE(Float64, tat, ZH_WORDS_GETTER("sell.field.tat"), true);
    // 价税合计
    API_DTO_FIELD_REQUIRE(Float64, tpt, ZH_WORDS_GETTER("sell.field.tpt"), true);
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sell.field.data"));
    // 出库数量
    API_DTO_FIELD_DEFAULT(Float64, handle, ZH_WORDS_GETTER("sell.field.handle"));
};

// 获取指定销售单详情
class SellDetailDTO : public SellListDTO
{

    DTO_INIT(SellDetailDTO, SellListDTO);

    // 销售单商品信息
    API_DTO_FIELD_REQUIRE(List<Object<SellSingleInfoDTO>>, sellinfos, ZH_WORDS_GETTER("sell.field.sellinfos"), true);
};

// 获取生成销售退货单数据
class SellGenerateReturnDTO : public SellListDTO
{

    DTO_INIT(SellGenerateReturnDTO, SellListDTO);

    // 销售单商品信息
    API_DTO_FIELD_REQUIRE(List<Object<SellSingleInfoDTO>>, infos, ZH_WORDS_GETTER("sell.field.infos"), true);
};

// 新增销售单
class SellCreateDTO : public SellListDTO
{

    DTO_INIT(SellCreateDTO, SellListDTO);

    // 销售单商品信息
    API_DTO_FIELD_REQUIRE(List<Object<OneSingleInfoDTO>>, infos, ZH_WORDS_GETTER("sell.field.infos"), true);
};

// 删除销售单（支持批量）
class SalenoteDeleteDTO :public oatpp::DTO {
    DTO_INIT(SalenoteDeleteDTO, DTO);

    // 订单ID列表
    DTO_FIELD(List<String>, orderIds);
    DTO_FIELD_INFO(orderIds) {
        //	info->description = "要删除的订单ID列表";
        info->required = true;
    }
};

// 审核/反审核（支持批量）
class SalenoteAuditDTO :public oatpp::DTO {
    DTO_INIT(SalenoteAuditDTO, DTO);
    // 订单ID列表
    DTO_FIELD(List<String>, orderIds);
    DTO_FIELD_INFO(orderIds) {
        //    info->description = "要审核/反审核的订单ID列表";
        info->required = true;
    }

    // 审核备注（可选）
    DTO_FIELD(String, SalenoteauditRemark);
    DTO_FIELD_INFO(SalenoteauditRemark) {
        //    info->description = "审核备注信息";
    }
};

//导入数据
class SellImportDTO : public oatpp::DTO {
    DTO_INIT(SellImportDTO, DTO);

    API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("sell.fileld.frame"), true);
    API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("sell.fileld.customer"), true);
    API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("sell.fileld.time"), true);
    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("sell.fileld.number"), true);
    API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("sell.fileld.total"), false);
    API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("sell.fileld.actual"), true);
    API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("sell.fileld.people"), false);
    API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("sell.fileld.logistics"), false);
    API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("sell.fileld.file"), false);
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sell.fileld.data"), false);
    API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("sell.fileld.more"), false);
    API_DTO_FIELD_DEFAULT(Int8, examine, ZH_WORDS_GETTER("sell.fileld.examine"), true);
    API_DTO_FIELD_DEFAULT(Int8, nucleus, ZH_WORDS_GETTER("sell.fileld.nucleus"), false);
    API_DTO_FIELD_DEFAULT(Int8, cse, ZH_WORDS_GETTER("sell.fileld.cse"), false);
    API_DTO_FIELD_DEFAULT(Int8, invoice, ZH_WORDS_GETTER("sell.fileld.invoice"), false);
    API_DTO_FIELD_DEFAULT(Int8, check, ZH_WORDS_GETTER("sell.fileld.check"), false);
    API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("sell.fileld.user"), true);
    // 如有到货日期/来源等额外字段，可按你的表结构补充
};


// 修改销售单
class SellUpdateDTO :public oatpp::DTO
{
    DTO_INIT(SellUpdateDTO, oatpp::DTO);
    // 销售单id
    API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sell.fileld.id"), true);
    // 关联单据|SOURCE
    API_DTO_FIELD_DEFAULT(String, source, ZH_WORDS_GETTER("sell.fileld.source"));
    // 所属组织
    API_DTO_FIELD_REQUIRE(String, frame, ZH_WORDS_GETTER("sell.fileld.frame"), true);
    // 客户
    API_DTO_FIELD_REQUIRE(String, customer, ZH_WORDS_GETTER("sell.fileld.customer"), true);
    // 单据时间
    API_DTO_FIELD_REQUIRE(String, time, ZH_WORDS_GETTER("sell.fileld.time"), true);
    // 单据编号
    API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("sell.fileld.number"), true);
    // 单据金额
    API_DTO_FIELD_REQUIRE(String, total, ZH_WORDS_GETTER("sell.fileld.total"), true);
    // 实际金额
    API_DTO_FIELD_REQUIRE(Float64, actual, ZH_WORDS_GETTER("sell.fileld.actual"), true);
    // 实收金额
    //API_DTO_FIELD_REQUIRE(Float64, money, ZH_WORDS_GETTER("summary.sell.fileld.money"), true);没有对应字典
    // 单据费用
    API_DTO_FIELD_REQUIRE(Float64, cost, ZH_WORDS_GETTER("sell.fileld.cost"), true);
    // 结算账户
    API_DTO_FIELD_DEFAULT(String, account, ZH_WORDS_GETTER("sell.fileld.account"));
    // 关联人员
    API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("sell.fileld.people"));
    // 物流信息
    API_DTO_FIELD_REQUIRE(String, logistics, ZH_WORDS_GETTER("sell.fileld.logistics"), false);
    // 单据附件
    API_DTO_FIELD_REQUIRE(String, file, ZH_WORDS_GETTER("sell.fileld.file"), false);
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("sell.fileld.data"));
    // 扩展信息
    API_DTO_FIELD_REQUIRE(String, more, ZH_WORDS_GETTER("sell.fileld.more"), false);
    // 审核状态[0:未审核|1:已审核]
    API_DTO_FIELD_REQUIRE(Int32, examine, ZH_WORDS_GETTER("sell.fileld.examine"), true);
    // 核销状态[0:未核销|1:部分核销|2:已核销]
    API_DTO_FIELD_REQUIRE(Int32, nucleus, ZH_WORDS_GETTER("sell.fileld.nucleus"), true);
    // 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
    API_DTO_FIELD_REQUIRE(Int32, cse, ZH_WORDS_GETTER("sell.fileld.cse"), true);
    // 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]
    API_DTO_FIELD_REQUIRE(Int32, invoice, ZH_WORDS_GETTER("sell.fileld.invoice"), true);
    // 核对状态[0:未核对|1:已核对]
    API_DTO_FIELD_REQUIRE(Int32, check, ZH_WORDS_GETTER("sell.fileld.check"), true);
    // 制单人
    API_DTO_FIELD_REQUIRE(String, user, ZH_WORDS_GETTER("sell.fileld.user"), true);
};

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

//// 获取生成销售退货单数据
//class SellGenerateReturnDTO : public oatpp::DTO {
//
//    DTO_INIT(SellGenerateReturnDTO, DTO)
//    DTO_FIELD(Int32, source);                      // 关联单据|SELL
//    DTO_FIELD(Int32, frame);                       // 所属组织
//    DTO_FIELD(Int32, customer);                    // 客户
//    DTO_FIELD(Int32, time);                        // 单据时间
//    DTO_FIELD(String, number);                     // 单据编号
//    DTO_FIELD(Float64, total);                     // 单据金额
//    DTO_FIELD(Float64, actual);                    // 实际金额
//    DTO_FIELD(Float64, money);                     // 实付金额
//    DTO_FIELD(Float64, cost);                      // 单据费用
//    DTO_FIELD(Int32, account);                     // 结算账户
//    DTO_FIELD(Int32, people);                      // 关联人员
//    DTO_FIELD(String, logistics);                  // 物流信息
//    DTO_FIELD(String, file);                       // 单据附件
//    DTO_FIELD(String, data);                       // 备注信息
//    DTO_FIELD(String, more);                       // 扩展信息
//    DTO_FIELD(Int8, examine);                      // 审核状态[0:未审核|1:已审核]
//    DTO_FIELD(Int8, nucleus);                      // 核销状态[0:未核销|1:部分核销|2:已核销]
//    DTO_FIELD(Int8, cse);                          // 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
//    DTO_FIELD(Int8, invoice);                      // 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]
//    DTO_FIELD(Int8, check);                        // 核对状态[0:未核对|1:已核对]
//    DTO_FIELD(Int32, user);                        // 制单人
//};

#include OATPP_CODEGEN_END(DTO)

#endif 