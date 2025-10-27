#ifndef _GOODSSERVICE_H_
#define _GOODSSERVICE_H_

#include "domain/dto/GoodsDTO/GoodsDTO.h"
#include "oatpp/web/mime/multipart/Part.hpp"
#include"domain/do/GoodsDO.h"
#include <memory>
#include"dao/GoodsDAO/GoodsDAO.h"
#include"domain/vo/GoodsVO/GoodsVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
using namespace oatpp::web::mime::multipart;

/**
 * 商品服务接口
 */
class GoodsService
{
public:
	// 分页查询所有数据
	GoodsListPageDTO::Wrapper listAll(const GoodsQuery::Wrapper& query);

};




#endif // !_CUSTOMERSERVICE_H