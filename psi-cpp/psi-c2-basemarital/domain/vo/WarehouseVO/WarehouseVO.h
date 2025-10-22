#ifndef _WAREHOUSEVO_H_
#define _WAREHOUSEVO_H_

#include "GlobalInclude.h"
#include "dto/WarehouseDTO/WarehouseDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
* 新增仓库JsonVO，用于响应给客户端的Json对象
*/
class WarehouseAddJsonVO : public JsonVO<WarehouseAddDTO::Wrapper>
{
	DTO_INIT(WarehouseAddJsonVO, JsonVO<WarehouseAddDTO::Wrapper>);

	// 仓库唯一id(新增之后需要把id添加上去一起返回给前端，前端才方便展示和修改)
	API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("ware.field.id"), true);
};

/*
* 仓库详情JsonVO，用于响应给客户端的Json对象
*/
class WarehouseDetailJsonVO : public JsonVO<WarehouseDetailDTO::Wrapper>
{
	DTO_INIT(WarehouseDetailJsonVO, JsonVO<WarehouseDetailDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif
