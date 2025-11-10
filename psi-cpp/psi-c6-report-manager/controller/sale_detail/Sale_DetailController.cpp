#include "stdafx.h"
#include "Sale_DetailController.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"


Sale_DetailpageJsonVO::Wrapper Sale_DetailController::execQuerySale_Detail(const Sale_DetailQuery::Wrapper& query)
{
	//校验数据
	//sale_detail无必要传递参数
	return {};
}


std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> Sale_DetailController::execExportSa_Detail(const Sale_DetailQuery::Wrapper& query)
{
	// 将数据写入到Excel中
	auto buff = ExcelComponent().writeVectorToBuff("sample",
		[](ExcelComponent* ex) {
			// 写入表头
			ex->addHeader({
				ZH_WORDS_GETTER("sample.field.id") ,
				ZH_WORDS_GETTER("sample.field.name") ,
				ZH_WORDS_GETTER("sample.field.age") ,
				ZH_WORDS_GETTER("sample.field.sex")
				});
			ex->setCellValue(2, 1, "");
			ex->setCellValue(2, 2, "");
			ex->setCellValue(2, 3, "");
			ex->setCellValue(2, 4, "");
		});

	// 组装下发数据
	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	// 创建响应头
	auto response = createResponse(Status::CODE_200, fstring);
	// 设置响应头信息
	std::string filename = "rp-sample-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	response->putHeader(Header::CONTENT_TYPE, " application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	// 影响成功结果
	return response;
}
