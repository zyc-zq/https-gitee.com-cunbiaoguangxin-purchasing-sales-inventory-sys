#pragma once

#ifndef _SALEORDERLISTDTO_H_
#define _SALEORDERLISTDTO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

//销售订单列表数据传输模型
class SaleOrderListDTO : public oatpp::DTO {
	DTO_INIT(SaleOrderListDTO, DTO);
	//
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("saleOrder.field.frame"));
	//
	API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("saleOrder.field.customer"));
	//
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("saleOrder.field.time"));
	//
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("saleOrder.field.number"));
	//
	API_DTO_FIELD_DEFAULT(String, total, ZH_WORDS_GETTER("saleOrder.field.total"));
	//
	API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("saleOrder.field.actual"));
	//
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("saleOrder.field.people"));
	//
	API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("saleOrder.field.arrival"));
	//
	API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("saleOrder.field.logistics"));
	//
	API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("saleOrder.field.file"));
	//
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("saleOrder.field.data"));
	//
	API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("saleOrder.field.more"));
	//
	API_DTO_FIELD_DEFAULT(Int8, examine, ZH_WORDS_GETTER("saleOrder.field.examine"));
	//
	API_DTO_FIELD_DEFAULT(Int8, state, ZH_WORDS_GETTER("saleOrder.field.state"));
	//
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("saleOrder.field.user"));
};

//销售订单列表分页数据传输模型
class SaleOrderListPageDTO : public PageDTO< SaleOrderListDTO::Wrapper>{
	DTO_INIT(SaleOrderListPageDTO, PageDTO< SaleOrderListDTO::Wrapper>)
};

//销售订单新增数据传输模型
class SaleOrderAddDTO : public oatpp::DTO {
	DTO_INIT(SaleOrderAddDTO, DTO);
	//
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("saleOrder.field.frame"), true);
	//
	API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("saleOrder.field.customer"), true);
	//
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("saleOrder.field.time"), true);
	//
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("saleOrder.field.number"), true);
	//
	API_DTO_FIELD_DEFAULT(String, total, ZH_WORDS_GETTER("saleOrder.field.total"), true);
	//
	API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("saleOrder.field.actual"), true);
	//
	API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("saleOrder.field.arrival"), true);
	//
	API_DTO_FIELD_DEFAULT(Int8, examine, ZH_WORDS_GETTER("saleOrder.field.examine"), true);
	//
	API_DTO_FIELD_DEFAULT(Int8, state, ZH_WORDS_GETTER("saleOrder.field.state"), true);
	//
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("saleOrder.field.user"), true);
};

//销售订单详情数据传输模型
class SaleOrderDetailDTO : public SaleOrderAddDTO {
	DTO_INIT(SaleOrderDetailDTO, SaleOrderAddDTO);
	//
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("saleOrder.field.id"));
};

/*
	销售订单新增数据传输模型
*/
class addSO_by_saleDTO : public oatpp::DTO
{
	DTO_INIT(addSO_by_saleDTO, DTO);
};

/*
	通过现有销售订单生成采购订单的模型
*/
class addPO_by_saleDTO : public oatpp::DTO
{
	DTO_INIT(addPO_by_saleDTO, DTO);

	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("PO.field.name"));
};

// 删除销售订单（支持批量）
class SorDeleteDTO :public oatpp::DTO {
	DTO_INIT(SorDeleteDTO, DTO);

	// 订单ID列表
	DTO_FIELD(List<String>, orderIds);
	DTO_FIELD_INFO(orderIds) {
		//	info->description = "要删除的订单ID列表";
		info->required = true;
	}
};

// 审核/反审核（支持批量）
class SorAuditDTO :public oatpp::DTO {
	DTO_INIT(SorAuditDTO, DTO);
	// 订单ID列表
	DTO_FIELD(List<String>, orderIds);
	DTO_FIELD_INFO(orderIds) {
		//    info->description = "要审核/反审核的订单ID列表";
		info->required = true;
	}

	// 审核备注（可选）
	DTO_FIELD(String, auditRemark);
	DTO_FIELD_INFO(auditRemark) {
		//    info->description = "审核备注信息";
	}
};

// 修改销售订单
class SorUpdateDTO : public oatpp::DTO {
	DTO_INIT(SorUpdateDTO, DTO);
	// 销售订单编号
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("saleOrder.field.id"));
	API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("saleOrder.field.customer"));
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("saleOrder.field.time"));
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("saleOrder.field.data"));     // 备注信息（可选修改）
	API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("saleOrder.field.logistics")); // 物流信息（可选修改）
	API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("saleOrder.field.file"));
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("saleOrder.field.people"));
	API_DTO_FIELD_DEFAULT(String, actual, ZH_WORDS_GETTER("saleOrder.field.actual"));
	API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("saleOrder.field.arrival"));
	API_DTO_FIELD_REQUIRE(
		Int32, price, ZH_WORDS_GETTER("saleOrder.field.price"), false
	);
	API_DTO_FIELD_REQUIRE(
		Int32, amount, ZH_WORDS_GETTER("saleOrder.field.amount"), false
	);
	API_DTO_FIELD_REQUIRE(
		String, extraInformation, ZH_WORDS_GETTER("saleOrder.field.extraInfo"), false
	);
};

// 简单报表的查询DTO
class SorExportSimpleQuery : public oatpp::DTO {
	DTO_INIT(SorExportSimpleQuery, DTO);
	DTO_FIELD(String, startDate);
	DTO_FIELD(String, endDate);
};

// 导出简单报表（可选，有时直接用文件流）
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("saleOrder.field.frame"));
	API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("saleOrder.field.customer"));
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("saleOrder.field.time"));
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("saleOrder.field.number"));
	API_DTO_FIELD_DEFAULT(String, total, ZH_WORDS_GETTER("saleOrder.field.total"));
	API_DTO_FIELD_DEFAULT(String, actual, ZH_WORDS_GETTER("saleOrder.field.actual"));
	API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("saleOrder.field.arrival"));
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("saleOrder.field.people"));
	API_DTO_FIELD_DEFAULT(String, examine, ZH_WORDS_GETTER("saleOrder.field.examine"));
	API_DTO_FIELD_DEFAULT(String, state, ZH_WORDS_GETTER("saleOrder.field.state"));
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("saleOrder.field.user"));
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("saleOrder.field.data"));
};

class SorExportDetailQuery : public oatpp::DTO {
	DTO_INIT(SorExportDetailQuery, DTO);
	API_DTO_FIELD_REQUIRE(String, orderNoLike, ZH_WORDS_GETTER("saleOrder.field.id"), true);
};

// 详细报表的每一项DTO
class SorExportDetailItemDTO : public oatpp::DTO {
	DTO_INIT(SorExportDetailItemDTO, DTO);
	DTO_FIELD(String, goodsName);
	DTO_FIELD(String, spec);
	DTO_FIELD(String, attr);
	DTO_FIELD(String, unit);
	DTO_FIELD(String, warehouse);
	DTO_FIELD(Int32, price);
	DTO_FIELD(Int32, nums);
	DTO_FIELD(Int32, handle);
	DTO_FIELD(Int32, discount);
	DTO_FIELD(Int32, dsc);
	DTO_FIELD(Int32, total);
	DTO_FIELD(String, data);
};

// 导出详细报表（可选，有时直接用文件流）
class SorExportDetailDTO : public oatpp::DTO {
	DTO_INIT(SorExportDetailDTO, DTO);
	DTO_FIELD(String, customer);
	DTO_FIELD(String, time);
	DTO_FIELD(String, number);
	DTO_FIELD(String, total);
	DTO_FIELD(String, actual);
	DTO_FIELD(String, people);
	DTO_FIELD(String, arrival);
	DTO_FIELD(String, logistics);
	DTO_FIELD(String, data);
	DTO_FIELD(Vector<SorExportDetailItemDTO::Wrapper>, items);
};

// 导入数据
class SorImportDTO : public oatpp::DTO {

	DTO_INIT(SorImportDTO, DTO)
    DTO_FIELD(Int32, frame);                       // 所属组织
	DTO_FIELD(Int32, customer);                    // 客户
	DTO_FIELD(Int32, time);                        // 单据时间
	DTO_FIELD(String, number);                     // 单据编号
	DTO_FIELD(Float64, total);                     // 单据金额
	DTO_FIELD(Float64, actual);                    // 实际金额
	DTO_FIELD(Int32, people);                      // 关联人员
	DTO_FIELD(Int32, arrival);                     // 到货日期
	DTO_FIELD(String, logistics);                  // 物流信息
	DTO_FIELD(String, file);                       // 单据附件
	DTO_FIELD(String, data);                       // 备注信息
	DTO_FIELD(String, more);                       // 扩展信息
	DTO_FIELD(Int8, examine);                      // 审核状态[0:未审核|1:已审核]
	DTO_FIELD(Int8, state);                        // 出库状态[0:未出库|1:部分出库|2:已出库|3:关闭]
	DTO_FIELD(Int32, user);                        // 制单人
};

#include OATPP_CODEGEN_END(DTO)

#endif
