#pragma once
#ifndef _SAMPLE_DTO2_
#define _SAMPLE_DTO2_
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)


/*
其他收支明细表新增数据传输对象（一个对象所具有的所有字段）
*/
class OtherIncomeExpenseDetailsReportDTO : public oatpp::DTO
{
	DTO_INIT(OtherIncomeExpenseDetailsReportDTO, DTO);

	/*
		DTO_FIELD_INFO(sex) {
		info->description = ZH_WORDS_GETTER("sample.field.sex");
	}
	*/
	
	//1单据类型 0其他收入单 1其他支出单
	DTO_FIELD(Int32, type);
	DTO_FIELD_INFO(type) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.type");
	}
	//2所属组织
	DTO_FIELD(String, frame);
	DTO_FIELD_INFO(frame) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.frame");
	}
	//3往来单位
	DTO_FIELD(String, contact_unit);
	DTO_FIELD_INFO(contact_unit) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.contact_unit");
	}
	//4单据时间
	DTO_FIELD(String, time);
	DTO_FIELD_INFO(time) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.time");
	}
	//5单据编号
	DTO_FIELD(String, number);
	DTO_FIELD_INFO(number) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.number");
	}
	//6收支类别 有所有已有的收支类别供选择
	DTO_FIELD(Int32, iet);
	DTO_FIELD_INFO(iet) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioceinfo.iet");
	}
	//7收入Int32够吗改Int64？
	DTO_FIELD(Int64, ice_total);
	DTO_FIELD_INFO(ice_total) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.ice_total");
	}
	//8支出Int32够吗改Int64？
	DTO_FIELD(Int64, oce_total);
	DTO_FIELD_INFO(oce_total) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.oce_total");
	}
	//9结算账户
	DTO_FIELD(String, account);
	DTO_FIELD_INFO(account) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.account");
	}
	//10备注信息
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("other_income_expense_details_report.ioce.data");
	}

};

/*
* 其他收支明细表传输对象
*/
class OtherIncomeExpenseDetailsReportPageDTO : public PageDTO<OtherIncomeExpenseDetailsReportDTO::Wrapper>
{
	DTO_INIT(OtherIncomeExpenseDetailsReportPageDTO, PageDTO<OtherIncomeExpenseDetailsReportDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif //_SAMPLE_DTO_