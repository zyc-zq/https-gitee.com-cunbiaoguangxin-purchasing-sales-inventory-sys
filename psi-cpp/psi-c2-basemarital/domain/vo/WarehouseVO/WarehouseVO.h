#ifndef _WAREHOUSEVO_H_
#define _WAREHOUSEVO_H_

#include "GlobalInclude.h"
#include "dto/WarehouseDTO/WarehouseDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/*
* 仓库新增JsonVO，用于响应给客户端的Json对象
*/
class WarehouseAddJsonVO : public JsonVO<WarehouseAddDTO::Wrapper>
{
	DTO_INIT(WarehouseAddJsonVO, JsonVO<WarehouseAddDTO::Wrapper>);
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
