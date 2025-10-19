#pragma once

//销售退货单

#ifndef _SREDTO_H_
#define _SREDTO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售退货单列表（条件+分页）
class SreListDTO {};

// 获取指定销售退货单详情
class SreDetailDTO {};

// 新增销售退货单
class SreCreateDTO {};

// 删除销售退货单（支持批量）
class SreDeleteDTO {};

// 修改销售退货单
class SreUpdateDTO {};

// 核对/反核对（支持批量）
class SreCheckDTO {};

// 审核/反审核（支持批量）
class SreAuditDTO {};

// 导入数据
class SreImportDTO {};

// 导出简单报表
class SreExportSimpleDTO {};

// 导出详细报表
class SreExportDetailDTO {};

#include OATPP_CODEGEN_END(DTO)

#endif 