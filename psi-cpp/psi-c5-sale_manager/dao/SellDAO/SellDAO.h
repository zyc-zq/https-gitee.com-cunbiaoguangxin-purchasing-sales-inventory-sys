#pragma once
#ifndef _SELL_DAO_
#define _SELL_DAO_

#include "BaseDAO.h"                  // 项目基础DAO类
#include "domain/do/SellViewDO.h"    // 销售单主表DO    ——————这里整合时换成#include "domain/do/SellDO.h" 
#include "SellMapper.h"
#include "domain/dto/SellDTO.h"
class SellDAO : public BaseDAO {
public:
    // 1. 条件构建器：拼接销售单列表的查询条件
    std::string queryConditionBuilder(const SellListQuery::Wrapper& query, SqlParams& params);

    // 2. 统计符合条件的销售单数量
    uint64_t count(const SellListQuery::Wrapper& query);

    // 3. 分页查询销售单列表
    std::list<PtrSellDO> selectWithPage(const SellListQuery::Wrapper& query);

    // 4. 按ID查询销售单详情
    PtrSellDO selectById(const std::string& id);

    // 5. 新增销售单
    bool insert(const PtrSellDO& sellDO);

    // 6. 更新销售单
    bool update(const PtrSellDO& sellDO);

    // 7. 按ID删除销售单
    bool deleteById(const std::string& id);

    // 8.导入数据
    bool importData(const PayloadDTO& payload, const SellImportDTO::Wrapper& dto, std::string& sell_uuid);

    // 9.审核/反审核
    bool approveById(const std::string& id);    // examine = 1
    bool unapproveById(const std::string& id);  // examine = 0
    bool isOrderApproved(const std::string& id);
};


#endif // !_SELL_DAO_