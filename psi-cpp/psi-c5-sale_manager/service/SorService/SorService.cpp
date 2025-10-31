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
    return dao.deleteById(idStr); // 传 const char*
}

SorAuditResultVO::Wrapper SorService::batchApprove(const SorAuditDTO::Wrapper& dto)
{
    auto result = SorAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;

    if (!dto || !dto->orderIds) {
        return result;
    }

    SorDAO dao;

    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount= result->failureCount+1;
            continue;
        }

        try {
            if (dao.approveById(id->c_str())) {
                result->successCount= result->successCount+1;
            }
            else {
                result->failureCount= result->failureCount+1;
            }
        }
        catch (...) {
            result->failureCount= result->failureCount+1;
        }
    }

    return result;
}

// 批量反审核
SorAuditResultVO::Wrapper SorService::batchUnapprove(const SorAuditDTO::Wrapper& dto)
{
    auto result = SorAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;

    if (!dto || !dto->orderIds) {
        return result;
    }

    SorDAO dao;

    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount= result->failureCount+1;
            continue;
        }

        try {
            if (dao.unapproveById(id->c_str())) {
                result->successCount= result->successCount+1;
            }
            else {
                result->failureCount= result->failureCount+1;
            }
        }
        catch (...) {
            result->failureCount= result->failureCount+1;
        }
    }

    return result;
}