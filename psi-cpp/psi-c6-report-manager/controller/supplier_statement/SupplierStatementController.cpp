#include "stdafx.h"
#include "SupplierStatementController.h"
#include "service/supplier_statement/SupplierStatementService.h"

SupplierStatementPageJsonVO::Wrapper SupplierStatementController::execQuerySupplierStatement(const SupplierStatementQuery::Wrapper& query)
{
	// 定义返回数据对象
	auto jvo = SupplierStatementPageJsonVO::createShared();

	// 参数校验
	// 供应商（必填）、明细状态（必填）、单据开始日期、单据结束日期

	// 非空校验
	/*if (!query->supplier || !query->type)
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}*/
	// 有效值校验
	/*if (query->supplier->empty() || (query->startTime.getValue("") && query->endTime.getValue("") && (query->startTime.getValue("") > query->endTime.getValue(""))))
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}*/

	// 查询数据
	SupplierStatementService service;
	auto result = service.listWithPage(query);
	jvo->success(result);
	return jvo;

}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SupplierStatementController::execExportSupplierStatement(const SupplierStatementQuery::Wrapper& query)
{
	// 不需要参数校验，查询的时候已经校验过了

	//// 定义一个Service
	//SupplierStatementService service;
	//// 查询数据
	//auto result = service.listAll(query);

	//// 将数据写入到Excel中
	//auto buff = ExcelComponent().writeVectorToBuff("sample",
	//	[result](ExcelComponent* ex) {
	//		// 写入表头
	//		ex->addHeader({
	//			ZH_WORDS_GETTER("sample.field.id") ,
	//			ZH_WORDS_GETTER("sample.field.name") ,
	//			ZH_WORDS_GETTER("sample.field.age") ,
	//			ZH_WORDS_GETTER("sample.field.sex")
	//			});
	//		// 写入数据
	//		int row = 2;
	//		int col = 1;
	//		for (auto item : *(result->rows.get())) {
	//			col = 1;
	//			ex->setCellValue(row, col++, item->id);
	//			ex->setCellValue(row, col++, item->name);
	//			ex->setCellValue(row, col++, std::to_string(item->age));
	//			ex->setCellValue(row, col, item->sex);
	//			ex->setRowProperties(row++);
	//		}
	//	});

	//// 组装下发数据
	//const char* charData = reinterpret_cast<const char*>(buff.data());
	//auto fstring = String(charData, buff.size());

	//// 测试将报表上传到fastdfs
	//ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	//string filepath = dfs.uploadFile(charData, buff.size(), "xlsx");
	//// 打印文件上传成功后的下载地址
	//string downloadUrl = urlPrefix + filepath;
	//OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	//// 创建响应头
	//auto response = createResponse(Status::CODE_200, fstring);

	//// 设置响应头信息
	//std::string filename = "rp-sample-" + SimpleDateTimeFormat::format() + ".xlsx";
	//response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	//response->putHeader(Header::CONTENT_TYPE, " application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	//// 响应成功结果
	//return response;
	return {};
}
