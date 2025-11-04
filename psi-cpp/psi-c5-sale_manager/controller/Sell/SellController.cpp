#include "stdafx.h"
#include "SellController.h"
#include"service/SellService/SellService.h"
#include "../../service/SellService/SellService.h"
#include "../ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"


// FastDFS需要导入的头
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"
Boolean SellController::execSellImport(const PayloadDTO& payload, const SellImportDTO::Wrapper& dto) {
	SellService service;
	return Boolean(service.importData(payload, dto));
}

// 查询销售单列表
SellListJsonVO::Wrapper SellController::execSellQueryList(const SellListQuery::Wrapper& query)
{
    SellListJsonVO::Wrapper result = SellListJsonVO::createShared();
    return result;
}

// 查询销售单详情
SellDetailJsonVO::Wrapper SellController::execSellQueryDetail(const SellDetailQuery::Wrapper& query)
{
    SellDetailJsonVO::Wrapper result = SellDetailJsonVO::createShared();
    return result;
}

// 新增销售单
SellAddJsonVO::Wrapper SellController::execSellAddList(const SellCreateDTO::Wrapper& dto)
{
    SellAddJsonVO::Wrapper result = SellAddJsonVO::createShared();
    result->id = "S20251022001"; // 示例值
    return result;
}


//模块--慵懒的汪负责
StringJsonVO::Wrapper SellController::executeModify(const SellUpdateDTO::Wrapper& dto, const PayloadDTO& payload) {
	auto jvo = StringJsonVO::createShared();
	if (!dto->id) {
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	//定义一个service
	SellService service;
	//执行数据修改
	dto->setPayload(&payload);
	//问题应该在update部分****
	if (service.updateData(dto)) {
		jvo->success(dto->id);
	}
	else {
		jvo->fail(dto->id);
	}
	//问题应该在update部分****
	return jvo;
}
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SellController::executequerysimple(const  SellListQuery::Wrapper& query) {
	// 定义一个Service
	SellService service;
	// 查询数据
	auto result = service.listAll(query);

	// 将数据写入到Excel中
	auto buff = ExcelComponent().writeVectorToBuff("sell.simple",
		[result](ExcelComponent* ex) {
			// 写入表头
			ex->addHeader({
				ZH_WORDS_GETTER("sell.fileld.id") ,
				ZH_WORDS_GETTER("sell.fileld.time") ,
				ZH_WORDS_GETTER("sell.fileld.number") ,
				ZH_WORDS_GETTER("sell.fileld.total")
				});
			// 写入数据
			int row = 2;
			int col = 1;
			for (auto item : *(result->rows.get())) {
				col = 1;
				ex->setCellValue(row, col++, item->id);
				ex->setCellValue(row, col++, item->time);
				ex->setCellValue(row, col++, item->number);
				ex->setCellValue(row, col, std::to_string(item->total));
				ex->setRowProperties(row++);
			}
		});

	// 组装下发数据
	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	// 测试将报表上传到fastdfs
	ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	string filepath = dfs.uploadFile(charData, buff.size(), "xlsx");
	// 打印文件上传成功后的下载地址
	string downloadUrl = urlPrefix + filepath;
	OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	// 创建响应头
	auto response = createResponse(Status::CODE_200, fstring);

	// 设置响应头信息
	std::string filename = "rp-sample-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	response->putHeader(Header::CONTENT_TYPE, " application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	// 影响成功结果
	return response;
}
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SellController::executequerymore(const  SellListQuery::Wrapper& query) {
	// 定义一个Service
	SellService service;
	// 查询数据
	auto result = service.listAll(query);

	// 将数据写入到Excel中
	auto buff = ExcelComponent().writeVectorToBuff("sell.detail",
		[result](ExcelComponent* ex) {
			// 写入表头
			ex->addHeader({
					ZH_WORDS_GETTER("sell.fileld.id"),
					ZH_WORDS_GETTER("sell.fileld.time"),
					ZH_WORDS_GETTER("sell.fileld.number"),
					ZH_WORDS_GETTER("sell.fileld.total"),
					ZH_WORDS_GETTER("sell.fileld.frame"),
					ZH_WORDS_GETTER("sell.fileld.customer"),
					ZH_WORDS_GETTER("sell.fileld.user"),
					ZH_WORDS_GETTER("sell.fileld.actual"),
					ZH_WORDS_GETTER("sell.fileld.money"),
					ZH_WORDS_GETTER("sell.fileld.cost"),
					ZH_WORDS_GETTER("sell.fileld.examine"),
					ZH_WORDS_GETTER("sell.fileld.nucleus"),
					ZH_WORDS_GETTER("sell.fileld.cse"),
					ZH_WORDS_GETTER("sell.fileld.invoice"),
					ZH_WORDS_GETTER("sell.fileld.check"),
				});
			// 写入数据
			int row = 2;
			int col = 1;
			for (auto item : *(result->rows.get())) {
				col = 1;
				ex->setCellValue(row, col++, item->id);
				ex->setCellValue(row, col++, item->time);
				ex->setCellValue(row, col++, item->number);
				ex->setCellValue(row, col++, std::to_string(item->total));
				ex->setCellValue(row, col++, item->frame);
				ex->setCellValue(row, col++, item->customer);
				ex->setCellValue(row, col++, item->user);
				ex->setCellValue(row, col++, std::to_string(item->actual));
				ex->setCellValue(row, col++, std::to_string(item->money));
				ex->setCellValue(row, col++, std::to_string(item->cost));
				ex->setCellValue(row, col++, std::to_string(item->examine));
				ex->setCellValue(row, col++, std::to_string(item->nucleus));
				ex->setCellValue(row, col++, std::to_string(item->cse));
				ex->setCellValue(row, col++, std::to_string(item->invoice));
				ex->setCellValue(row, col, std::to_string(item->check));
				ex->setRowProperties(row++);
			}
		});

	// 组装下发数据
	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	// 测试将报表上传到fastdfs
	ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	string filepath = dfs.uploadFile(charData, buff.size(), "xlsx");
	// 打印文件上传成功后的下载地址
	string downloadUrl = urlPrefix + filepath;
	OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	// 创建响应头
	auto response = createResponse(Status::CODE_200, fstring);

	// 设置响应头信息
	std::string filename = "rp-sample-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	response->putHeader(Header::CONTENT_TYPE, " application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	// 影响成功结果
	return response;
}

SellGenerateReturnDTO::Wrapper SellController::execSellGenerateReturn(const oatpp::String& number)
{
	SellService service;
	return service.getSellGenerateReturn(number);

}

SellAuditJsonVO::Wrapper SellController::executeBatchApprove(const SellAuditDTO::Wrapper& dto) {
	auto jvo = SellAuditJsonVO::createShared();
	SellService service;
	auto result = service.batchApprove(dto);
	jvo->success(result);
	return jvo;
}

SellAuditJsonVO::Wrapper SellController::executeBatchUnapprove(const SellAuditDTO::Wrapper& dto) {
	auto jvo = SellAuditJsonVO::createShared();
	SellService service;
	auto result = service.batchUnapprove(dto);
	jvo->success(result);
	return jvo;
}

SalenoteDeleteJsonVO::Wrapper
SellController::executeBatchDelete(const SalenoteDeleteDTO::Wrapper& dto) {
	return {};
}