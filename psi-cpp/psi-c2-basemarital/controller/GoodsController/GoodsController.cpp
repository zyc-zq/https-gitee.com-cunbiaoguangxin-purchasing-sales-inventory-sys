#include "stdafx.h"
#include "GoodsController.h"

StringJsonVO::Wrapper GoodsController::executeAdd(const GoodsAddDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

StringJsonVO::Wrapper GoodsController::executeModify(const GoodsDetailDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

#include "GoodsController.h"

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