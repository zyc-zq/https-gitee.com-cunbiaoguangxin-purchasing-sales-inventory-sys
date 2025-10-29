
#pragma once
#ifndef _SRE_DAO_
#define _SRE_DAO_

#include "BaseDAO.h"                  // 项目基础DAO类
#include "domain/do/SreDO.h"         // 销售退货单主表DO
#include "SreMapper.h"
#include "domain/query/SaleReturnOrderQuery.h"  // 查询参数头文件

class SreDAO : public BaseDAO
{
    //根据query构建sql语句用于筛选符合条件的商品
    inline std::string queryConditionBuilder(const SreListQuery::Wrapper& query, SqlParams& params);
    //构建query构建sql语句用于为筛选出的结果排序
    inline std::string queryOrderBuilder(const SreListQuery::Wrapper& query, SqlParams& params);
public:
    //统计数据条数
    uint64_t count(const SreListQuery::Wrapper& query);
    //分页查询数据
    std::list<PtrSreViewDO> selectWithPage(const SreListQuery::Wrapper& query);

    // 4. 按ID查询销售退货单详情
    PtrSreViewDO selectById(const std::string& id);

    // 5. 新增销售退货单
    bool insert(const PtrSreViewDO& sreDO);

    // 6. 更新销售退货单
    bool update(const PtrSreViewDO& sreDO);

    // 7. 按ID删除销售退货单
    bool deleteById(const std::string& id);

    // 8. 按退货单号查询
    std::list<PtrSreViewDO> selectByNumber(const std::string& number);

    // 9. 按客户查询
    std::list<PtrSreViewDO> selectByCustomer(const std::string& customerId);

    // 10. 按审核状态查询
    std::list<PtrSreViewDO> selectByExamine(char examine);
};

#endif // !_SRE_DAO_