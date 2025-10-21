#include "stdafx.h"
#include "GoodsController.h"

GoodsListPageJsonVO::Wrapper GoodsController::executeQueryAll(const GoodsQuery::Wrapper& query) {
	return GoodsListPageJsonVO::Wrapper();
}

GoodsDetailJsonVO::Wrapper GoodsController::executeQueryOne(const String& id)
{
	return GoodsDetailJsonVO::Wrapper();
}

StringJsonVO::Wrapper GoodsController::executeAdd(const GoodsAddDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

StringJsonVO::Wrapper GoodsController::executeModify(const GoodsDetailDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

ListJsonVO<String>::Wrapper GoodsController::executeRemove(const List<String>& ids)
{
	return ListJsonVO<String>::Wrapper();
}
