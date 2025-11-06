#define _CRT_SECURE_NO_WARNINGS
#include "stdafx.h"
#include "InventoryBalanceReportController.h"
#include "service/inventory_balance_report/InventoryBalanceReportService.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"
#include <sstream>
#include <iomanip>
#include <set>
#include <map>
#include <iostream>

InventoryBalanceReportPageVO::Wrapper InventoryBalanceReportController::execQueryIBR(const InventoryBalanceReportQuery::Wrapper& query)
{
    // 定义返回对象
    auto pageVo = InventoryBalanceReportPageVO::createShared();
    
    // 必选字段非空校验：截止日期不能为空
    if (!query->end_date) {
        pageVo->init(nullptr, RS_PARAMS_INVALID);
        return pageVo;
    }

    try {
        // 调用 Service 层查询数据
        InventoryBalanceReportService service;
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

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> InventoryBalanceReportController::execQueryIBRX(const InventoryBalanceReportQuery::Wrapper& query)
{
    try {
        // 必选字段非空校验：截止日期不能为空
        if (!query) {
            auto errorResponse = createResponse(Status::CODE_400, "参数错误：查询参数为空");
            return errorResponse;
        }
        
        if (!query->end_date) {
            auto errorResponse = createResponse(Status::CODE_400, "参数错误：截止日期不能为空");
            return errorResponse;
        }
        // 如果 pageSize 为 0 或未设置，则导出全部数据；否则按分页参数导出
        auto exportQuery = InventoryBalanceReportQuery::createShared();
        exportQuery->end_date = query->end_date;
        exportQuery->product_name = query->product_name;
        exportQuery->warehouse_names = query->warehouse_names;
        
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
        std::cout << "[DEBUG] 库存余额报表导出: 开始调用Service层查询" << std::endl;
        InventoryBalanceReportService service;
        auto pageDTO = service.listAll(exportQuery);
        
        // 添加日志输出（用于调试）
        std::cout << "[DEBUG] 库存余额报表导出: 查询完成, pageDTO=" << (pageDTO ? "非空" : "空") << std::endl;
        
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
        
        // 收集所有仓库名称，用于动态生成表头
        std::cout << "[DEBUG] 库存余额报表导出: 开始收集仓库名称" << std::endl;
        std::set<std::string> warehouseSet;
        for (const auto& dto : *dataList) {
            if (!dto) {
                continue; // 跳过空指针
            }
            if (dto->room) {
                for (const auto& room : *dto->room) {
                    if (room && room->warehouse_name) {
                        std::string warehouseName = room->warehouse_name->c_str();
                        // 跳过汇总标识
                        if (warehouseName != "sum_warehouse") {
                            warehouseSet.insert(warehouseName);
                        }
                    }
                }
            }
        }
        std::cout << "[DEBUG] 库存余额报表导出: 收集到仓库数量=" << warehouseSet.size() << std::endl;
        
        // 将仓库名称转换为有序列表
        std::vector<std::string> warehouseList(warehouseSet.begin(), warehouseSet.end());
        
        // 检查是否有仓库数据
        if (warehouseList.empty() && dataList->size() > 0) {
            // 如果没有仓库数据但有商品数据，可能是数据结构问题
            // 这种情况下仍然尝试导出，但只导出商品基本信息和汇总数据
        }
        
        // 将数据写入到Excel中
        std::vector<std::uint8_t> buff;
        try {
            std::cout << "[DEBUG] 库存余额报表导出: 开始生成Excel, 数据行数=" << dataList->size() << std::endl;
            buff = ExcelComponent().writeVectorToBuff("库存余额报表",
                [&dataList, &warehouseList](ExcelComponent* ex) {
                    try {
                        // 构建表头：商品编号、商品名称、单位 + 每个仓库的（成本、数量、总成本）
                        std::vector<std::string> headers;
                        headers.push_back(ZH_WORDS_GETTER("inventory_balance_report.field.good_number"));
                        headers.push_back(ZH_WORDS_GETTER("inventory_balance_report.field.good_name"));
                        headers.push_back(ZH_WORDS_GETTER("inventory_balance_report.field.good_unit"));
                        
                        // 为每个仓库添加三列：成本、数量、总成本
                        for (const auto& warehouseName : warehouseList) {
                            headers.push_back(warehouseName + "-" + ZH_WORDS_GETTER("inventory_balance_report.field.cost"));
                            headers.push_back(warehouseName + "-" + ZH_WORDS_GETTER("inventory_balance_report.field.qty"));
                            headers.push_back(warehouseName + "-" + ZH_WORDS_GETTER("inventory_balance_report.field.total_cost"));
                        }
                        
                        // 添加汇总列
                        headers.push_back(ZH_WORDS_GETTER("inventory_balance_report.field.summary_cost"));
                        headers.push_back(ZH_WORDS_GETTER("inventory_balance_report.field.summary_nums"));
                        headers.push_back(ZH_WORDS_GETTER("inventory_balance_report.field.summary_total_cost"));
                        
                        // 写入表头
                        if (ex) {
                            ex->addHeader(headers);
                        } else {
                            throw std::runtime_error("ExcelComponent指针为空");
                        }
                        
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
                            
                            // 商品编号
                            ex->setCellValue(row, col++, dto->number ? dto->number->c_str() : "");
                            // 商品名称
                            ex->setCellValue(row, col++, dto->name ? dto->name->c_str() : "");
                            // 单位
                            ex->setCellValue(row, col++, dto->unit ? dto->unit->c_str() : "");
                            
                            // 创建仓库数据映射（仓库名称 -> 仓库DTO）
                            std::map<std::string, InventoryRoomDTO::Wrapper> warehouseMap;
                            InventoryRoomDTO::Wrapper summaryRoom = nullptr;
                            
                            // 安全地访问room列表
                            if (dto->room && dto->room->size() > 0) {
                                for (const auto& room : *dto->room) {
                                    if (room && room->warehouse_name) {
                                        std::string warehouseName = room->warehouse_name->c_str();
                                        if (warehouseName == "sum_warehouse") {
                                            // 汇总数据
                                            summaryRoom = room;
                                        } else {
                                            // 普通仓库数据
                                            warehouseMap[warehouseName] = room;
                                        }
                                    }
                                }
                            }
                            
                            // 为每个仓库写入数据（成本、数量、总成本）
                            for (const auto& warehouseName : warehouseList) {
                                auto it = warehouseMap.find(warehouseName);
                                if (it != warehouseMap.end() && it->second) {
                                    // 有该仓库的数据
                                    auto room = it->second;
                                    // 成本（保留2位小数）
                                    std::ostringstream costStream;
                                    costStream << std::fixed << std::setprecision(2) << (room->cost ? *room->cost : 0.0);
                                    ex->setCellValue(row, col++, costStream.str());
                                    // 数量（保留2位小数）
                                    std::ostringstream qtyStream;
                                    qtyStream << std::fixed << std::setprecision(2) << (room->qty ? *room->qty : 0.0);
                                    ex->setCellValue(row, col++, qtyStream.str());
                                    // 总成本（保留2位小数）
                                    std::ostringstream totalCostStream;
                                    totalCostStream << std::fixed << std::setprecision(2) << (room->total_cost ? *room->total_cost : 0.0);
                                    ex->setCellValue(row, col++, totalCostStream.str());
                                } else {
                                    // 没有该仓库的数据，填入空值
                                    ex->setCellValue(row, col++, "");
                                    ex->setCellValue(row, col++, "");
                                    ex->setCellValue(row, col++, "");
                                }
                            }
                            
                            // 写入汇总数据
                            if (summaryRoom) {
                                // 汇总成本（保留2位小数）
                                std::ostringstream summaryCostStream;
                                summaryCostStream << std::fixed << std::setprecision(2) << (summaryRoom->cost ? *summaryRoom->cost : 0.0);
                                ex->setCellValue(row, col++, summaryCostStream.str());
                                // 汇总数量（保留2位小数）
                                std::ostringstream summaryQtyStream;
                                summaryQtyStream << std::fixed << std::setprecision(2) << (summaryRoom->qty ? *summaryRoom->qty : 0.0);
                                ex->setCellValue(row, col++, summaryQtyStream.str());
                                // 汇总总成本（保留2位小数）
                                std::ostringstream summaryTotalCostStream;
                                summaryTotalCostStream << std::fixed << std::setprecision(2) << (summaryRoom->total_cost ? *summaryRoom->total_cost : 0.0);
                                ex->setCellValue(row, col++, summaryTotalCostStream.str());
                            } else {
                                // 没有汇总数据，填入空值
                                ex->setCellValue(row, col++, "");
                                ex->setCellValue(row, col++, "");
                                ex->setCellValue(row, col++, "");
                            }
                            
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
            std::cerr << "[ERROR] 库存余额报表导出异常: " << errorMsg << std::endl;
            auto errorResponse = createResponse(Status::CODE_500, errorMsg);
            return errorResponse;
        }
        
        // 检查生成的缓冲区是否为空
        if (buff.empty()) {
            auto errorResponse = createResponse(Status::CODE_500, "Excel生成失败: 生成的缓冲区为空");
            return errorResponse;
        }
        
        // 组装下发数据
        std::cout << "[DEBUG] 库存余额报表导出: Excel生成完成, 缓冲区大小=" << buff.size() << std::endl;
        
        const char* charData = reinterpret_cast<const char*>(buff.data());
        auto fstring = String(charData, buff.size());
        
        // 创建响应头
        auto response = createResponse(Status::CODE_200, fstring);
        if (!response) {
            std::cerr << "[ERROR] 库存余额报表导出: 创建响应失败" << std::endl;
            auto errorResponse = createResponse(Status::CODE_500, "服务器内部错误: 创建响应失败");
            return errorResponse;
        }
        
        // 设置响应头信息
        try {
            std::string filename = "库存余额报表-" + SimpleDateTimeFormat::format("%Y%m%d_%H%M%S");
            // 如果使用了分页，在文件名中添加分页信息
            if (pageSize > 0) {
                filename += "-第" + std::to_string(exportQuery->pageIndex.getValue(1)) + "页";
            }
            filename += ".xlsx";
            response->putHeader("Content-Disposition", "attachment; filename=" + filename);
            response->putHeader(Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        }
        catch (const std::exception& e) {
            std::cerr << "[ERROR] 库存余额报表导出: 设置响应头失败: " << e.what() << std::endl;
            // 即使设置响应头失败，也返回响应
        }
        
        std::cout << "[DEBUG] 库存余额报表导出: 导出成功" << std::endl;
        return response;
    }
    catch (const std::exception& e) {
        // 异常处理：输出详细错误信息以便调试
        std::string errorMsg = "服务器内部错误: ";
        errorMsg += e.what();
        std::cerr << "[ERROR] 库存余额报表导出异常(外层): " << errorMsg << std::endl;
        auto errorResponse = createResponse(Status::CODE_500, errorMsg);
        return errorResponse;
    }
    catch (...) {
        // 捕获所有其他异常
        std::cerr << "[ERROR] 库存余额报表导出异常(外层): 未知异常" << std::endl;
        auto errorResponse = createResponse(Status::CODE_500, "服务器内部错误: 未知异常");
        return errorResponse;
    }
}