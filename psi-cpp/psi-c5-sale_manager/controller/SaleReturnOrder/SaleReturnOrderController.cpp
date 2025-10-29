#include "stdafx.h"
#include "SaleReturnOrderController.h"
#include "./service/SreService/SreService.h"
#include "ExcelComponent.h"      // 项目Excel报表生成工具
#include "SimpleDateTimeFormat.h"
// FastDFS需要导入的头
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"

//退货单分页查询数据
SreListJsonVO::Wrapper SaleReturnOrderController::execSreQueryList(const SreListQuery::Wrapper& query) {
	SreListJsonVO::Wrapper a;
	return a;
}

//退货单详情查询数据
SreDetailJsonVO::Wrapper SaleReturnOrderController::execSreQueryDetail(const SreDetailQuery::Wrapper& query) {
	SreDetailJsonVO::Wrapper b;
	return b;
}

//退货单
SreAddJsonVO::Wrapper SaleReturnOrderController::execSreAddList(const SreAddDTO::Wrapper& dto) {
	SreAddJsonVO::Wrapper c;
	return c;
}

// 执行函数：修改销售退货单
StringJsonVO::Wrapper SaleReturnOrderController::executeUpdateSre(const SreUpdateDTO::Wrapper& sreUpdateDto) {
    SreService service;
    return service.update(sreUpdateDto);
}

//  执行函数：导出简单报表 
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleReturnOrderController::executeExportSreSimple(const SreExportSimpleQuery::Wrapper& query) {
    // 1. 调用Service查询DTO列表
    SreService service;
    auto dtoList = service.querySimpleList(query);

    // 2. 生成Excel报表（复用示例中ExcelComponent的writeVectorToBuff方法）
    auto buff = ExcelComponent().writeVectorToBuff("销售退货单简单报表",
        [&dtoList](ExcelComponent* ex) {
            // 写入表头
            ex->addHeader({
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.listid"),   // 退货单ID
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.number"), // 单据编号
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.customer"),// 客户
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.time"),   // 单据时间
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.total"),  // 总金额
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.examine"),// 审核状态
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.data")    // 备注信息
                });
            // 写入数据
            int row = 2;
            int col = 1;
            for (const auto& dto : dtoList) {
                col = 1;
                ex->setCellValue(row, col++, dto->id);
                ex->setCellValue(row, col++, dto->number);
                ex->setCellValue(row, col++, dto->customer);
                ex->setCellValue(row, col++, dto->time);
                ex->setCellValue(row, col++, std::to_string(dto->total));
                ex->setCellValue(row, col++, dto->examine == 0 ? "未审核" : "已审核");
                ex->setCellValue(row, col, dto->data);
                ex->setRowProperties(row++);
            }
        }
    );

    // 3. 组装下发数据并上传到FastDFS
    const char* charData = reinterpret_cast<const char*>(buff.data());
    auto fstring = oatpp::String(charData, buff.size());

    // 初始化FastDFS客户端
    ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
    std::string filePath = dfs.uploadFile(charData, buff.size(), "xlsx");
    std::string downloadUrl = urlPrefix + filePath;
    OATPP_LOGD("SreExport", "报表下载地址: %s", downloadUrl.c_str());

    // 4. 构造文件下载响应
    auto response = createResponse(oatpp::web::protocol::http::Status::CODE_200, fstring);
    std::string filename = "销售退货单简单报表_" + SimpleDateTimeFormat::format() + ".xlsx";
    response->putHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");
    response->putHeader(oatpp::web::protocol::http::Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    return response;

}

//= 执行函数：导出详细报表 
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleReturnOrderController::executeExportSreDetail(const SreExportDetailQuery::Wrapper& query) {
    // 1. 调用Service查询DTO列表（主表+明细表）
    SreService service;
    auto dtoList = service.queryDetailList(query);

    // 2. 生成Excel详细报表
    auto buff = ExcelComponent().writeVectorToBuff("销售退货单详细报表",
        [&dtoList](ExcelComponent* ex) {
            // 写入表头
            ex->addHeader({
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.listid"),   // 退货单ID
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.number"), // 单据编号
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.customer"),// 客户
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.time"),   // 单据时间
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.total"),  // 总金额
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.examine"),// 审核状态
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.data"),    // 备注信息
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.goodsName"),// 商品名称
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.attr"),    // 规格
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.price"),   // 单价
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.nums"),    // 数量
                ZH_WORDS_GETTER("summary.saleReturnOrder.field.total")    // 金额
                });
            // 写入数据
            int row = 2;
            int col = 1;
            for (const auto& dto : dtoList) {
                // 主表行
                col = 1;
                ex->setCellValue(row, col++, dto->id);
                ex->setCellValue(row, col++, dto->number);
                ex->setCellValue(row, col++, dto->customer);
                ex->setCellValue(row, col++, dto->time);
                ex->setCellValue(row, col++, std::to_string(dto->total));
                ex->setCellValue(row, col++, dto->examine == 0 ? "未审核" : "已审核");
                ex->setCellValue(row, col++, dto->data);
                ex->setCellValue(row, col++, "");
                ex->setCellValue(row, col++, "");
                ex->setCellValue(row, col++, "");
                ex->setCellValue(row, col++, "");
                ex->setCellValue(row, col, "");
                ex->setRowProperties(row++);

                // 商品明细行（每条商品一行） 将oatpp Vector转换为std::vector后遍历
                for (const auto& item : *dto->items) {
                    col = 1;
                    ex->setCellValue(row, col++, "");
                    ex->setCellValue(row, col++, "");
                    ex->setCellValue(row, col++, "");
                    ex->setCellValue(row, col++, "");
                    ex->setCellValue(row, col++, "");
                    ex->setCellValue(row, col++, "");
                    ex->setCellValue(row, col++, "");
                    ex->setCellValue(row, col++, item->goods);
                    ex->setCellValue(row, col++, item->attr);
                    ex->setCellValue(row, col++, std::to_string(item->price));
                    ex->setCellValue(row, col++, std::to_string(item->nums));
                    ex->setCellValue(row, col, std::to_string(item->total));
                    ex->setRowProperties(row++);
                }
            }
        }
    );

    // 3. 组装数据并上传到FastDFS
    const char* charData = reinterpret_cast<const char*>(buff.data());
    auto fstring = oatpp::String(charData, buff.size());

    ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
    std::string filePath = dfs.uploadFile(charData, buff.size(), "xlsx");
    std::string downloadUrl = urlPrefix + filePath;
    OATPP_LOGD("SreExport", "详细报表下载地址: %s", downloadUrl.c_str());

    // 4. 构造文件下载响应
    auto response = createResponse(oatpp::web::protocol::http::Status::CODE_200, fstring);
    std::string filename = "销售退货单详细报表_" + SimpleDateTimeFormat::format() + ".xlsx";
    response->putHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");
    response->putHeader(oatpp::web::protocol::http::Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    return response;
}

ImportResponseVO::Wrapper SaleReturnOrderController::executeImport(const SreImportDTO::Wrapper& dto) {
    return {};
}

BatchOperationVO::Wrapper SaleReturnOrderController::executeAudit(const SreAuditDTO::Wrapper& dto) {
    return {};
}

DelSaleReturnResultVO::Wrapper SaleReturnOrderController::mockDelSaleReturn(const DelSaleReturnDTO::Wrapper& dto) {
    auto result = DelSaleReturnResultVO::createShared();
    if (dto && dto->returnIds && dto->returnIds->size() > 0) {
        result->successCount = (v_int32)dto->returnIds->size();
        result->failureCount = 0;
    }
    else {
        result->successCount = 0;
        result->failureCount = 1;
        result->failedReturnIds = { "EMPTY_INPUT" };
    }
    return result;
}