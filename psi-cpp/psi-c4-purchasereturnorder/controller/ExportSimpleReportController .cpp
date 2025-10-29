#pragma once

#include "ExportSimpleReportController .h"


#include "../service/SimpleReportService.h"
#include "ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"

#include "oatpp/web/protocol/http/outgoing/Response.hpp"
#include <oatpp/web/server/api/ApiController.hpp>



std::shared_ptr<oatpp::web::protocol::http::outgoing::Response>
ExportSimpleReportController::execExportSim(const ExReportSimQuery::Wrapper& query) {
    // 定义一个Service
    SimpleReportService service;
    // 查询数据
    auto result = service.listAll(query);
    if (!result)
    {
        return nullptr;
    }
    // 将数据写入到Excel中
    auto buff = ExcelComponent().writeVectorToBuff("bre",
        [result](ExcelComponent* ex) {
            // 写入表头 - 使用DTO中定义的字段描述
            ex->addHeader({
                ZH_WORDS_GETTER("bre.field.frame"),         // 框架
                ZH_WORDS_GETTER("bre.field.supplier"),      // 供应商
                ZH_WORDS_GETTER("bre.field.time"),          // 单据时间
                ZH_WORDS_GETTER("bre.field.number"),        // 单据编号
                ZH_WORDS_GETTER("bre.field.total"),         // 单据金额
                ZH_WORDS_GETTER("bre.field.actual"),        // 实际金额
                ZH_WORDS_GETTER("bre.field.money"),         // 单据收款
                ZH_WORDS_GETTER("bre.field.money1"),        // 核销金额
                ZH_WORDS_GETTER("bre.field.cost"),          // 单据费用
                ZH_WORDS_GETTER("bre.field.people"),        //关联人员
                ZH_WORDS_GETTER("bre.field.examine"),       // 审核状态
                ZH_WORDS_GETTER("bre.field.nucleus"),       // 核销状态
                ZH_WORDS_GETTER("bre.field.cse"),           // 费用状态
                ZH_WORDS_GETTER("bre.field.invoice"),       // 发票状态
                ZH_WORDS_GETTER("bre.field.check"),         // 核对状态
                ZH_WORDS_GETTER("bre.field.user"),          // 制单人
                ZH_WORDS_GETTER("bre.field.data")           // 备注信息
                });

            // 写入数据
            int row = 2;
            for (auto item : *(result->rows.get())) {
                int col = 1;
                ex->setCellValue(row, col++, item->frame);
                ex->setCellValue(row, col++, item->supplier);
                ex->setCellValue(row, col++, item->time);
                ex->setCellValue(row, col++, item->number);
                ex->setCellValue(row, col++, std::to_string(item->total));
                ex->setCellValue(row, col++, std::to_string(item->actual));
                ex->setCellValue(row, col++, std::to_string(item->money));
                ex->setCellValue(row, col++, std::to_string(item->money1));
                ex->setCellValue(row, col++, std::to_string(item->cost));
                ex->setCellValue(row, col++, item->people);
                ex->setCellValue(row, col++, std::to_string(item->examine));
                ex->setCellValue(row, col++, std::to_string(item->nucleus));
                ex->setCellValue(row, col++, std::to_string(item->cse));
                ex->setCellValue(row, col++, std::to_string(item->invoice));
                ex->setCellValue(row, col++, std::to_string(item->check));
                ex->setCellValue(row, col++, item->user);
                ex->setCellValue(row, col, item->data);
                ex->setRowProperties(row++);
            }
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