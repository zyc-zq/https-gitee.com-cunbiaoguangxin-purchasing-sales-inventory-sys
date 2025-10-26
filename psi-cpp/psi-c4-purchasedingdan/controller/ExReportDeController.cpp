#pragma once
#include "../service/ExReportDeService.h"
#include "ExReportDeController.h"
#include "oatpp/web/protocol/http/outgoing/Response.hpp"
#include "SimpleDateTimeFormat.h"
#include "ExcelComponent.h"


std::shared_ptr<oatpp::web::protocol::http::outgoing::Response>
ExReportDeController::execExportDe(const ExReportDeQuery::Wrapper& query) {
    ExReportDeService service;
    // 查询单条数据（假设service.getOne()方法返回单条记录）
    auto result = service.selectOne(query);

    // 将数据写入到Excel中
    auto buff = ExcelComponent().writeVectorToBuff("bor_info",
        [result](ExcelComponent* ex) {
            // 写入表头
            ex->addHeader({
                ZH_WORDS_GETTER("bor_info.good"),      // 商品名称
                ZH_WORDS_GETTER("bor_info.spec"),      // 规格型号(pid)
                ZH_WORDS_GETTER("bor_info.attr"),      // 辅助属性
                ZH_WORDS_GETTER("bor_info.unit"),      // 单位
                ZH_WORDS_GETTER("bor_info.warehouse"), // 仓库
                ZH_WORDS_GETTER("bor_info.price"),     // 单价
                ZH_WORDS_GETTER("bor_info.nums"),      // 数量
                ZH_WORDS_GETTER("bor_info.handle"),    // 入库数量
                ZH_WORDS_GETTER("bor_info.discount"),  // 折扣率
                ZH_WORDS_GETTER("bor_info.dsc"),       // 折扣额
                ZH_WORDS_GETTER("bor_info.total"),     // 金额
                ZH_WORDS_GETTER("bor_info.tax"),       // 税率
                ZH_WORDS_GETTER("bor_info.tat"),       // 税额
                ZH_WORDS_GETTER("bor_info.tpt"),       // 价税合计
                ZH_WORDS_GETTER("bor_info.data")       // 备注信息
                });

            // 写入单条数据（第2行）
            int row = 2;
            ex->setCellValue(row, 1, result->goodsName );
            ex->setCellValue(row, 2, result->pid );
            ex->setCellValue(row, 3, result->attr );
            ex->setCellValue(row, 4, result->unit);
            ex->setCellValue(row, 5, result->warehouse);
            ex->setCellValue(row, 6, std::to_string(result->price));
            ex->setCellValue(row, 7, std::to_string(result->nums));
            ex->setCellValue(row, 8, std::to_string(result->handle));
            ex->setCellValue(row, 9, std::to_string(result->discount));
            ex->setCellValue(row, 10, std::to_string(result->dsc));
            ex->setCellValue(row, 11, std::to_string(result->total));
            ex->setCellValue(row, 12, std::to_string(result->tax));
            ex->setCellValue(row, 13, std::to_string(result->tat));
            ex->setCellValue(row, 14, std::to_string(result->tpt));
            ex->setCellValue(row, 15, result->data);

            ex->setRowProperties(row);
        });

    // 组装下发数据
    const char* charData = reinterpret_cast<const char*>(buff.data());
    auto fstring = String(charData, buff.size());

    // 创建响应头
    auto response = createResponse(Status::CODE_200, fstring);

    // 设置响应头信息
    std::string filename = "rp-bor_info-" + SimpleDateTimeFormat::format() + ".xlsx";
    response->putHeader("Content-Disposition", "attachment; filename=" + filename);
    response->putHeader(Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    return response;
}