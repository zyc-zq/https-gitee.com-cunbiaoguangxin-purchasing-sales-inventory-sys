
#pragma once
#ifndef _SRE_DAO_
#define _SRE_DAO_

#include "BaseDAO.h"                  // 项目基础DAO类
#include "domain/do/SreDO.h"         // 销售退货单主表DO
#include "SreMapper.h"
#include "domain/query/SaleReturnOrderQuery.h"  // 查询参数头文件

class SreDAO : public BaseDAO {
public:
    // 1. 条件构建器：拼接销售退货单列表的查询条件
    std::string queryConditionBuilder(const SreListQuery::Wrapper& query, SqlParams& params);

    // 2. 统计符合条件的销售退货单数量
    uint64_t count(const SreListQuery::Wrapper& query);

    // 3. 分页查询销售退货单列表
    std::list<PtrSreDO> selectWithPage(const SreListQuery::Wrapper& query);

    // 4. 按ID查询销售退货单详情
    PtrSreDO selectById(const std::string& id);

    // 5. 新增销售退货单
    bool insert(const PtrSreDO& sreDO);

    // 6. 更新销售退货单
    bool update(const PtrSreDO& sreDO);

    // 7. 按ID删除销售退货单
    bool deleteById(const std::string& id);

    // 8. 按退货单号查询
    std::list<PtrSreDO> selectByNumber(const std::string& number);

    // 9. 按客户查询
    std::list<PtrSreDO> selectByCustomer(const std::string& customerId);

    // 10. 按审核状态查询
    std::list<PtrSreDO> selectByExamine(char examine);


};

#endif // !_SRE_DAO_