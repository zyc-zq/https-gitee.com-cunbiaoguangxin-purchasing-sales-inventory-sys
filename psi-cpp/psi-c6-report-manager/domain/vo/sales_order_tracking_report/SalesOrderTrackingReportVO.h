#pragma once
#ifndef _SAMPLE_VO3_
#define _SAMPLE_VO3_

#include "../../GlobalInclude.h"
#include "../../dto/sales_order_tracking_report/SalesOrderTrackingReportDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
销售订单跟踪表显示JsonVO，用于响应给客户端的Json对象
*/
class SalesOrderTrackingReportVO : public JsonVO<SalesOrderTrackingReportDTO::Wrapper>
{
	DTO_INIT(SalesOrderTrackingReportVO, JsonVO<SalesOrderTrackingReportDTO::Wrapper>);
};

/*
销售订单跟踪表分页显示JsonVO，用于响应给客户端的Json对象
*/
class SalesOrderTrackingReportPageVO : public JsonVO<SalesOrderTrackingReportPageDTO::Wrapper>
{
	DTO_INIT(SalesOrderTrackingReportPageVO, JsonVO<SalesOrderTrackingReportPageDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_VO_