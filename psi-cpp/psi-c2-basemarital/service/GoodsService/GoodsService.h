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
#ifndef _GOODS_SERVICE_
#define _GOODS_SERVICE_

//添加DAO
#include "../dao/GoodsDAO/GoodsDAO.h"
//添加DTO
#include "../../domain/dto/GoodsDTO/GoodsDTO.h"


class GoodsService
{
public:
	//商品删除(批量)
	bool removeGoodsData(const oatpp::List<oatpp::String>& ids);
	//商品导入
	std::string importExcelGoods(const vector<vector<std::string>>& data);
};


#endif 