#ifndef _WAREHOUSEDTO_H_
#define _WAREHOUSEDTO_H_

#include "GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
* 仓库新增数据传输模型
*/
class WarehouseAddDTO : public oatpp::DTO
{
	DTO_INIT(WarehouseAddDTO, DTO);
	// 仓库名称
	API_DTO_FIELD_REQUIRE(String, name, ZH_WORDS_GETTER("ware.field.name"),true);
	// 仓库编号
	API_DTO_FIELD_REQUIRE(String, number, ZH_WORDS_GETTER("ware.field.number"),true);
	// 仓库所属组织
	API_DTO_FIELD_REQUIRE(String, frame, ZH_WORDS_GETTER("ware.field.frame"),true);
	// 仓库联系人员
	API_DTO_FIELD_REQUIRE(String, contacts, ZH_WORDS_GETTER("ware.field.contacts"),false);
	// 仓库联系电话
	API_DTO_FIELD_REQUIRE(String, tel, ZH_WORDS_GETTER("ware.field.tel"),false);
	// 仓库地址
	API_DTO_FIELD_REQUIRE(String, add, ZH_WORDS_GETTER("ware.field.add"),false);
	// 仓库备注信息
	API_DTO_FIELD_REQUIRE(String, data, ZH_WORDS_GETTER("ware.field.data"),false);
};

/*
* 仓库详情数据传输模型
*/
class WarehouseDetailDTO : public WarehouseAddDTO
{
	DTO_INIT(WarehouseDetailDTO, DTO);
	// 仓库唯一id
	API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("ware.field.id"),true); 
};

#include OATPP_CODEGEN_END(DTO)

#endif 