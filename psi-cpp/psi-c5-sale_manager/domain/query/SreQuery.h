#pragma once

//销售退货单
#ifndef _SREQUERY_H_
#define _SREQUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售退货单列表（条件+分页）
class SreListQuery : public PageQuery {};

#include OATPP_CODEGEN_END(DTO)

#endif // !_SREQUERY_H_