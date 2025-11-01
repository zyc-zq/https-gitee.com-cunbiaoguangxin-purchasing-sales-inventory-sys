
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


