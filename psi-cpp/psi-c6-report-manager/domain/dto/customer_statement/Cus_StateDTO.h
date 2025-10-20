#ifndef _CUS_STATEDTO_H_
#define _CUS_STATEDTO_H_

#include "../../GlobalInclude.h"
#include"domain/query/PageQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)
class Cus_State_OneDTO :public oatpp::DTO			//隐藏明细DTO
{
	DTO_INIT(Cus_State_OneDTO, DTO);

	//单据类型  type
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("Cus_State_OneDTO.type"));
	//所属组织  frame
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("Cus_State_OneDTO.frame"));
	//单据时间  time
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("Cus_State_OneDTO.time"));
	//单据编号  number
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("Cus_State_OneDTO.number"));
	//单据金额  total
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("Cus_State_OneDTO.total"));
	//优惠金额
	API_DTO_FIELD_DEFAULT(Float64, discount, ZH_WORDS_GETTER("Cus_State_OneDTO.discount"));
	//应收金额
	API_DTO_FIELD_DEFAULT(Float64, account, ZH_WORDS_GETTER("Cus_State_OneDTO.account"));
	//实收金额
	API_DTO_FIELD_DEFAULT(Float64, money, ZH_WORDS_GETTER("Cus_State_OneDTO.money"));
	//备注  data
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("Cus_State_OneDTO.data"));
};
class Cus_State_AllDTO :public Cus_State_OneDTO			//明确明细DTO
{
	DTO_INIT(Cus_State_AllDTO, Cus_State_OneDTO);
	//名称
	API_DTO_FIELD_DEFAULT(String, all_name, ZH_WORDS_GETTER("Cus_State_AllDTO.all_name"));
	//属性
	API_DTO_FIELD_DEFAULT(String, all_from, ZH_WORDS_GETTER("Cus_State_AllDTO.all_from"));
	//单位
	API_DTO_FIELD_DEFAULT(String, all_dept, ZH_WORDS_GETTER("Cus_State_AllDTO.all_dept"));
	//数量
	API_DTO_FIELD_DEFAULT(String, all_count, ZH_WORDS_GETTER("Cus_State_AllDTO.all_count"));
	//折扣额
	API_DTO_FIELD_DEFAULT(String, all_discount, ZH_WORDS_GETTER("Cus_State_AllDTO.all_discount"));
	//金额
	API_DTO_FIELD_DEFAULT(String, all_money, ZH_WORDS_GETTER("Cus_State_AllDTO.all_money"));
	//税额
	API_DTO_FIELD_DEFAULT(String, all_tex, ZH_WORDS_GETTER("Cus_State_AllDTO.all_tex"));
	//价税合计
	API_DTO_FIELD_DEFAULT(String, all_total, ZH_WORDS_GETTER("Cus_State_AllDTO.all_total"));
};

class Cus_State_AllpageDTO :public PageDTO<Cus_State_AllDTO::Wrapper>
{
	DTO_INIT(Cus_State_AllpageDTO, PageDTO<Cus_State_AllDTO::Wrapper>);
};
#include OATPP_CODEGEN_END(DTO)
#endif