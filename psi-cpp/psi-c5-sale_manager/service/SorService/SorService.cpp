#include "stdafx.h"
#include "SorService.h"

bool SorService:: removeData(const SorDeleteDTO::Wrapper& dto) {
    int deletedCount = 0;
    const auto& ids = dto->orderIds;
    SorDAO sordao;
    for (const auto& id : *ids) {
        if (!id || id->empty()) {
            continue; // 跳过无效ID
        }
        // 调用 DAO 删除单条记录
        if (!sordao.deleteById(id)) {
            // 策略：任一失败则整体失败（原子性）
            return false;
        }
    }
}