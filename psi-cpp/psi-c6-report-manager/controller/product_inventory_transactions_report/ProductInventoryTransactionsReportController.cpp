#include "ProductInventoryTransactionsReportController.h"

// 查询接口
ProductInventoryTransactionsReportPageVO::Wrapper ProductInventoryTransactionsReportController::execQueryPITR(const ProductInventoryTransactionsReportQuery::Wrapper& query)
{
	auto pageVo = ProductInventoryTransactionsReportPageVO::createShared();
	return pageVo;
}
// 导出接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> ProductInventoryTransactionsReportController::execQueryPITRX(const ProductInventoryTransactionsReportQuery::Wrapper& query)
{
	auto body = oatpp::String("");

	auto resp = createResponse(oatpp::web::protocol::http::Status::CODE_200, body);

	resp->putHeader("Content-Type", "application/octet-stream");
	resp->putHeader("Content-Disposition", "attachment; filename=\"product_inventory_transactions_report.xlsx\"");

	return resp;
}