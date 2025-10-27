#include "stdafx.h"
#include "GoodsController.h"
#include "service/GoodsService/GoodsService.h"

StringJsonVO::Wrapper GoodsController::executeAdd(const GoodsAddDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

StringJsonVO::Wrapper GoodsController::executeModify(const GoodsDetailDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}


ListJsonVO<String>::Wrapper GoodsController::execRemoveGood(const List<String>& ids)
{
	return {};
}

StringJsonVO::Wrapper GoodsController::execUploadOne(const std::shared_ptr<IncomingRequest>& request){
	return {};
};

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> GoodsController::execExportGoods(const GoodsQuery::Wrapper& query)
{
	return {};
}

GoodsListPageJsonVO::Wrapper GoodsController::executeQueryAll(const GoodsQuery::Wrapper& query) {
	// 定义一个Service
	GoodsService service;
	// 查询数据
	auto result = service.listAll(query);
	// 响应结果
	auto jvo = GoodsListPageJsonVO::createShared();
	jvo->success(result);
	return jvo;
	
}


GoodsDetailJsonVO::Wrapper GoodsController::executeQueryOne(const oatpp::String& id) {
	
	return {}; 
}

GoodsSpecJsonVO::Wrapper GoodsController::executeGetSpecs(const oatpp::String& id) {
	return {};
}