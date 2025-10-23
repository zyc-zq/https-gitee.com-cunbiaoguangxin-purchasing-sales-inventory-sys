//#pragma once
//
////销售退货单
//
//#ifndef _SREDTO_H_
//#define _SREDTO_H_
//
//#include "../GlobalInclude.h"
//#include "oatpp/core/Types.hpp" // 引入 Decimal、DateTime、Vector 等核心类型
//#include "oatpp/core/macro/codegen.hpp"
//
//#include OATPP_CODEGEN_BEGIN(DTO)
//
//// 销售退货单详情（sre_info）的商品级明细子 DTO
//class SreInfoItemDTO : public oatpp::DTO {
//
//    DTO_INIT(SreInfoItemDTO, DTO)
//    API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("SreInfoItem.field.goods")); // 所属商品
//    API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("SreInfoItem.field.unit"));   // 单位
//    API_DTO_FIELD_DEFAULT(String, price, ZH_WORDS_GETTER("SreInfoItem.field.price")); // 单价
//    API_DTO_FIELD_DEFAULT(String, nums, ZH_WORDS_GETTER("SreInfoItem.field.nums"));   // 数量
//    API_DTO_FIELD_DEFAULT(Int32, total, ZH_WORDS_GETTER("SreInfoItem.field.total")); // 金额（单价×数量）
//    API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("SreInfoItem.field.warehouse")); // 仓库
//    API_DTO_FIELD_DEFAULT(String, batch, ZH_WORDS_GETTER("SreInfoItem.field.batch"));   // 批次号
//};
//// 获取销售退货单列表（条件+分页）
//class SreListDTO {};
//
//// 获取指定销售退货单详情
//class SreDetailDTO {};
//
//// 新增销售退货单
//class SreCreateDTO {};
//
//// 删除销售退货单（支持批量）
//class SreDeleteDTO {};
//
//// 修改销售退货单
//class SreUpdateDTO : public oatpp::DTO {
//
//    DTO_INIT(SreUpdateDTO, DTO)
//    // 销售退货单主表（sre）关键可修改字段
//    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("Sre.field.id"));         // 退货单ID（必选，定位要修改的单据）
//    API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("Sre.field.customer")); // 客户ID（可选修改）
//    API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("Sre.field.time"));   // 单据时间（可选修改，对应数据库 datetime）
//    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("Sre.field.data"));     // 备注信息（可选修改）
//    API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("Sre.field.logistics")); // 物流信息（可选修改）
//    API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("Sre.field.file"));     // 单据附件（可选修改）
//    API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("Sre.field.more"));     // 扩展信息（可选修改）
//};
//
//// 核对/反核对（支持批量）
//class SreCheckDTO {};
//
//// 审核/反审核（支持批量）
//class SreAuditDTO {};
//
//// 导入数据
//class SreImportDTO {};
//
//// 简单报表的查询DTO
//class SreExportSimpleQuery : public oatpp::DTO {
//
//    DTO_INIT(SreExportSimpleQuery, DTO)
//     API_DTO_FIELD_DEFAULT(String, startDate, ZH_WORDS_GETTER("Sre.query.startDate")); // 开始日期
//    API_DTO_FIELD_DEFAULT(String, endDate, ZH_WORDS_GETTER("Sre.query.endDate"));     // 结束日期
//    API_DTO_FIELD_DEFAULT(Int32, examineStatus, ZH_WORDS_GETTER("Sre.query.examineStatus")); // 审核状态
//};
//// 简单报表的响应 DTO
//class SreExportSimpleDTO : public oatpp::DTO {
//    DTO_INIT(SreExportSimpleDTO, DTO)
//    // 字段与销售退货单主表（sre）核心信息对齐
//    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("Sre.field.id"));         // 退货单ID
//    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("Sre.field.number")); // 单据编号
//    API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("Sre.field.customer")); // 客户
//    API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("Sre.field.time"));   // 单据时间
//    API_DTO_FIELD_DEFAULT(Int32, total, ZH_WORDS_GETTER("Sre.field.total"));  // 单据总金额
//    API_DTO_FIELD_DEFAULT(Int32, examine, ZH_WORDS_GETTER("Sre.field.examine")); // 审核状态（0未审核/1已审核）
//    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("Sre.field.data"));     // 备注信息
//};
//// 导出详细报表
//class SreExportDetailQuery : public oatpp::DTO {
//
//    DTO_INIT(SreExportDetailQuery, DTO)
//     API_DTO_FIELD_DEFAULT(String, orderNoLike, ZH_WORDS_GETTER("Sre.query.orderNoLike")); // 订单号模糊匹配
//    API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("Sre.query.customer"));       // 客户ID
//    API_DTO_FIELD_DEFAULT(Int32, examineStatus, ZH_WORDS_GETTER("Sre.query.examineStatus")); // 审核状态
//
//};
//// 详细报表的响应 DTO
//class SreExportDetailDTO : public oatpp::DTO {
//    DTO_INIT(SreExportDetailDTO, DTO)
//    // 销售退货单主表（sre）信息
//     API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("Sre.field.id"));         // 退货单ID
//    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("Sre.field.number")); // 单据编号
//    API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("Sre.field.customer")); // 客户
//    API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("Sre.field.time"));   // 单据时间
//    API_DTO_FIELD_DEFAULT(Int32, total, ZH_WORDS_GETTER("Sre.field.total"));  // 单据总金额
//    API_DTO_FIELD_DEFAULT(Int32, examine, ZH_WORDS_GETTER("Sre.field.examine")); // 审核状态
//    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("Sre.field.data"));     // 备注信息
//
//    // 2. 商品明细列表（复用你已有的 SreInfoItemDTO）
//    API_DTO_FIELD_DEFAULT(Vector<SreInfoItemDTO::Wrapper>, items, ZH_WORDS_GETTER("Sre.field.items"));// 商品明细列表
//};
//#include OATPP_CODEGEN_END(DTO)
//
//#endif 