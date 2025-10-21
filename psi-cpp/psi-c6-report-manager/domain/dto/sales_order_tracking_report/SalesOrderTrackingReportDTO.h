#pragma once
#ifndef _SAMPLE_DTO3_
#define _SAMPLE_DTO3_
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)


/*
销售订单跟踪表新增数据传输对象（一个对象所具有的所有字段）
*/
class SalesOrderTrackingReportDTO : public oatpp::DTO
{
	DTO_INIT(SalesOrderTrackingReportDTO, DTO);

	/*
		DTO_FIELD_INFO(sex) {
		info->description = ZH_WORDS_GETTER("sample.field.sex");
	}
	*/
	//1所属组织
	DTO_FIELD(String, frame);
	DTO_FIELD_INFO(frame) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.frame");
	}
	//2客户
	DTO_FIELD(String, customer);
	DTO_FIELD_INFO(customer) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.customer");
	}
	//3单据时间
	DTO_FIELD(String, time);
	DTO_FIELD_INFO(time) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.time");
	}
	//4单据编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.number");
	}
	//5商品名称
	DTO_FIELD(String, goods);
	DTO_FIELD_INFO(goods) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.goods");
	}
	//6辅助属性
	DTO_FIELD(String, attr);
	DTO_FIELD_INFO(attr) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.attr");
	}
	//7仓库
	DTO_FIELD(String, warehouse);
	DTO_FIELD_INFO(warehouse) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.warehouse");
	}
	//8单位
	DTO_FIELD(String, unit);
	DTO_FIELD_INFO(unit) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.unit");
	}
	//9单价
	DTO_FIELD(Int32, price);
	DTO_FIELD_INFO(price) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.price");
	}
	//10数量
	DTO_FIELD(Int32, nums);
	DTO_FIELD_INFO(nums) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.nums");
	}
	//11金额Int32够吗？
	DTO_FIELD(Int32, total);
	DTO_FIELD_INFO(total) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.total");
	}
	//12入库状态
	DTO_FIELD(Int32, state);
	DTO_FIELD_INFO(state) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.state");
	}
	//13未入库数量
	DTO_FIELD(Int32, unstocked_quantity);
	DTO_FIELD_INFO(unstocked_quantity) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.unstocked_quantity");
	}
	//14未入库金额Int32够吗？
	DTO_FIELD(Int32, unstocked_amount);
	DTO_FIELD_INFO(unstocked_amount) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sorifo.unstocked_amount");
	}
	//15到货日期
	DTO_FIELD(String, arrival);
	DTO_FIELD_INFO(arrival) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.arrival");
	}
	//16备注信息
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("sales_order_tracking_report.sor.data");
	}
};

/*
* 销售订单跟踪表传输对象
*/
class SalesOrderTrackingReportPageDTO : public PageDTO<SalesOrderTrackingReportDTO::Wrapper>
{
	DTO_INIT(SalesOrderTrackingReportPageDTO, PageDTO<SalesOrderTrackingReportDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_DTO_