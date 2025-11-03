#include "SellService.h"
#include <iostream>

SalenoteDeleteResultVO::Wrapper SellService::batchDelete(const SalenoteDeleteDTO::Wrapper& dto)
{
    auto result = SalenoteDeleteResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) {
        return result;
    }

    for (const auto& id : *dto->orderIds) {
        if (!id) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }

        if (id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }

        try {
            std::string idStr = id->c_str();
            if (sellDAO.deleteById(idStr)) {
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