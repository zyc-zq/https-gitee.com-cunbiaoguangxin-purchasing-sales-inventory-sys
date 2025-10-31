#ifndef _SOR_DAO_
#define _SOR_DAO_

#include "BaseDAO.h"
#include "domain/do/SorDO.h"  // 数据库
#include "SorMapper.h"  // 映射
#include "domain/query/SaleOrderListQuery.h" // 查询参数
#include"domain/dto/SaleOrderListDTO.h"
#include"domain/do/SorDO.h"
#include"id/UuidFacade.h"

class SorDAO : public BaseDAO {
public:
	//导入数据
	bool importData(const PayloadDTO& payload,const SorImportDTO::Wrapper& dto);
};

#endif