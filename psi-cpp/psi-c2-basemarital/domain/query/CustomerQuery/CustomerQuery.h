#ifndef _CUSTOMER_QUERY
#define _CUSTOMER_QUERY

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 示例分页查询对象,@快乐五香蛋
 */
class CustomerQuery : public PageQuery
{
	DTO_INIT(CustomerQuery, PageQuery);
	// 顾客ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("cus.field.id"));
};

#include OATPP_CODEGEN_END(DTO)
#endif // !_CUSTOMER_QUERY