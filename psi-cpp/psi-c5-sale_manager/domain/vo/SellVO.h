 #pragma once

//销售单
#ifndef _SELLVO_H_
#define _SELLVO_H_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售单列表（条件+分页）
class SellListVO {};

// 获取指定销售单详情
class SellDetailVO {};

//导出数据返回文件流
//导入暂时不返回vo
//其他接口可复用上面两个接口

#include OATPP_CODEGEN_END(DTO)

#endif // !_SELLVO_H_