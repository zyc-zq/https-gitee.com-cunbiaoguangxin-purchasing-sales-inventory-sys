#pragma once

#ifndef _BRE_INFO_DO_
#define _BRE_INFO_DO_

#include "oatpp/core/macro/codegen.hpp"
#include "oatpp/core/Types.hpp"
#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 采购退货信息数据对象
 */
class BreInfoDO : public oatpp::DTO
{
	// 初始化
	DTO_INIT(BreInfoDO, DTO);

	// TODO: 等待用户输入字段定义
};

#include OATPP_CODEGEN_END(DTO)

#endif // _BRE_INFO_DO_