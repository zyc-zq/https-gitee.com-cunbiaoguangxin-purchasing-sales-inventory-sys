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
	通过现有销售订单生成销售单订单的模型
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
	API_DTO_FIELD_DEFAULT(
		String, id, ZH_WORDS_GETTER("saleOrder.update.id")
	);
};

// 导出简单报表（可选，有时直接用文件流）
class SorExportSimpleDTO : public SorUpdateDTO {
	DTO_INIT(SorExportSimpleDTO, DTO);
};

// 导出详细报表（可选，有时直接用文件流）
class SorExportDetailDTO : public SorUpdateDTO {
	DTO_INIT(SorExportDetailDTO, DTO);
};

#include OATPP_CODEGEN_END(DTO)

#endif
