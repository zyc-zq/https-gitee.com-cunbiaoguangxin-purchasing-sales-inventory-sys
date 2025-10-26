#include "GoodsService.h"

//商品删除(批量)
bool GoodsService::removeGoodsData(const oatpp::List<oatpp::String>& ids) {
	//创建数据库操作对象
	DeleteGoods dao;
	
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
std::string GoodsService::importGoodsExcel(const FileAddFormDTO::Wrapper& dto) {
	return {};
}