#pragma once
#ifndef _INVENTORYBALANCEREPORTDTO_H
#define _INVENTORYBALANCEREPORTDTO_H
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
商品信息 DTO
包含商品的基础信息：名称、编号、规格、单位
*/
class InventoryGoodDTO : public oatpp::DTO {
  DTO_INIT(InventoryGoodDTO, DTO);

  // 商品名称
  DTO_FIELD(String, name);
  DTO_FIELD_INFO(name) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_name"); }

  // 商品编号
  DTO_FIELD(String, number);
  DTO_FIELD_INFO(number) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_number"); }

  // 规格型号
  DTO_FIELD(String, spec);
  DTO_FIELD_INFO(spec) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_spec"); }

  // 单位
  DTO_FIELD(String, unit);
  DTO_FIELD_INFO(unit) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_unit"); }
};

/*
仓库内库存详情 DTO
包含该仓库中该商品的成本价和数量
*/
class InventoryRoomInfoDTO : public oatpp::DTO {
	DTO_INIT(InventoryRoomInfoDTO, DTO);

	// 成本价（单价）
	DTO_FIELD(Float64, price);
	DTO_FIELD_INFO(price) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.room_info_price"); }

	// 数量
	DTO_FIELD(Float64, nums);
	DTO_FIELD_INFO(nums) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.room_info_nums"); }

	// 派生字段：单条记录的总成本 = price * nums
	DTO_FIELD(Float64, total_cost);
	DTO_FIELD_INFO(total_cost) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.total_cost"); }

};

/*
仓库信息 DTO
表示所属仓库（简要信息）
*/
class InventoryRoomDTO : public oatpp::DTO {
  DTO_INIT(InventoryRoomDTO, DTO);

  // 所属仓库名称或标识
  DTO_FIELD(String, warehouse);
  DTO_FIELD_INFO(warehouse) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.room_warehouse"); }
  
  // 仓库内的具体库存信息（价格、数量、总成本）
  DTO_FIELD(Object<InventoryRoomInfoDTO>, room_info);
  DTO_FIELD_INFO(room_info) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.room_info"); }


};





/*
库存结余报表 — 单条记录 DTO
组合商品信息、仓库信息和仓库内详情，并包含派生字段（成本计算与汇总）
*/
class InventoryBalanceReportDTO : public oatpp::DTO {
  DTO_INIT(InventoryBalanceReportDTO, DTO);

   // 商品名称
  DTO_FIELD(String, name);
  DTO_FIELD_INFO(name) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_name"); }

  // 商品编号
  DTO_FIELD(String, number);
  DTO_FIELD_INFO(number) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_number"); }

  // 规格型号
  DTO_FIELD(String, spec);
  DTO_FIELD_INFO(spec) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_spec"); }

  // 单位
  DTO_FIELD(String, unit);
  DTO_FIELD_INFO(unit) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.good_unit"); }

  // 仓库信息（嵌套）
  DTO_FIELD(Object<InventoryRoomDTO>, room);
  DTO_FIELD_INFO(room) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.room"); }

  // 派生汇总：汇总成本（用于分页或整表汇总）
  DTO_FIELD(Float64, summary_cost);
  DTO_FIELD_INFO(summary_cost) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.summary_cost"); }

  // 派生汇总：汇总数量（用于分页或整表汇总）
  DTO_FIELD(Float64, summary_nums);
  DTO_FIELD_INFO(summary_nums) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.summary_nums"); }

  // 派生汇总：汇总总成本（可能与 summary_cost 等价，保留以防不同语义）
  DTO_FIELD(Float64, summary_total_cost);
  DTO_FIELD_INFO(summary_total_cost) { info->description = ZH_WORDS_GETTER("inventory_balance_report.field.summary_total_cost"); }
};

/*
分页 DTO（用于返回分页结果）
*/
class InventoryBalanceReportPageDTO : public PageDTO<InventoryBalanceReportDTO::Wrapper> {
  DTO_INIT(InventoryBalanceReportPageDTO, PageDTO<InventoryBalanceReportDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // _INVENTORYBALANCEREPORTDTO_H
