#include "stdafx.h"
#include "SaleOrderController.h"

#include "service/SorService/SorService.h"
#include "ExcelComponent.h"      // 项目Excel报表生成工具
#include "SimpleDateTimeFormat.h"
// FastDFS需要导入的头
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"

SaleOrderListPageJsonVO::Wrapper SaleOrderController::executeQueryAllSaleOrder(const SaleOrderListQuery::Wrapper& query) {

	return {};
}

SaleOrderDetailJsonVO::Wrapper SaleOrderController::executeQuerySaleOrderDetail(const String& id) {

	return {};
}

StringJsonVO::Wrapper SaleOrderController::executeAddSO(const addSO_by_saleDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper SaleOrderController::executeAddPO(const addPO_by_saleDTO::Wrapper& dto)
{
	return {};
}

StringJsonVO::Wrapper SaleOrderController::executeAddSaleOrder(const SaleOrderAddDTO::Wrapper& dto) {
	
	return {};
}

SorDeleteResultVO::Wrapper SaleOrderController::mockBatchDelete(const SorDeleteDTO::Wrapper& dto) {
	return std::make_shared<SorDeleteResultVO>();
}

SorAuditResultVO::Wrapper SaleOrderController::mockBatchApprove(const SorAuditDTO::Wrapper& dto) {
	return std::make_shared<SorAuditResultVO>();
}

SorAuditResultVO::Wrapper SaleOrderController::mockBatchUnapprove(const SorAuditDTO::Wrapper& dto) {
	return std::make_shared<SorAuditResultVO>();
}

StringJsonVO::Wrapper SaleOrderController::executeUpdateSor(const SorUpdateDTO::Wrapper& dto)
{
<<<<<<< .mine
	auto jvo = StringJsonVO::createShared();
	try {
		SorService service;
		bool issuccess = service.updateSaleOrder(dto);
		auto jvo = StringJsonVO::createShared();
		jvo->code = 200;
		jvo->data = issuccess ? "success" : "failed";
	}
	catch (const std::exception& e) {
		OATPP_LOGE("SaleOrderController", "Exception in executeUpdateSor: %s", e.what());
		jvo->code = 500;
		jvo->data = "error";
		return jvo;
	}
	return jvo;
=======
    














>>>>>>> .theirs
}
<<<<<<< .mine
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleOrderController::executeExportSimple(const SorExportSimpleQuery::Wrapper& query)
=======
SorExportJsonVO::Wrapper SaleOrderController::executeExportSimple(const String docuId)
>>>>>>> .theirs
{
<<<<<<< .mine
	SorService service;
	auto dtoList = service.querySimpleReport(query);

	auto buff = ExcelComponent().writeVectorToBuff("SorSimpleExcel", [dtoList](ExcelComponent* ex) {
		ex->addHeader({
			ZH_WORDS_GETTER("saleOrder.field.frame"),
			ZH_WORDS_GETTER("saleOrder.field.customer"),
			ZH_WORDS_GETTER("saleOrder.field.time"),
			ZH_WORDS_GETTER("saleOrder.field.total"),
			ZH_WORDS_GETTER("saleOrder.field.actual"),
			ZH_WORDS_GETTER("saleOrder.field.arrival"),
			ZH_WORDS_GETTER("saleOrder.field.people"),
			ZH_WORDS_GETTER("saleOrder.field.examine"),
			ZH_WORDS_GETTER("saleOrder.field.state"),
			ZH_WORDS_GETTER("saleOrder.field.user"),
			ZH_WORDS_GETTER("saleOrder.field.data")
			});
		int row = 2;
		int col = 1;
		for (const auto& dto : dtoList) {
			col = 1;
			ex->setCellValue(row, col++, dto->frame);
			ex->setCellValue(row, col++, dto->customer);
			ex->setCellValue(row, col++, dto->time);
			ex->setCellValue(row, col++, dto->total);
			ex->setCellValue(row, col++, dto->actual);
			ex->setCellValue(row, col++, dto->arrival);
			ex->setCellValue(row, col++, dto->people);
			ex->setCellValue(row, col++, dto->examine);
			ex->setCellValue(row, col++, dto->state);
			ex->setCellValue(row, col++, dto->user);
			ex->setRowProperties(row++);
		}
	});

	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	std::string filePath = dfs.uploadFile(charData, buff.size(), "xlsx");
	std::string downloadUrl = urlPrefix + filePath;
	OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	auto response = createResponse(Status::CODE_200, fstring);

	std::string filename = "rp-sample-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename= " + filename);
	response->putHeader(Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	return response;
=======
    

















































>>>>>>> .theirs
}


<<<<<<< .mine
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleOrderController::executeExportDetail(const SorExportDetailQuery::Wrapper& query)
=======
SorExportJsonVO::Wrapper SaleOrderController::executeExportDetail(const String docuId)
>>>>>>> .theirs
{

<<<<<<< .mine
	SorService service;
	auto dtoList = service.queryDetailReport(query);

	auto buff = ExcelComponent().writeVectorToBuff("SorDetailExcel", [dtoList](ExcelComponent* ex) {
		int row = 1;
		int col = 1;
		if (dtoList.empty()) {
			ex->setCellValue(row, col++, "客户:无数据");
			ex->setCellValue(row, col++, "单据日期:无数据");
			ex->setCellValue(row, col++, "单据编号:无数据");
		}
		else {
			ex->setCellValue(row, col++, "客户:" + dtoList[0]->customer);
			ex->setCellValue(row, col++, "单据日期:" + dtoList[0]->time);
			ex->setCellValue(row, col++, "单据编号:" + dtoList[0]->number);
		}
		for (int i = 0; i < 11; i++) {
			ex->setCellValue(row, col++, "");
		}
		col = 1;
		ex->addHeader({
			ZH_WORDS_GETTER("goods.field.id"),
			ZH_WORDS_GETTER("goods.field.spec"),
			ZH_WORDS_GETTER("goods.field.attr"),
			ZH_WORDS_GETTER("goods.field.unit"),
			ZH_WORDS_GETTER("goods.field.warehouse"),
			ZH_WORDS_GETTER("goods.field.nums"),
			ZH_WORDS_GETTER("goods.field.handle"),
			ZH_WORDS_GETTER("goods.field.discount"),
			ZH_WORDS_GETTER("goods.field.dsc"),
			ZH_WORDS_GETTER("goods.field.total"),
			ZH_WORDS_GETTER("saleOrder.field.data")
		});
		ex->setRowProperties(row++);

		for (const auto& dto : dtoList) {
			for (const auto& item : *dto->items) {
				col = 1;
				ex->setCellValue(row, col++, item->goodsName);
				ex->setCellValue(row, col++, item->spec);
				ex->setCellValue(row, col++, item->attr);
				ex->setCellValue(row, col++, item->unit);
				ex->setCellValue(row, col++, item->warehouse);
				ex->setCellValue(row, col++, std::to_string(item->price));
				ex->setCellValue(row, col++, std::to_string(item->nums));
				ex->setCellValue(row, col++, std::to_string(item->handle));
				ex->setCellValue(row, col++, std::to_string(item->discount));
				ex->setCellValue(row, col++, std::to_string(item->dsc));
				ex->setCellValue(row, col++, std::to_string(item->total));
				ex->setCellValue(row, col++, item->data);
			}
			col = 1;
			ex->setCellValue(row, col++, "单据金额:" + dto->total);
			ex->setCellValue(row, col++, "实际金额:" + dto->actual);
			ex->setCellValue(row, col++, "关联人员:" + dto->people);
			ex->setCellValue(row, col++, "到货日期:" + dto->arrival);
			ex->setCellValue(row, col++, "物流信息:" + dto->logistics);
			ex->setCellValue(row, col++, "备注信息:" + dto->data);
		}
	});

	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	std::string filePath = dfs.uploadFile(charData, buff.size(), "xlsx");
	std::string downloadUrl = urlPrefix + filePath;
	OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	// 4. 构造文件下载响应
	auto response = createResponse(Status::CODE_200, fstring);

	std::string filename = "rp-sample-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	response->putHeader(Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	return response;
=======
    











































































>>>>>>> .theirs
}

Boolean SaleOrderController::execSorImport(const SorImportDTO::Wrapper& dto)
{
    return Boolean();
}
