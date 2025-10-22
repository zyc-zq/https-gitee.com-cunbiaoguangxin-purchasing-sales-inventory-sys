#pragma once

#ifndef _SALEORDERLISTQUERY_H_
#define _SALEORDERLISTQUERY_H_

#include"../GlobalInclude.h"
#include"domain/query/PageQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)

class SaleOrderListQuery : public PageQuery{
	DTO_INIT(SaleOrderListQuery, PageQuery);
};

#include OATPP_CODEGEN_END(DTO)

#endif