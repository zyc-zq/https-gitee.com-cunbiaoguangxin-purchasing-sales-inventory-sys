#pragma once

//销售退货单
#ifndef _SREVO_H_
#define _SREVO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售退货单列表（条件+分页）
class SreListVO {};

// 获取指定销售退货单详情
class SreDetailVO {};

//导出数据返回文件流
//导入暂时不返回vo
//其他接口可复用上面两个接口

#include OATPP_CODEGEN_END(DTO)

#endif // !_SREVO_H_