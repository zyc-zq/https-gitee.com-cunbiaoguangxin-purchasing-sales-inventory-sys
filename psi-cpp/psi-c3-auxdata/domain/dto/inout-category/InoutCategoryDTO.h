/*
	负责人：绿皮怪
	时间：2025.10.20
*/
#ifndef _INOUTCATEGORY_DTO_
#define _INOUTCATEGORY_DTO_
#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 收支类别-新增数据传输对象
 */
class InoutCategoryAddDTO: public oatpp::DTO
{
	DTO_INIT(InoutCategoryAddDTO, DTO);
	// 类别名称
	DTO_FIELD(String, name);
	DTO_FIELD_INFO(name) {
		info->description = ZH_WORDS_GETTER("inoutCategory.field.name");
	}
	// 收支类型
	DTO_FIELD(Int32, type);
	DTO_FIELD_INFO(type) {
		info->description = ZH_WORDS_GETTER("inoutCategory.field.type");
	}
	// 类别排序
	DTO_FIELD(Int32, sort);
	DTO_FIELD_INFO(sort) {
		info->description = ZH_WORDS_GETTER("inoutCategory.field.sort");
	}
	// 备注信息
	DTO_FIELD(String, data);
	DTO_FIELD_INFO(data) {
		info->description = ZH_WORDS_GETTER("inoutCategory.field.data");
	}
	// 关联一个PayloadDTO负载数据对象
	CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);
};

/**
 * 收支类别-传输修改数据对象
 */
class InoutCategoryDTO : public InoutCategoryAddDTO
{
	DTO_INIT(InoutCategoryDTO, InoutCategoryAddDTO);
	// 编号
	DTO_FIELD(Int32, id);
	DTO_FIELD_INFO(id) {
		info->description = ZH_WORDS_GETTER("inoutCategory.field.id");
	}
};

/**
 * 收支类别-传输对象
 */
class InoutCategoryPutDTO : public PageDTO<InoutCategoryDTO::Wrapper>
{
	DTO_INIT(InoutCategoryPutDTO, PageDTO<InoutCategoryDTO::Wrapper>);
};

/**
 * 收支类别-分页传输对象
 */
class InoutCategoryPageDTO : public PageDTO<InoutCategoryDTO::Wrapper>
{
	DTO_INIT(InoutCategoryPageDTO, PageDTO<InoutCategoryDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_INOUTCATEGORY_DTO_