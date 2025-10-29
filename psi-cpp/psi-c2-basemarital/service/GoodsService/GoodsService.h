#ifndef  GOODSSERVICE_H
#define GOODSSERVICE_H
#include "domain/dto/GoodsDTO/GoodsDTO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "dao/GoodsDAO/GoodsDAO.h"
#include "domain/do/GoodsDO.h"
class GoodsService {
public:
	// 分页查询所有数据
	GoodsListPageDTO::Wrapper listAll(const GoodsQuery::Wrapper& query);
	// 通过ID查询详细数据
	GoodsDetailDTO::Wrapper getById(std::string id);
	GoodsSpecDTO::Wrapper getSpec(const GoodsQuery::Wrapper& query);

};
#endif 
