#include "stdafx.h"
#include "GoodsController.h"
#include<iostream>
GoodsListPageJsonVO::Wrapper GoodsController::executeQueryAll(const GoodsQuery::Wrapper& query) {

	uint64_t pageIndexVal = 0;
	uint64_t pageSizeVal = 0;
	if (query) {
		if (query->pageIndex) {
			pageIndexVal = static_cast<uint64_t>(*query->pageIndex); // 使用 operator* 安全取值
		}
		if (query->pageSize) {
			pageSizeVal = static_cast<uint64_t>(*query->pageSize);
		}
	}

	std::cout << "[GoodsController] executeQueryAll called, pageIndex="
		<< pageIndexVal
		<< ", pageSize=" << pageSizeVal
		<< std::endl;

	// TODO: 调用 service 层查询 DB 并填充返回对象
	auto vo = GoodsListPageJsonVO::createShared();
	return vo;
}


GoodsDetailJsonVO::Wrapper GoodsController::executeQueryOne(const oatpp::String& id) {
	std::cout << "[GoodsController] executeQueryOne called, id="
		<< (id ? id->c_str() : "null") << std::endl;
	// TODO: 调用 service 层查询 DB 并填充返回对象
	auto vo = GoodsDetailJsonVO::createShared();
	return vo;
	return {}; 
}
StringJsonVO::Wrapper GoodsController::executeAdd(const GoodsAddDTO::Wrapper& dto) {
	return {};
}