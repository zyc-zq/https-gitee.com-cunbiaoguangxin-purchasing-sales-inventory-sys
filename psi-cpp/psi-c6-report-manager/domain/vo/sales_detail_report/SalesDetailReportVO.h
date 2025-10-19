#pragma once
#ifndef _SAMPLE_VO_
#define _SAMPLE_VO_

#include "../../GlobalInclude.h"
#include "../../dto/sales_detail_report/SalesDetailReportDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
销售明细表jsonvo，用于响应给客户端的Json对象
*/
class SalesDetailReportVO : public JsonVO<SalesDetailReportDTO::Wrapper>
{
	DTO_INIT(SalesDetailReportVO, JsonVO<SalesDetailReportDTO::Wrapper>);
};

/*
销售明细表分页jsonvo，用于响应给客户端的Json对象
*/
class SalesDetailReportPageVO : public JsonVO<SalesDetailReportPageDTO::Wrapper>
{
	DTO_INIT(SalesDetailReportPageVO, JsonVO<SalesDetailReportPageDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_VO_