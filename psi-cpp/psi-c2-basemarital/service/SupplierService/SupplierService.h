#pragma once
#ifndef _SUPLIER_SERVICE_H
#define _SUPLIER_SERVICE_H
#include "../../domain/dto/SupplierDTO/SupplierDTO.h"
#include "../../domain/query/SupplierQuery/SupplierQuery.h"
#include "../../domain/vo/SupplierVO/SupplierVO.h"
#include "../../domain/do/SupplierDO.h"

class SupplierService
{
public:
	// 分页查询供应商列表
	SupplierListPageDTO::Wrapper listSuppliers(const SupplierQuery::Wrapper& query);

	// 根据名称查询供应商详情
	SupplierDetailDTO::Wrapper getSupplierDetail(const oatpp::String& name);
};

#endif
