#pragma once

//销售订单

#ifndef _SORDTO_H_
#define _SORDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

//获取销售订单列表（条件+分页）
class SorListDTO {};

//获取指定销售订单详情
class SorDetailDTO {};  

// 新增销售订单
class SorCreateDTO {};

// 修改销售订单
class SorUpdateDTO : public oatpp::DTO {
	DTO_INIT(SorUpdateDTO, DTO);
	// 销售订单编号
	API_DTO_FIELD_DEFAULT(
		String, id, ZH_WORDS_GETTER("sor.update.id")
	);
};

// 删除销售订单（支持批量）
class SorDeleteDTO {};

// 审核/反审核（支持批量）
class SorAuditDTO {};

// 导入数据
class SorImportDTO {};

// 导出简单报表（可选，有时直接用文件流）
class SorExportSimpleDTO : public SorUpdateDTO {
	DTO_INIT(SorExportSimpleDTO, DTO);
};

// 导出详细报表（可选，有时直接用文件流）
class SorExportDetailDTO : public SorUpdateDTO{
	DTO_INIT(SorExportDetailDTO, DTO);
};

// 获取生成销售单数据
class SorGenerateSalesDTO {};

// 获取生成采购订单数据
class SorGeneratePurchaseDTO {};

#include OATPP_CODEGEN_END(DTO)

#endif 