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