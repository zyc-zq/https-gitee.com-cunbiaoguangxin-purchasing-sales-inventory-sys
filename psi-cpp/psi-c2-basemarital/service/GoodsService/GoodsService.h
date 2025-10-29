#pragma once

#ifndef _GOODS_SERVICE_
#define _GOODS_SERVICE_
#include "domain/vo/GoodsVO/GoodsVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/dto/GoodsDTO/GoodsDTO.h"
#include "domain/do/GoodsDO.h"
#include "dao/GoodsDAO/GoodsDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"

class GoodsService
{
public:
	// 保存商品
	std::string saveGoods(const GoodsAddDTO::Wrapper& dto);
	// 修改商品
	bool updateGoods(const GoodsDetailDTO::Wrapper& dto);
};

#endif // !_GOODS_SERVICE_

