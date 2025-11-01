#pragma once
/*
 * 销售退货单主表 Service（仅声明，不含实现）
 */

#include "domain/GlobalInclude.h"
#include "oatpp/core/Types.hpp"

 // DTO
#include "domain/dto/SaleReturnOrderDTO.h"                               
// DAO
#include "dao/SreDAO/SreDAO.h"   
#include "dao/SrebillDAO/SrebillDAO.h"   

//DO
#include"domain/do/SreDO.h"

class SreService {
public:
	/**
	 * 删除销售退货单
	 * @param id 退货单ID
	 * @return 删除成功返回true，失败返回false
	 */
	bool removeSaleReturnOrder(const std::string& id);
};