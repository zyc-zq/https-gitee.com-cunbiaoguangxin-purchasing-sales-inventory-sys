#pragma once

//销售单

#ifndef _SELLDTO_H_
#define _SELLDTO_H_

#include "../GlobalInclude.h"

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
class SellUpdateDTO {};

// 核对/反核对（支持批量）
class SellCheckDTO {};

// 审核/反审核（支持批量）
class SellAuditDTO {};

// 导入数据
class SellImportDTO {};

// 导出简单报表
class SellExportSimpleDTO {};

// 导出详细报表
class SellExportDetailDTO {};

#include OATPP_CODEGEN_END(DTO)

#endif 