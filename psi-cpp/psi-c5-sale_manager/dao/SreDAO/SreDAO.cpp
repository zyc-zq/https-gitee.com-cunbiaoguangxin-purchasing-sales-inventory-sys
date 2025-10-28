#include "SreDAO.h"

std::vector<PtrSreDO> SreDAO::querySimpleList(
    const std::string& startDate,
    const std::string& endDate,
    int examineStatus
) {
    SqlParams params;
    std::string sql = "SELECT * FROM `sre` WHERE 1=1";

    // 拼接时间范围条件
    if (!startDate.empty()) {
        sql += " AND `time` >= ?";
        SQLPARAMS_PUSH(params, "dt", std::string, startDate);
    }
    if (!endDate.empty()) {
        sql += " AND `time` <= ?";
        SQLPARAMS_PUSH(params, "dt", std::string, endDate);
    }
    // 拼接审核状态条件
    if (examineStatus != -1) {
        sql += " AND `examine` = ?";
        SQLPARAMS_PUSH(params, "i", int, examineStatus);
    }
        
    //// 执行查询：模板参数指定为SreDO::PtrSreDO，Mapper为SreMapper
    //auto result = sqlSession->executeQuery<PtrSreDO>(sql, SreMapper(), params);
    //return result;
     // 执行查询，获取list结果
    auto listResult = sqlSession->executeQuery<PtrSreDO>(sql, SreMapper(), params);

    // 将list转换为vector
    std::vector<PtrSreDO> vectorResult;
    vectorResult.reserve(listResult.size()); // 预分配内存提升效率
    for (auto& item : listResult) {
        vectorResult.push_back(item);
    }
    return vectorResult;
}

std::vector<SreDetailDO> SreDAO::queryDetailList(
    const std::string& orderNoLike,
    const std::string& customer,
    int examineStatus
) {
    std::vector<SreDetailDO> resultList;

    // 步骤1：查询主表列表（复用主表查询逻辑，只取关键字段）
    SqlParams mainParams;
    std::string mainSql = R"(
        SELECT `id`, `number`, `customer`, `time`, `total`, `examine`, `data` 
        FROM `sre` 
        WHERE 1=1
    )";
    if (!orderNoLike.empty()) {
        mainSql += " AND `id` LIKE CONCAT('%', ?, '%')";
        SQLPARAMS_PUSH(mainParams, "s", std::string, orderNoLike);
    }
    if (!customer.empty()) {
        mainSql += " AND `customer` = ?";
        SQLPARAMS_PUSH(mainParams, "s", std::string, customer);
    }
    if (examineStatus != -1) {
        mainSql += " AND `examine` = ?";
        SQLPARAMS_PUSH(mainParams, "i", int, examineStatus);
    }
    // 执行主表查询，返回智能指针列表
    auto mainDOList = sqlSession->executeQuery<PtrSreDO>(mainSql, SreMapper(), mainParams);

    // 步骤2：对每个主表，查询对应的明细表
    for (const auto& mainDO : mainDOList) {
        SreDetailDO detail;
        detail.mainDO = mainDO;

        // 查询明细表：sre_info WHERE pid = 主表ID
        SqlParams itemParams;
        std::string itemSql = "SELECT * FROM `sre_info` WHERE `pid` = ?";
        SQLPARAMS_PUSH(itemParams, "s", std::string, mainDO->getId());
        // 执行明细表查询，返回智能指针列表
        auto itemDOList = sqlSession->executeQuery<PtrSreInfoDO>(itemSql, SreInfoMapper(), itemParams);

        // 转换为vector并赋值
        detail.itemDOList = std::vector<PtrSreInfoDO>(itemDOList.begin(), itemDOList.end());
        resultList.push_back(detail);
    }

    return resultList;
}

bool SreDAO::update(const PtrSreDO& sreDO) {
    if (!sreDO || sreDO->getId().empty()) return false;

    SqlParams params;
    std::string sql = R"(
        UPDATE `sre` 
        SET `customer`=?, `time`=?, `data`=?, `logistics`=?, `file`=?, `more`=?, `examine`=? 
        WHERE `id`=?
    )";

    // 按字段顺序绑定参数（使用智能指针的getter方法）
    //SQLPARAMS_PUSH(params, "s", std::string, sreDO->getCustomer());
    SQLPARAMS_PUSH(params, "dt", std::string, sreDO->getTime());
    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getData());
    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getLogistics());
    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getFile());
    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getMore());
    SQLPARAMS_PUSH(params, "i", int, sreDO->getExamine());
    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getId());

    return sqlSession->executeUpdate(sql, params) > 0;
}