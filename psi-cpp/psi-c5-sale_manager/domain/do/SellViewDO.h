#pragma once
#pragma once
#ifndef _SELL_VIEW_DO_
#define _SELL_VIEW_DO_
#include "DoInclude.h"
#include "domain/query/SellQuery.h"  
#include "domain/do/SellInfoDO.h"
#include"SellDo.h"
#include"SellInfoDO.h"
//   这里为了避免未定义问题实现了SellDO和SellInfoDO，将下面两个类删除再#include你们实现的就行，替换时最后面有注意事项
class SellViewDO : public SellDO, public SellInfoDO {
public:

    // 1. 客户相关（列表/报表场景需用）
    MYSQL_SYNTHESIZE(string, customerName, CustomerName); // 客户ID对应的客户名称（关联customer表）

    // 2. 仓库相关（报表场景需用）
    MYSQL_SYNTHESIZE(string, warehouseName, WarehouseName); // 仓库ID对应的仓库名称（关联warehouse表）

    // 3. 商品明细（详情/报表场景需用）
    MYSQL_SYNTHESIZE(std::vector<PtrSellInfoDO>, items, Items); // 商品明细列表（关联sell_info表）

    // 4. 状态名称（所有场景可能需用）
    MYSQL_SYNTHESIZE(string, examineStatusName, ExamineStatusName); // 审核状态编码对应的名称（关联examine_dict表）

public:
    // 构造函数：复用父类SellDO的构造（自动关联sell表字段）
    SellViewDO() : SellDO() {}

    //// 便捷构造：从主表DO初始化，快速填充核心字段
    //explicit SellViewDO(PtrSellDO mainDO) {
    //  if (mainDO) {
    //        this->id = mainDO->id;
    //        this->number = mainDO->number;
    //        this->customer = mainDO->customer;
    //        this->time = mainDO->time;
    //        this->total = mainDO->total;
    //        this->examine = mainDO->examine;
    //        // ... 其他主表字段按需复制（根据SellDO的实际字段补充）
    //    }
    //}
};

// 定义一个用户实体的智能指针
typedef std::shared_ptr<SellViewDO> PtrSellViewDO;

#endif // !_SELL_VIEW_DO_