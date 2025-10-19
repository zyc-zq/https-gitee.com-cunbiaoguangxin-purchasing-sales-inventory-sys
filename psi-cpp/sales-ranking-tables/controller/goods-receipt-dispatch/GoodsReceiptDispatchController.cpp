
#include "GoodsReceiptDispatchController.h"
#include "domain/vo/BaseJsonVO.h"

GoodsReceiptDispatchJsonVO::Wrapper GoodsReceiptDispatchController::execGoodsReceiptDispatchQuery(const GoodsReceiptDispatchQuery::Wrapper& query)
{
	// TODO: 实现商品收发汇总表查询逻辑
	// 1. 参数验证
	// 2. 调用Service层查询数据
	// 3. 构建响应VO
	return nullptr;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> GoodsReceiptDispatchController::execExportGoodsReceiptDispatchQuery(const GoodsReceiptDispatchQuery::Wrapper& query)
{
	// TODO: 实现商品收发汇总表导出逻辑
	// 1. 参数验证
	// 2. 调用Service层导出数据
	// 3. 返回文件响应
	return nullptr;
}