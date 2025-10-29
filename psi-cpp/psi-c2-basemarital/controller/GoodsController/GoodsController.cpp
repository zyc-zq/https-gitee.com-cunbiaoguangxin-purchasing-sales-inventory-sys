#include "stdafx.h"
#include "GoodsController.h"
#include "../../service/GoodsService/GoodsService.h"

static bool is_goods_notnull(const GoodsAddDTO::Wrapper& dto) {
	return dto->name && dto->py && dto->number && dto->spec && dto->category && dto->brand
		&& dto->unit && dto->buy && dto->sell && dto->code && dto->location && dto->stock
		&& dto->type && dto->data1 && dto->imgs && dto->details && dto->units && dto->strategy
		&& dto->serial && dto->batch && dto->validity && dto->protect && dto->threshold && dto->more;
}

static bool is_goods_valid(const GoodsAddDTO::Wrapper& dto) {
	if (dto->name->empty() || dto->name->size() > 32) return false;
	if (dto->py->empty() || dto->py->size() > 32) return false;
	if (dto->number->empty() || dto->number->size() > 32) return false;
	if (dto->spec->size() > 32) return false;
	if (dto->category->empty() || dto->category->size() > 32) return false;
	if (dto->brand->size() > 32) return false;
	if (dto->unit->empty() || dto->unit->size() > 32) return false;
	if (dto->code->size() > 64) return false;
	if (dto->location->size() > 64) return false;
	if (dto->data1->size() > 64) return false;
	if (dto->imgs->size() > 65535) return false;
	if (dto->details->size() > 65535) return false;
	if (dto->units->size() > 65535) return false;
	if (dto->strategy->size() > 65535) return false;
	if (dto->more->empty() || dto->unit->size() > 65535) return false;
	return true;
}

StringJsonVO::Wrapper GoodsController::executeAdd(const GoodsAddDTO::Wrapper& dto)
{
	auto jvo = StringJsonVO::createShared();

	// 非空校验
	if (!is_goods_notnull(dto)) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
	}
	// 有效值校验
	if (!is_goods_valid(dto)) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	// 服务
	GoodsService gs;
	// 执行新增商品
	auto id = gs.saveGoods(dto);
	if (id != "")
		jvo->success(id);
	else
		jvo->fail("Add goods failed");
	return jvo;
}

StringJsonVO::Wrapper GoodsController::executeModify(const GoodsDetailDTO::Wrapper& dto)
{
	auto jvo = StringJsonVO::createShared();

	// 非空校验
	if (!dto->id) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	if (!is_goods_notnull(dto)) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
	}
	// 有效值校验
	if (!is_goods_valid(dto)) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}

	// 服务
	GoodsService gs;
	// 执行修改商品
	if (gs.updateGoods(dto)) {
		jvo->success(dto->id);
	} else {
		jvo->fail(dto->id);
	}
	return jvo;
}


ListJsonVO<String>::Wrapper GoodsController::execRemoveGood(const List<String>& ids)
{
	return {};
}

StringJsonVO::Wrapper GoodsController::execUploadOne(const std::shared_ptr<IncomingRequest>& request) {
	return {};
};

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> GoodsController::execExportGoods(const GoodsQuery::Wrapper& query)
{
	return {};
}

GoodsListPageJsonVO::Wrapper GoodsController::executeQueryAll(const GoodsQuery::Wrapper& query) {

	return {};
}


GoodsDetailJsonVO::Wrapper GoodsController::executeQueryOne(const oatpp::String& id) {

	return {};
}

GoodsSpecJsonVO::Wrapper GoodsController::executeGetSpecs(const oatpp::String& id) {
	return {};
}