#pragma once

//销售订单
#ifndef _SORQUERY_H_
#define _SORQUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售订单列表（条件+分页）
class SorListQuery : public PageQuery {};

#include OATPP_CODEGEN_END(DTO)

#endif // !_SORQUERY_H_