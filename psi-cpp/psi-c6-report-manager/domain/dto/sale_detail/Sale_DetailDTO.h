#pragma once

#include"../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)
class Sale_DetailDTO :public oatpp::DTO
{
	DTO_INIT(Sale_DetailDTO, DTO);
	
	//单据类型
	API_DTO_FIELD_DEFAULT(String, type, ZH_WORDS_GETTER("Cus_State_OneDTO.type"));

	//所属组织
	API_DTO_FIELD_DEFAULT(String, belong, ZH_WORDS_GETTER("Cus_State_OneDTO.belong"));
	//客户
	API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("Cus_State_OneDTO.name"));
	//单据时间
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("Cus_State_OneDTO.time"));
	//单据编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("Cus_State_OneDTO.number"));
	//商品名称
	API_DTO_FIELD_DEFAULT(String, object, ZH_WORDS_GETTER("Cus_State_OneDTO.object"));
	//辅助类型
	API_DTO_FIELD_DEFAULT(String, assistant, ZH_WORDS_GETTER("Cus_State_OneDTO.assistant"));
	//仓库
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("Cus_State_OneDTO.warehouse"));
	//单价
	API_DTO_FIELD_DEFAULT(Float32, price, ZH_WORDS_GETTER("Cus_State_OneDTO.price"));
	//单位
	API_DTO_FIELD_DEFAULT(String,Unit, ZH_WORDS_GETTER("Cus_State_OneDTO.Unit"));
	//数量
	API_DTO_FIELD_DEFAULT(Int32, count, ZH_WORDS_GETTER("Cus_State_OneDTO.count"));
	//折扣额
	API_DTO_FIELD_DEFAULT(Float32, discount, ZH_WORDS_GETTER("Cus_State_OneDTO.discount"));
	//金额
	API_DTO_FIELD_DEFAULT(Float32, money, ZH_WORDS_GETTER("Cus_State_OneDTO.money"));
	//税额
	API_DTO_FIELD_DEFAULT(Float32,tex, ZH_WORDS_GETTER("Cus_State_OneDTO.tex"));
	//价税合计
	API_DTO_FIELD_DEFAULT(Float32, total, ZH_WORDS_GETTER("Cus_State_OneDTO.total"));
	//备注
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("Cus_State_OneDTO.data"));
};

class Sale_DetailPageDTO :public PageDTO<Sale_DetailDTO::Wrapper>
{
	DTO_INIT(Sale_DetailPageDTO, PageDTO<Sale_DetailDTO::Wrapper>);
};
#include OATPP_CODEGEN_END(DTO)