#include "stdafx.h"
#include "SellService.h"

bool SellService::importData(const PayloadDTO& payload, const SellImportDTO::Wrapper& dto) {
	// TODO: 参数校验（必填项、取值范围、时间格式等）
	SellDAO dao;
	std::string sell_uuid;
	return dao.importData(payload, dto, sell_uuid);
}

SellAuditResultVO::Wrapper
SellService::batchApprove(const SellAuditDTO::Wrapper& dto) {
    auto result = SellAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) return result;

    SellDAO dao;
    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }
        try {
            // 已审核则直接算失败（也可算成功，看你业务口径）
            if (dao.isOrderApproved(id)) {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
                continue;
            }
            if (dao.approveById(id)) {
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

SellAuditResultVO::Wrapper
SellService::batchUnapprove(const SellAuditDTO::Wrapper& dto) {
    auto result = SellAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) return result;

    SellDAO dao;
    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }
        try {
            // 未审核则无法反审核（业务口径同上）
            if (!dao.isOrderApproved(id)) {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
                continue;
            }
            if (dao.unapproveById(id)) {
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