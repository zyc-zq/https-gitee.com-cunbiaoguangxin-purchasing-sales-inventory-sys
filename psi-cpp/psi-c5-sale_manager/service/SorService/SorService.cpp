#include "stdafx.h"
#include "SorService.h"

bool SorService::deleteById(const oatpp::String& id)
{
    if (!id || id->empty()) {
        return false;
    }
    const char* idStr = id->c_str();
    SorDAO dao;
    if (idStr == nullptr) {
        return false;
    }
    return dao.deleteById(idStr);
}

// 批量删除销售订单
SorDeleteResultVO::Wrapper SorService::batchDelete(const SorDeleteDTO::Wrapper& dto)
{
    auto result = SorDeleteResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) {
        return result;
    }

    SorDAO dao;

    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }

        try {
            if (deleteById(id)) {
                result->successCount = result->successCount + 1;
            }
            else {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
            }
        }
        catch (...) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
        }
    }

    return result;
}

// 批量审核 - 保留带失败订单ID列表的版本
SorAuditResultVO::Wrapper SorService::batchApprove(const SorAuditDTO::Wrapper& dto)
{
    auto result = SorAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) {
        return result;
    }

    SorDAO dao;

    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }

        try {
            if (dao.approveById(id->c_str())) {
                result->successCount = result->successCount + 1;
            }
            else {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
            }
        }
        catch (...) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
        }
    }

    return result;
}

// 批量反审核 - 保留带失败订单ID列表的版本
SorAuditResultVO::Wrapper SorService::batchUnapprove(const SorAuditDTO::Wrapper& dto)
{
    auto result = SorAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) {
        return result;
    }

    SorDAO dao;

    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }

        try {
            if (dao.unapproveById(id->c_str())) {
                result->successCount = result->successCount + 1;
            }
            else {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
            }
        }
        catch (...) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
        }
    }

    return result;
}