#pragma once

//销售单

#ifndef _SELLQUERY_H_
#define _SELLQUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h" 

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售单列表（条件+分页）
class SellListQuery : public PageQuery {};


#include OATPP_CODEGEN_END(DTO)

#endif // !_SELLQUERY_H_