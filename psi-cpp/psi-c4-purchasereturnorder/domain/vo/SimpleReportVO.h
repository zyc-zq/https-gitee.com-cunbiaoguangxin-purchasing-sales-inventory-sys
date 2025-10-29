#pragma once
#ifndef _SIMPLEREPORT_VO_H_
#define _SIMPLEREPORT_VO_H_

#include "../GlobalInclude.h"
#include "domain/dto/SimpleReportDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)


/**
 * 示例分页显示JsonVO，用于响应给客户端的Json对象
 */
class SimpleReportJsonVO : public JsonVO<SimpleReportDTO::Wrapper> {
	DTO_INIT(SimpleReportJsonVO, JsonVO<SimpleReportDTO::Wrapper>);
};
#include OATPP_CODEGEN_END(DTO)

#endif // !_FILEVO_H_