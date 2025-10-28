#pragma once
#ifndef _SELL_DAO_
#define _SELL_DAO_

#include "BaseDAO.h"                  // 项目基础DAO类
#include "domain/do/SreDO.h"    
#include "domain/do/SreInfoDO.h"
#include "SreMapper.h"

// 主表+明细表关联数据结构（使用智能指针）
struct SreDetailDO {
    PtrSreDO mainDO;                      // 销售退货单主表智能指针
    std::vector<PtrSreInfoDO> itemDOList; // 销售退货单明细表智能指针列表
};

class SreDAO : public BaseDAO {
public:
    // 1. 查询简单报表数据（主表）
    std::vector<PtrSreDO> querySimpleList(
        const std::string& startDate,
        const std::string& endDate,
        int examineStatus
    );

    // 2. 查询详细报表数据（主表+明细表关联）
    std::vector<SreDetailDO> queryDetailList(
        const std::string& orderNoLike,
        const std::string& customer,
        int examineStatus
    );

    // 3. 更新销售退货单
    bool update(const std::shared_ptr<SreDO>& sreDO);
};

#endif // !_SELL_DAO_