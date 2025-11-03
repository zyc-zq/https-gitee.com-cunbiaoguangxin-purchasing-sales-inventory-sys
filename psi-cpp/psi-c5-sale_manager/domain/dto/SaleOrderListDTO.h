#pragma once

#ifndef _SALEORDERLISTDTO_H_
#define _SALEORDERLISTDTO_H_

#include "../GlobalInclude.h"
#include "GoodsDTO.h"
#include OATPP_CODEGEN_BEGIN(DTO)

//商品与销售订单详情的联表类型
class SaleInfoGoodsDTO : public oatpp::DTO {
	DTO_INIT(SaleInfoGoodsDTO, DTO);
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("goods.field.name"));
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("goods.field.number"));
	API_DTO_FIELD_DEFAULT(String, spec, ZH_WORDS_GETTER("goods.field.spec"));

	API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("saleOrder.field.goods"));
	API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("saleOrder.field.attr"));
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("saleOrder.field.unit"));
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("saleOrder.field.warehouse"));
	API_DTO_FIELD_DEFAULT(Float64, price, ZH_WORDS_GETTER("saleOrder.field.price"));
	API_DTO_FIELD_DEFAULT(Int32, nums, ZH_WORDS_GETTER("saleOrder.field.nums"));
	API_DTO_FIELD_DEFAULT(Float64, discount, ZH_WORDS_GETTER("saleOrder.field.discount"));
	API_DTO_FIELD_DEFAULT(Float64, dsc, ZH_WORDS_GETTER("saleOrder.field.dsc"));
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("saleOrder.field.total"));
	API_DTO_FIELD_DEFAULT(Float64, tat, ZH_WORDS_GETTER("saleOrder.field.tat"));
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("saleOrder.field.data"));
	//没有出库数量
};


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
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("saleOrder.field.total"));
	//
	API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("saleOrder.field.actual"));
	//
	API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("saleOrder.field.arrival"));
	//
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("saleOrder.field.people"));
	//
	//API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("saleOrder.field.file"));
	//
	API_DTO_FIELD_DEFAULT(Int8, examine, ZH_WORDS_GETTER("saleOrder.field.examine"));
	//
	API_DTO_FIELD_DEFAULT(Int8, state, ZH_WORDS_GETTER("saleOrder.field.state"));
	//
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("saleOrder.field.user"));
    //
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("saleOrder.field.data"));
	//
	API_DTO_FIELD_DEFAULT(String, fileUrl, ZH_WORDS_GETTER("salOrder.field.file"));
};

//销售订单列表分页数据传输模型
class SaleOrderListPageDTO : public PageDTO< SaleOrderListDTO::Wrapper>{
	DTO_INIT(SaleOrderListPageDTO, PageDTO< SaleOrderListDTO::Wrapper>)
};

//销售订单新增数据传输模型
class SaleOrderAddDTO : public oatpp::DTO {
	DTO_INIT(SaleOrderAddDTO, DTO);
	//
	API_DTO_FIELD_DEFAULT(String, customer, ZH_WORDS_GETTER("saleOrder.field.customer"));
	//
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("saleOrder.field.time"));
	//
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("saleOrder.field.number"));
	//
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("saleOrder.field.total"));
	//
	API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("saleOrder.field.actual"));
	//
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("saleOrder.field.people"));
	//
	API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("saleOrder.field.arrival"));
	//
	API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("saleOrder.field.logistics"));
	//
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("saleOrder.field.data"));

	API_DTO_FIELD_DEFAULT(Int32, examine, ZH_WORDS_GETTER("saleOrder.field.examine"));

	API_DTO_FIELD_DEFAULT(Int32, state, ZH_WORDS_GETTER("saleOrder.field.state"));

	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("saleOrder.field.user"));
	//销售订单详情与商品联表字段
	API_DTO_FIELD_DEFAULT(oatpp::List<SaleInfoGoodsDTO::Wrapper>, goodses, ZH_WORDS_GETTER("saleOrder.field.goodses"));
};


//销售订单详情数据传输模型
class SaleOrderDetailDTO : public SaleOrderListDTO {
	DTO_INIT(SaleOrderDetailDTO, SaleOrderListDTO);
	//销售订单字段
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("saleOrder.field.id"));
	//销售订单详情与商品联表字段
	API_DTO_FIELD_DEFAULT(oatpp::List<SaleInfoGoodsDTO::Wrapper>, goodses, ZH_WORDS_GETTER("saleOrder.field.goodses"));
	//
	
public:
	SaleOrderDetailDTO() {
		goodses = {};
	}
};

/*
	通过现有销售订单生成销售单的模型
*/
class SellGenerateDTO : public oatpp::DTO
{
	DTO_INIT(SellGenerateDTO, DTO);
	/*
		这个功能并不需要完整的销售订单，因为生成的也不是完整销售单
		输入的是销售订单详情表数据（在前端展示的数据）
	*/
	// PID
	API_DTO_FIELD_DEFAULT(String, pid, ZH_WORDS_GETTER("SorInfo.field.pid"));
	// 所属商品
	API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("SorInfo.field.goods"));
	// 单位
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("SorInfo.field.unit"));
	// 仓库
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("SorInfo.field.warehouse"));
	// 单价
	API_DTO_FIELD_DEFAULT(Float64, price, ZH_WORDS_GETTER("SorInfo.field.price"));
	// 数量
	API_DTO_FIELD_DEFAULT(Float64, nums, ZH_WORDS_GETTER("SorInfo.field.nums"));
	// 金额
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("SorInfo.field.total"));
	//
	
};

/*
	通过现有销售订单生成采购订单的模型
*/
class PurchaseGenerateDTO : public oatpp::DTO
{
	DTO_INIT(PurchaseGenerateDTO, DTO);

	/*
		这个功能并不需要完整的销售订单，因为生成的也不是完整销售单
		输入的是销售订单详情表数据（在前端展示的数据）
	*/
	// PID
	API_DTO_FIELD_DEFAULT(String, pid, ZH_WORDS_GETTER("SorInfo.field.pid"));
	// 所属商品
	API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("SorInfo.field.goods"));
	// 单位
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("SorInfo.field.unit"));
	// 仓库
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("SorInfo.field.warehouse"));
	// 单价
	API_DTO_FIELD_DEFAULT(Float64, price, ZH_WORDS_GETTER("SorInfo.field.price"));
	// 数量
	API_DTO_FIELD_DEFAULT(Float64, nums, ZH_WORDS_GETTER("SorInfo.field.nums"));
	// 金额
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("SorInfo.field.total"));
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
		String, id, ZH_WORDS_GETTER("saleOrder.field.id")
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
