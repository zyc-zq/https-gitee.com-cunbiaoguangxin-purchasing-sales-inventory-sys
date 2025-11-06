#define _CRT_SECURE_NO_WARNINGS
#include "stdafx.h"
#include "AccountPayableAgingReportController.h"
#include "service/account_payable_aging_report/AccountPayableAgingReportService.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"
#include <sstream>
#include <iomanip>

//查询接口
AccountPayableAgingReportPageVO::Wrapper AccountPayableAgingReportController::execQueryAPAR(const AccountPayableAgingReportQuery::Wrapper& query)
{
    // 定义返回对象
    auto pageVo = AccountPayableAgingReportPageVO::createShared();
    
    
    // 必选字段非空校验：类型不能为空
    if (!query->type) {
        pageVo->init(nullptr, RS_PARAMS_INVALID);
        return pageVo;
    }
    
    

    try {
        // 调用 Service 层查询数据
        AccountPayableAgingReportService service;
        auto pageDTO = service.listAll(query);
        
        // 将 Service 返回的 PageDTO 转换为 VO
        pageVo->init(pageDTO, RS_SUCCESS);
        
        return pageVo;
    }
    catch (const std::exception& e) {
        // 异常处理：使用 RS_SERVER_ERROR 表示服务器内部错误
        pageVo->init(nullptr, RS_SERVER_ERROR);
        return pageVo;
    }
}

//导出接口
std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> AccountPayableAgingReportController::execQueryAPARX(const AccountPayableAgingReportQuery::Wrapper& query)
{
    // 必选字段非空校验：类型不能为空
    if (!query->type) {
        auto errorResponse = createResponse(Status::CODE_400, "参数错误：类型不能为空");
        return errorResponse;
    }
    
    try {
        // 如果 pageSize 为 0 或未设置，则导出全部数据；否则按分页参数导出
        auto exportQuery = AccountPayableAgingReportQuery::createShared();
        exportQuery->supplier = query->supplier;
        exportQuery->start_date = query->start_date;
        exportQuery->end_date = query->end_date;
        exportQuery->type = query->type;
        
        // 使用查询参数中的分页信息，如果 pageSize 为 0 或未设置，则设置为 0 表示不分页
        uint64_t pageSize = query->pageSize ? query->pageSize.getValue(0) : 0;
        if (pageSize == 0) {
            // 不分页，导出全部数据
            exportQuery->pageIndex = v_uint64(1);
            exportQuery->pageSize = v_uint64(0);
        } else {
            // 使用分页参数
            exportQuery->pageIndex = query->pageIndex ? query->pageIndex : v_uint64(1);
            exportQuery->pageSize = query->pageSize;
        }
        
        // 调用查询接口的 Service 层获取数据（支持分页）
        AccountPayableAgingReportService service;
        auto pageDTO = service.listAll(exportQuery);
        
        // 检查pageDTO是否为空
        if (!pageDTO) {
            auto errorResponse = createResponse(Status::CODE_500, "服务器内部错误: 查询结果为空");
            return errorResponse;
        }
        
        // 从 PageDTO 中获取数据列表
        auto dataList = pageDTO->rows;
        if (!dataList || dataList->size() == 0) {
            auto errorResponse = createResponse(Status::CODE_404, "没有数据可导出");
            return errorResponse;
        }
        
        // 将数据写入到Excel中
        std::vector<std::uint8_t> buff;
        try {
            buff = ExcelComponent().writeVectorToBuff("应付账款明细报表",
                [&dataList](ExcelComponent* ex) {
                    try {
                        // 检查ExcelComponent指针
                        if (!ex) {
                            throw std::runtime_error("ExcelComponent指针为空");
                        }
                        
                        // 写入表头
                        ex->addHeader({
                            ZH_WORDS_GETTER("account_payable_aging_report.field.customer_name"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.category"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.frame"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.time"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.number"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.cw"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.pia"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.balance"),
                            ZH_WORDS_GETTER("account_payable_aging_report.field.data")
                        });
                        
                        // 写入数据行
                        int row = 2; // 从第2行开始（第1行是表头）
                        if (!dataList) {
                            throw std::runtime_error("数据列表为空");
                        }
                        
                        for (const auto& dto : *dataList) {
                            if (!dto) {
                                continue; // 跳过空指针
                            }
                            int col = 1;
                            
                            // 供应商名称
                            ex->setCellValue(row, col++, dto->customer_name ? dto->customer_name->c_str() : "");
                            // 单据类型
                            ex->setCellValue(row, col++, dto->category ? dto->category->c_str() : "");
                            // 所属组织
                            ex->setCellValue(row, col++, dto->frame ? dto->frame->c_str() : "");
                            // 单据时间
                            ex->setCellValue(row, col++, dto->time ? dto->time->c_str() : "");
                            // 单据编号
                            ex->setCellValue(row, col++, dto->number ? dto->number->c_str() : "");
                            
                            // 增加应付款（数值，保留2位小数）
                            std::ostringstream cwStream;
                            cwStream << std::fixed << std::setprecision(2) << (dto->cw ? *dto->cw : 0.0);
                            ex->setCellValue(row, col++, cwStream.str());
                            
                            // 增加预付款（数值，保留2位小数）
                            std::ostringstream piaStream;
                            piaStream << std::fixed << std::setprecision(2) << (dto->pia ? *dto->pia : 0.0);
                            ex->setCellValue(row, col++, piaStream.str());
                            
                            // 应付款余额（数值，保留2位小数）
                            std::ostringstream balanceStream;
                            balanceStream << std::fixed << std::setprecision(2) << (dto->balance ? *dto->balance : 0.0);
                            ex->setCellValue(row, col++, balanceStream.str());
                            
                            // 备注
                            ex->setCellValue(row, col++, dto->data ? dto->data->c_str() : "");
                            
                            row++;
                        }
                    }
                    catch (const std::exception& e) {
                        // Lambda内部的异常，重新抛出以便外层捕获
                        throw std::runtime_error(std::string("Excel生成错误: ") + e.what());
                    }
                    catch (...) {
                        throw std::runtime_error("Excel生成错误: 未知异常");
                    }
                });
        }
        catch (const std::exception& e) {
            // Excel生成过程中的异常
            std::string errorMsg = "Excel生成失败: ";
            errorMsg += e.what();
            auto errorResponse = createResponse(Status::CODE_500, errorMsg);
            return errorResponse;
        }
        
        // 检查生成的缓冲区是否为空
        if (buff.empty()) {
            auto errorResponse = createResponse(Status::CODE_500, "Excel生成失败: 生成的缓冲区为空");
            return errorResponse;
        }
        
        // 组装下发数据
        const char* charData = reinterpret_cast<const char*>(buff.data());
        auto fstring = String(charData, buff.size());
        
        // 创建响应头
        auto response = createResponse(Status::CODE_200, fstring);
        // 设置响应头信息
        std::string filename = "应付账款明细报表-" + SimpleDateTimeFormat::format("%Y%m%d_%H%M%S");
        // 如果使用了分页，在文件名中添加分页信息
        if (pageSize > 0) {
            filename += "-第" + std::to_string(exportQuery->pageIndex.getValue(1)) + "页";
        }
        filename += ".xlsx";
        response->putHeader("Content-Disposition", "attachment; filename=" + filename);
        response->putHeader(Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        
        return response;
    }
    catch (const std::exception& e) {
        // 异常处理：输出详细错误信息以便调试
        std::string errorMsg = "服务器内部错误: ";
        errorMsg += e.what();
        auto errorResponse = createResponse(Status::CODE_500, errorMsg);
        return errorResponse;
    }
    catch (...) {
        // 捕获所有其他异常
        auto errorResponse = createResponse(Status::CODE_500, "服务器内部错误: 未知异常");
        return errorResponse;
    }
}