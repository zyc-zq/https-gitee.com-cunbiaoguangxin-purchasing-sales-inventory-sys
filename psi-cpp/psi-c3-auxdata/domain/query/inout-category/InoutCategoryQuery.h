/*
	负责人：绿皮怪
	时间：2025.10.20
*/
#ifndef _INOUTCATEGORY_QUERY_
#define _INOUTCATEGORY_QUERY_

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 收支类别-分页查询对象
 */
class InoutCategoryQuery : public PageQuery
{
	DTO_INIT(InoutCategoryQuery, PageQuery);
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
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_INOUTCATEGORY_QUERY_