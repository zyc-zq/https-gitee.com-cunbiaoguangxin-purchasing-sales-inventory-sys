#pragma once

//销售订单

#ifndef _SORDTO_H_
#define _SORDTO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

//获取销售订单列表（条件+分页）
class SorListDTO {};

//获取指定销售订单详情
class SorDetailDTO {};  

// 新增销售订单
class SorCreateDTO {};

// 修改销售订单
class SorUpdateDTO {};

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


// 导入数据
class SorImportDTO {};

// 导出简单报表（可选，有时直接用文件流）
class SorExportSimpleDTO {};

// 导出详细报表（可选，有时直接用文件流）
class SorExportDetailDTO {};

// 获取生成销售单数据
class SorGenerateSalesDTO {};

// 获取生成采购订单数据
class SorGeneratePurchaseDTO {};

#include OATPP_CODEGEN_END(DTO)

#endif 