
#include "SreDAO.h"

std::string SreDAO::queryConditionBuilder(const SreListQuery::Wrapper& query, SqlParams& params) {
    std::stringstream sqlCondition;
    sqlCondition << " WHERE 1=1";

    // 拼接退货单编号条件
    if (query->number) {
        sqlCondition << " AND `number` LIKE CONCAT('%',?,'%')";
        SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
    }

    // 拼接客户条件
    if (query->customer) {
        sqlCondition << " AND `customer`=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
    }

    // 拼接关联人员条件
    if (query->people) {
        sqlCondition << " AND `people`=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->people.getValue(""));
    }

    // 拼接开始时间条件
    if (query->begintime) {
        sqlCondition << " AND `time` >= ?";
        SQLPARAMS_PUSH(params, "dt", std::string, query->begintime.getValue(""));
    }

    // 拼接结束时间条件
    if (query->endtime) {
        sqlCondition << " AND `time` <= ?";
        SQLPARAMS_PUSH(params, "dt", std::string, query->endtime.getValue(""));
    }

    // 拼接制单人条件
    if (query->user) {
        sqlCondition << " AND `user`=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
    }

    // 拼接审核状态条件（Int8转char）
    if (query->examine) {
        sqlCondition << " AND `examine`=?";
        SQLPARAMS_PUSH(params, "c", char, static_cast<char>(query->examine.getValue(0)));
    }

    // 拼接核销状态条件（Int8转char）
    if (query->nucleus) {
        sqlCondition << " AND `nucleus`=?";
        SQLPARAMS_PUSH(params, "c", char, static_cast<char>(query->nucleus.getValue(0)));
    }

    // 拼接费用状态条件（Int8转char）
    if (query->cse) {
        sqlCondition << " AND `cse`=?";
        SQLPARAMS_PUSH(params, "c", char, static_cast<char>(query->cse.getValue(0)));
    }

    // 拼接发票状态条件（Int8转char）
    if (query->invoice) {
        sqlCondition << " AND `invoice`=?";
        SQLPARAMS_PUSH(params, "c", char, static_cast<char>(query->invoice.getValue(0)));
    }

    // 拼接核对状态条件（Int8转char）
    if (query->check) {
        sqlCondition << " AND `check`=?";
        SQLPARAMS_PUSH(params, "c", char, static_cast<char>(query->check.getValue(0)));
    }

    // 拼接备注信息条件
    if (query->data) {
        sqlCondition << " AND `data` LIKE CONCAT('%',?,'%')";
        SQLPARAMS_PUSH(params, "s", std::string, query->data.getValue(""));
    }

    return sqlCondition.str();
}

uint64_t SreDAO::count(const SreListQuery::Wrapper& query) {
    SqlParams params;
    std::string sql = "SELECT COUNT(*) FROM `sre` ";
    sql += queryConditionBuilder(query, params);
    return sqlSession->executeQueryNumerical(sql, params);
}

//std::list<PtrSreDO> SreDAO::selectWithPage(const SreListQuery::Wrapper& query) {
//    SqlParams params;
//    std::string sql = "SELECT * FROM `sre` ";
//    sql += queryConditionBuilder(query, params);
//
//    // 构建排序语句
//    sql += " ORDER BY `time` DESC, `id` DESC ";
//
//    // 分页逻辑：页码从1开始，offset = (页码-1)*页大小
//    int offset = (query->pageIndex - 1) * query->pageSize;
//    sql += " LIMIT ?, ?";
//    SQLPARAMS_PUSH(params, "i", int, offset);
//    SQLPARAMS_PUSH(params, "i", int, query->pageSize);
//
//    // 调用模板化的 executeQuery，通过 SreMapper 映射数据
//    /*auto result = sqlSession->executeQuery<PtrSreDO>(sql, SreMapper(), params);
//    return result;*/
//}
//
//PtrSreDO SreDAO::selectById(const std::string& id) {
//    if (id.empty()) return nullptr;
//
//    SqlParams params;
//    std::string sql = "SELECT * FROM `sre` WHERE `id`=?";
//    SQLPARAMS_PUSH(params, "s", std::string, id);
//
//    // 调用 executeQueryOne（查询单条数据）
//    /*return sqlSession->executeQueryOne<PtrSreDO>(sql, SreMapper(), params);*/
//}
//
////bool SreDAO::insert(const PtrSreDO& sreDO) {
////    if (!sreDO) return false;
////
////    SqlParams params;
////    std::string sql = "INSERT INTO `sre` (`id`, `source`, `frame`, `customer`, `time`, `number`, `total`, `actual`, `money`, `cost`, `account`, `people`, `logistics`, `file`, `data`, `more`, `examine`, `nucleus`, `cse`, `invoice`, `check`, `user`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
////
////    // 通过公共getter方法获取字段值
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getId());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getSource());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getFrame());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getCustomer());
////    SQLPARAMS_PUSH(params, "dt", std::string, sreDO->getTime());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getNumber());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getTotal());
////    SQLPARAMS_PUSH(params, "d", double, sreDO->getActual());
////    SQLPARAMS_PUSH(params, "d", double, sreDO->getMoney());
////    SQLPARAMS_PUSH(params, "d", double, sreDO->getCost());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getAccount());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getPeople());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getLogistics());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getFile());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getData());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getMore());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getExamine());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getNucleus());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getCse());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getInvoice());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getCheck());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getUser());
////
////    return sqlSession->executeUpdate(sql, params) > 0;
////}
////
////bool SreDAO::update(const PtrSreDO& sreDO) {
////    if (!sreDO || sreDO->getId().empty()) return false;
////
////    SqlParams params;
////    std::string sql = "UPDATE `sre` SET `source`=?, `frame`=?, `customer`=?, `time`=?, `number`=?, `total`=?, `actual`=?, `money`=?, `cost`=?, `account`=?, `people`=?, `logistics`=?, `file`=?, `data`=?, `more`=?, `examine`=?, `nucleus`=?, `cse`=?, `invoice`=?, `check`=?, `user`=? WHERE `id`=?";
////
////    // 通过公共getter方法获取字段值
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getSource());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getFrame());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getCustomer());
////    SQLPARAMS_PUSH(params, "dt", std::string, sreDO->getTime());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getNumber());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getTotal());
////    SQLPARAMS_PUSH(params, "d", double, sreDO->getActual());
////    SQLPARAMS_PUSH(params, "d", double, sreDO->getMoney());
////    SQLPARAMS_PUSH(params, "d", double, sreDO->getCost());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getAccount());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getPeople());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getLogistics());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getFile());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getData());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getMore());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getExamine());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getNucleus());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getCse());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getInvoice());
////    SQLPARAMS_PUSH(params, "c", char, sreDO->getCheck());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getUser());
////    SQLPARAMS_PUSH(params, "s", std::string, sreDO->getId()); // WHERE条件绑定id
////
////    return sqlSession->executeUpdate(sql, params) > 0;
////}
//
//bool SreDAO::deleteById(const std::string& id) {
//    if (id.empty()) return false;
//
//    SqlParams params;
//    std::string sql = "DELETE FROM `sre` WHERE `id`=?";
//    SQLPARAMS_PUSH(params, "s", std::string, id);
//    return sqlSession->executeUpdate(sql, params) > 0;
//}
//
//std::list<PtrSreDO> SreDAO::selectByNumber(const std::string& number) {
//    if (number.empty()) return {};
//
//    SqlParams params;
//    std::string sql = "SELECT * FROM `sre` WHERE `number` LIKE CONCAT('%',?,'%') ORDER BY `time` DESC";
//    SQLPARAMS_PUSH(params, "s", std::string, number);
//    /*return sqlSession->executeQuery<PtrSreDO>(sql, SreMapper(), params);*/
//}
//
//std::list<PtrSreDO> SreDAO::selectByCustomer(const std::string& customerId) {
//    if (customerId.empty()) return {};
//
//    SqlParams params;
//    std::string sql = "SELECT * FROM `sre` WHERE `customer`=? ORDER BY `time` DESC";
//    SQLPARAMS_PUSH(params, "s", std::string, customerId);
//    /*return sqlSession->executeQuery<PtrSreDO>(sql, SreMapper(), params);*/
//}
//
//std::list<PtrSreDO> SreDAO::selectByExamine(char examine) {
//    SqlParams params;
//    std::string sql = "SELECT * FROM `sre` WHERE `examine`=? ORDER BY `time` DESC";
//    SQLPARAMS_PUSH(params, "c", char, examine);
//    /*return sqlSession->executeQuery<PtrSreDO>(sql, SreMapper(), params);*/
//}

