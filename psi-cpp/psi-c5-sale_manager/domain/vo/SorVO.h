#pragma once

//销售订单
#ifndef _SORVO_H_
#define _SORVO_H_

#include "../GlobalInclude.h"


#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售订单列表（条件+分页）
class SorListVO {};

// 获取指定销售订单详情
class SorDetailVO {};



//导出数据返回文件流
//导入暂时不返回vo
//其他接口可复用上面两个接口

#include OATPP_CODEGEN_END(DTO)

#endif // !_SORVO_H_