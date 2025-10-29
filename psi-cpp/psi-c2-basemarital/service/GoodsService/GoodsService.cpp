#include "GoodsService.h"

//商品删除(批量)
bool GoodsService::removeGoodsData(const oatpp::List<oatpp::String>& ids) {
	//创建数据库操作对象
	GoodsDAO dao;
	
	//转换std到oat
	std::list<std::string> datas;
	//数据换到datas里去
	for (auto one : *ids.get()) {
		datas.emplace_back(one.getValue({}));
	}
	//删除数据，返回的是操作行数
	int rows = dao.deleteByIds<GoodsDO>(datas);
	
	if (rows == ids->size()) {
		return true;
	}
	return false;
}

//商品导入
//将文件信息插入数据库goods
std::string GoodsService::importExcelGoods(const vector<vector<std::string>>& data) {
    //获取商品数量
    int size = data.size() - 1;

    int rows = 0;

    int count = 1;
    for (auto i : data) {
        if (count != 1) {
            // 使用智能指针创建对象
            auto goodsdo = std::make_shared<GoodsDO>();
            int goodsIndex = 0;
            UuidFacade uf;

            goodsdo->setId(uf.genUuid());
            goodsdo->setName(i[goodsIndex++]);


            goodsdo->setPy(i[goodsIndex++]);
            goodsdo->setNumber(i[goodsIndex++]);
            goodsdo->setCategory(i[goodsIndex++]);
            goodsdo->setUnit(i[goodsIndex++]);

            double buy = std::stod(i[goodsIndex++]);
            goodsdo->setBuy(buy);

            double sell = std::stod(i[goodsIndex++]);
            goodsdo->setSell(sell);

            double stock = std::stod(i[goodsIndex++]);
            goodsdo->setStock(stock);

            int type = std::stoi(i[goodsIndex++]);
            goodsdo->setType(type);

            goodsdo->setMore(i[goodsIndex++]);
            //创建操作对象
            GoodsDAO dao;

            //插入数据
            rows+=dao.insert(*goodsdo);
        }
        else {
            count++;
        }
    }

	if (rows != size)
		return "fail";
	return "success";
}
