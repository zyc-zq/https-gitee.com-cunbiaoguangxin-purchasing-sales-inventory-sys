#include "stdafx.h"
#include "SellDAO.h"
#include "SellMapper.h"

std::list<SellDO> SellDAO::selectByNumber(const std::string& number)
{
    // 构建查询SQL
    std::string sql = "SELECT * FROM `sell` WHERE `number` = ?";

    // 设置参数
    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, number);
    OATPP_LOGD("SELL", sql.c_str());

    // 执行查询
    //auto resultSet = sqlSession->executeQuery(sql, params);
    SellMapper mapper;
    return sqlSession->executeQuery<SellDO>(sql, mapper,params);
}

std::string  SellDAO::queryConditionBuilder(const SellListQuery::Wrapper& query, SqlParams& params) {

	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";
	if (query->time) {

		sqlCondition << " and `time`=?";
		SQLPARAMS_PUSH(params, "dt", std::string, query->time.getValue(""));
	}
	if (query->number) {

		sqlCondition << " and `number`=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
	}
	if (query->total) {

		sqlCondition << " and `total`=?";
		SQLPARAMS_PUSH(params, "d", double, query->total.getValue(0.0000));
	}
	if (query->frame) {

		sqlCondition << " and `frame`=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->frame.getValue(""));
	}
	if (query->customer) {

		sqlCondition << " and `customer`=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
	}
	if (query->user) {

		sqlCondition << " and `user`=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
	}
	if (query->actual) {

		sqlCondition << " and `actual`=?";
		SQLPARAMS_PUSH(params, "d", double, query->actual.getValue(0.0000));
	}
	if (query->money) {

		sqlCondition << " and `money`=?";
		SQLPARAMS_PUSH(params, "d", double, query->money.getValue(0.0000));
	}
	if (query->cost) {

		sqlCondition << " and `cost`=?";
		SQLPARAMS_PUSH(params, "d", double, query->cost.getValue(0.0000));
	}
	if (query->examine) {

		sqlCondition << " and `examine`=?";
		SQLPARAMS_PUSH(params, "ui", int, query->examine.getValue(0));
	}
	if (query->nucleus) {

		sqlCondition << " and `nucleus`=?";
		SQLPARAMS_PUSH(params, "ui", int, query->nucleus.getValue(0));
	}
	if (query->cse) {

		sqlCondition << " and `cse`=?";
		SQLPARAMS_PUSH(params, "ui", int, query->cse.getValue(0));
	}

	if (query->invoice) {

		sqlCondition << " and `invoice`=?";
		SQLPARAMS_PUSH(params, "ui", int, query->invoice.getValue(0));
	}
	if (query->check) {

		sqlCondition << " and `check`=?";
		SQLPARAMS_PUSH(params, "ui", int, query->check.getValue(0));
	}

	return sqlCondition.str();

}
uint64_t SellDAO::count(const SellListQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "SELECT COUNT(*) FROM sell ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 执行查询
	return sqlSession->executeQueryNumerical(sql, params);
}
std::list<SellDO> SellDAO::selectWithPage(const SellListQuery::Wrapper& query) {
	SqlParams params;

	string sql = "SELECT `id`,`time`,`number`,`total`,`frame`,`customer`,`user`,`actual`,`money`,`cost`,`examine`,`nucleus`,`cse`,`invoice`,`check` FROM sell ";
	// 构建查询条件;
	sql += queryConditionBuilder(query, params);
	// 构建排序语句
	sql += " ORDER BY IFNULL(`time`, `number`) DESC, `id` DESC ";
	// 构建分页条件
	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);
	// 执行查询
	return sqlSession->executeQuery<SellDO>(sql, SellMapper(), params);

}
bool SellDAO::deleteById(const std::string& id) {
    if (id.empty()) return false;

    SqlParams params;
    std::string sql = "DELETE FROM `sell` WHERE `id`=?";
    SQLPARAMS_PUSH(params, "s", std::string, id);
    return sqlSession->executeUpdate(sql, params) > 0;
}

