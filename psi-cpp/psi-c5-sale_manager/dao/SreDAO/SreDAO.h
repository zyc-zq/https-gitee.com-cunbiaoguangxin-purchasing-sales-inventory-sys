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
    // 1. 统计数据条数
    uint64_t count(const SreListQuery::Wrapper& query);

    // 2. 根据id查询数据条数
    uint64_t countById(const SreDetailQuery::Wrapper& query);

    // 3. 分页查询数据
    std::list<SreViewDO> selectWithPage(const SreListQuery::Wrapper& query);

    // 4. 按ID查询销售退货单详情
    std::list<SreViewDO> selectById(const SreDetailQuery::Wrapper& query);

    // 5. 新增销售退货单
    bool insert(const PtrSreDO& sreDO);

    // 6. 更新销售退货单
    bool update(const SreViewDO& sreDO);

    // 7. 按ID删除销售退货单
    bool delById(const std::string& id);

    // 8. 更新销售退货单核对状态
    bool updateCheckStatus(const std::string& id, int checkStatus);

    // 9. 按销售退货单号查询
    std::list<SreViewDO> selectByNumber(const std::string& number);

    // 10. 按客户查询
    std::list<SreViewDO> selectByCustomer(const std::string& customerId);

    // 11. 按审核状态查询
    std::list<SreViewDO> selectByExamine(char examine);
};

#endif // !_SRE_DAO_