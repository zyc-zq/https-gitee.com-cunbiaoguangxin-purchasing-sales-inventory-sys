
#include "GoodsSummaryReport.h"
#include "domain/vo/BaseJsonVO.h"

GoodsSummaryReportJsonVO::Wrapper GoodsSummaryReport::execGoodsSummaryReportQuery(const GoodsSummaryReportQuery::Wrapper& query)
{
	auto jvo = GoodsSummaryReportJsonVO::createShared();
	if (!query->pageIndex || !query->pageSize) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	return nullptr;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> GoodsSummaryReport::execExportGoodsSummaryReportQuery(const GoodsSummaryReportQuery::Wrapper& query)
{
	// TODO: 实现商品收发汇总表导出逻辑
	// 1. 参数验证
	// 2. 调用Service层导出数据
	// 3. 返回文件响应
	return nullptr;
}