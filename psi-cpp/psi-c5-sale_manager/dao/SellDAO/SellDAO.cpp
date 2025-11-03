#include "stdafx.h"
#include "SellDAO.h"
#include "id/UuidFacade.h"

std::string SellDAO::queryConditionBuilder(const SellListQuery::Wrapper& query, SqlParams& params) {
    std::stringstream sqlCondition;
    sqlCondition << " WHERE 1=1";

    // 拼接“单据编号”条件
    if (query->number) {
        sqlCondition << " AND `number`=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
    }

    // 拼接“客户名称”条件
    if (query->customer) {
        sqlCondition << " AND `customer`=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
    }

    // 拼接“销售人员”条件
    if (query->people) {
        sqlCondition << " AND `people`=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->people.getValue(""));
    }

    // 拼接“时间范围”条件（开始时间）
    if (query->begintime) {
        sqlCondition << " AND `time` >= ?";
        SQLPARAMS_PUSH(params, "dt", std::string, query->begintime.getValue(""));
    }

    // 拼接“时间范围”条件（结束时间，假设DTO有endtime字段）
    if (query->endtime) {
        sqlCondition << " AND `time` <= ?";
        SQLPARAMS_PUSH(params, "dt", std::string, query->endtime.getValue(""));
    }

    return sqlCondition.str();
}

uint64_t SellDAO::count(const SellListQuery::Wrapper& query) {
    SqlParams params;
    std::string sql = "SELECT COUNT(*) FROM `sell` ";
    sql += queryConditionBuilder(query, params);
    return sqlSession->executeQueryNumerical(sql, params);
}

std::list<PtrSellDO> SellDAO::selectWithPage(const SellListQuery::Wrapper& query) {
    SqlParams params;
    std::string sql = "SELECT * FROM `sell` ";
    sql += queryConditionBuilder(query, params);

    // 分页逻辑：页码从1开始，offset = (页码-1)*页大小
    int offset = (query->pageIndex.getValue(1) - 1) * query->pageSize.getValue(10);
    sql += " LIMIT ?, ?";
    SQLPARAMS_PUSH(params, "i", int, offset);
    SQLPARAMS_PUSH(params, "i", int, query->pageSize.getValue(10));

    // 调用模板化的 executeQuery，通过 SellMapper 映射数据
    auto result = sqlSession->executeQuery<PtrSellDO>(sql, SellMapper(), params);
    return result;
}

PtrSellDO SellDAO::selectById(const std::string& id) {
    if (id.empty()) return nullptr;

    SqlParams params;
    std::string sql = "SELECT * FROM `sell` WHERE `id`=?";
    SQLPARAMS_PUSH(params, "s", std::string, id);

    // 调用 executeQueryOne（查询单条数据）
    return sqlSession->executeQueryOne<PtrSellDO>(sql, SellMapper(), params);
}

bool SellDAO::insert(const PtrSellDO& sellDO) {
    if (!sellDO) return false;

    SqlParams params;
    std::string sql = "INSERT INTO `sell` (`id`, `source`, `frame`, `customer`, `time`, `number`, `total`, `actual`, `money`, `cost`, `account`, `people`, `logistics`, `file`, `data`, `more`, `examine`, `nucleus`, `cse`, `invoice`, `check`, `user`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    // 通过公共getter方法获取字段值（避免直接访问private字段）
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getId());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getSource());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getFrame());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getCustomer());
    SQLPARAMS_PUSH(params, "dt", std::string, sellDO->getTime());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getNumber());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getTotal());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getActual());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getMoney());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getCost());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getAccount());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getPeople());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getLogistics());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getFile());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getData());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getMore());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getExamine());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getNucleus());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getCse());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getInvoice());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getCheck());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getUser());

    return sqlSession->executeUpdate(sql, params) > 0;
}

bool SellDAO::update(const PtrSellDO& sellDO) {
    if (!sellDO || sellDO->getId().empty()) return false;

    SqlParams params;
    std::string sql = "UPDATE `sell` SET `source`=?, `frame`=?, `customer`=?, `time`=?, `number`=?, `total`=?, `actual`=?, `money`=?, `cost`=?, `account`=?, `people`=?, `logistics`=?, `file`=?, `data`=?, `more`=?, `examine`=?, `nucleus`=?, `cse`=?, `invoice`=?, `check`=?, `user`=? WHERE `id`=?";

    // 通过公共getter方法获取字段值
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getSource());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getFrame());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getCustomer());
    SQLPARAMS_PUSH(params, "dt", std::string, sellDO->getTime());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getNumber());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getTotal());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getActual());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getMoney());
    SQLPARAMS_PUSH(params, "d", double, sellDO->getCost());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getAccount());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getPeople());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getLogistics());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getFile());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getData());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getMore());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getExamine());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getNucleus());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getCse());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getInvoice());
    SQLPARAMS_PUSH(params, "i", int, sellDO->getCheck());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getUser());
    SQLPARAMS_PUSH(params, "s", std::string, sellDO->getId()); // WHERE条件绑定id

    return sqlSession->executeUpdate(sql, params) > 0;
}

bool SellDAO::deleteById(const std::string& id) {
    if (id.empty()) return false;

    SqlParams params;
    std::string sql = "DELETE FROM `sell` WHERE `id`=?";
    SQLPARAMS_PUSH(params, "s", std::string, id);
    return sqlSession->executeUpdate(sql, params) > 0;
}

bool SellDAO::importData(const PayloadDTO& payload, const SellImportDTO::Wrapper& dto, std::string& sell_uuid) {
    ::UuidFacade uf;
    sell_uuid = uf.genUuid();

    
    std::string sql =
        "INSERT INTO `sell` ("
        "`id`,`frame`,`customer`,`time`,`number`,`total`,`actual`,`people`,"
        "`cost`,`account`,`logistics`,`file`,`data`,`more`,`examine`,`nucleus`,"
        "`cse`,`invoice`,`check`,`user`"
        ") VALUES ('" + sell_uuid + "','" + dto->frame + "','" + dto->customer + "','" + dto->time + "','" + dto->number + "'," +
        (dto->total ? std::to_string(dto->total) : std::to_string(dto->actual)) + "," +
        std::to_string(dto->actual) + ",'" + (dto->people ? std::string(dto->people) : "") + "'," +
        // cost/account 可为空时按你的表结构处理，这里给 NULL
        "NULL,NULL,'" + (dto->logistics ? std::string(dto->logistics) : "") + "','" +
        (dto->file ? std::string(dto->file) : "") + "','" +
        (dto->data ? std::string(dto->data) : "") + "','" +
        (dto->more ? std::string(dto->more) : "") + "'," +
        std::to_string(dto->examine ? int(*dto->examine) : 0) + "," +
        std::to_string(dto->nucleus ? int(*dto->nucleus) : 0) + "," +
        std::to_string(dto->cse ? int(*dto->cse) : 0) + "," +
        std::to_string(dto->invoice ? int(*dto->invoice) : 0) + "," +
        std::to_string(dto->check ? int(*dto->check) : 0) + ",'" +
        payload.getUsername() + "')";

    return sqlSession->executeUpdate(sql) != 0;
}

bool SellDAO::approveById(const std::string& id) {
    if (id.empty()) return false;
    try {
        SqlParams params;
        std::string sql = "UPDATE sell SET examine = 1 WHERE id = ?";
        SQLPARAMS_PUSH(params, "s", std::string, id);
        int n = sqlSession->executeUpdate(sql, params);
        return n > 0;
    }
    catch (...) { return false; }
}

bool SellDAO::unapproveById(const std::string& id) {
    if (id.empty()) return false;
    try {
        SqlParams params;
        std::string sql = "UPDATE sell SET examine = 0 WHERE id = ?";
        SQLPARAMS_PUSH(params, "s", std::string, id);
        int n = sqlSession->executeUpdate(sql, params);
        return n > 0;
    }
    catch (...) { return false; }
}

bool SellDAO::isOrderApproved(const std::string& id) {
    if (id.empty()) return false;
    try {
        SqlParams params;
        std::string sql = "SELECT COUNT(*) FROM sell WHERE id = ? AND examine = 1";
        SQLPARAMS_PUSH(params, "s", std::string, id);
        int c = sqlSession->executeQueryNumerical(sql, params);
        return c > 0;
    }
    catch (...) { return false; }
}