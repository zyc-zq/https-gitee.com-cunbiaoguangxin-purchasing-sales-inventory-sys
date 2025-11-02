#include "stdafx.h"
#include "SreDAO.h"
#include "SreMapper.h"
//转化数字为排序方式(0：降序1:升序)
#define SORT_ORDER(x) ((x == 1)?"ASC":"DESC")

std::string SreDAO::queryConditionBuilder(const SreListQuery::Wrapper& query, SqlParams& params) {
	stringstream sqlCondition;
	//根据编号内联详情表得到商品编号，根据商品编号内联商品表得到商品名称
	if (query->name) {
		sqlCondition << R"(
		INNER JOIN (SELECT pid,goods FROM sre_info) inf ON sre.id=inf.pid
		INNER JOIN (SELECT id,name FROM goods) g ON inf.goods=g.id
	)";
	}

	//构建WHRER用于筛选
	sqlCondition << " WHERE 1=1 ";
	if (query->name) {
		sqlCondition << " AND g.`name` LIKE CONCAT('%',?,'%')";
		SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
	}
	if (query->number) {
		sqlCondition << " AND sre.number LIKE CONCAT('%',?,'%')";
		SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
	}
	if (query->customer) {
		sqlCondition << " AND sre.customer=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->customer.getValue(""));
	}
	if (query->people) {
		sqlCondition << " AND sre.people=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->people.getValue(""));
	}
	if (query->begintime) {
		sqlCondition << " AND sre.time >= ?";
		SQLPARAMS_PUSH(params, "dt", std::string, query->begintime.getValue(""));
	}
	if (query->endtime) {
		sqlCondition << " AND sre.time <= ?";
		SQLPARAMS_PUSH(params, "dt", std::string, query->endtime.getValue(""));
	}
	if (query->user) {
		sqlCondition << " AND sre.user=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
	}
	if (query->examine) {
		sqlCondition << " AND examine=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->examine.getValue(0));
	}
	if (query->nucleus) {
		sqlCondition << " AND nucleus=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->nucleus.getValue(0));
	}
	if (query->cse) {
		sqlCondition << " AND cse=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->cse.getValue(0));
	}
	if (query->invoice) {
		sqlCondition << " AND invoice=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->invoice.getValue(0));
	}
	if (query->check) {
		sqlCondition << " AND check=?";
		SQLPARAMS_PUSH(params, "i", int32_t, query->check.getValue(0));
	}
	if (query->data) {
		sqlCondition << " AND `data` LIKE CONCAT('%',?,'%')";
		SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
	}
	return sqlCondition.str();
}

std::string SreDAO::queryOrderBuilder(const SreListQuery::Wrapper& query, SqlParams& params) {
	stringstream sqlOrder;
	sqlOrder << " ORDER BY ";
	if (query->timeSortOrder.get()) {
		sqlOrder << " time " << SORT_ORDER(query->timeSortOrder.getValue(false));
	}
	else if (query->numberSortOrder.get()) {
		sqlOrder << " number " << SORT_ORDER(query->numberSortOrder.getValue(false));
	}
	else if (query->totalSortOrder.get()) {
		sqlOrder << " total " << SORT_ORDER(query->totalSortOrder.getValue(false));
	}
	else if (query->actualSortOrder.get()) {
		sqlOrder << " actual " << SORT_ORDER(query->actualSortOrder.getValue(false));
	}
	else if (query->moneySortOrder.get()) {
		sqlOrder << " sre_money " << SORT_ORDER(query->moneySortOrder.getValue(false));
	}
	else if (query->costSortOrder.get()) {
		sqlOrder << " cost " << SORT_ORDER(query->costSortOrder.getValue(false));
	}
	else {
		sqlOrder << " NULL";
	}
	return sqlOrder.str();
}

uint64_t SreDAO::count(const SreListQuery::Wrapper& query) {
	SqlParams params;
	std::string sql = "SELECT COUNT(*) FROM sre";
	sql += queryConditionBuilder(query,params);
	return sqlSession->executeQueryNumerical(sql,params);
}

uint64_t SreDAO::countById(const SreDetailQuery::Wrapper& query) {
	SqlParams params;
	std::string sql = "SELECT COUNT(*) FROM sre WHERE id=?";
	SQLPARAMS_PUSH(params, "s", std::string, query->id.getValue(""));
	return sqlSession->executeQueryNumerical(sql, params);
}

std::list<SreViewDO> SreDAO::selectWithPage(const SreListQuery::Wrapper& query) {
	SqlParams params;
	//获取基础信息
	std::string sql = R"(
	SELECT 
	sre.id `id`,
	sre.frame frame,
	sre.customer customer,
	sre.time `time`,
	sre.number `number`,
	sre.total total,
	sre.actual actual,
	sre.money sre_money,
	bill.money bill_money,
	sre.cost cost,
	sre.people people,
	sre.examine examine,
	sre.nucleus nucleus,
	sre.cse cse,
	sre.invoice invoice,
	sre.check `check`,
	sre.user `user`,
	sre.data `data`
	FROM sre
	INNER JOIN 
	(SELECT pid,money FROM sre_bill) bill 
	ON bill.pid=sre.id
	)";
	//构建查询条件
	sql += queryConditionBuilder(query, params);
	//构建排序语句
	sql += queryOrderBuilder(query, params);
	//构建分页条件
	sql += " LIMIT " + std::to_string(query->pageSize) + " OFFSET " + std::to_string((query->pageIndex - 1) * query->pageSize);
	return sqlSession->executeQuery<SreViewDO>(sql, SreMapper(), params);
}

std::list<SreViewDO> SreDAO::selectById(const SreDetailQuery::Wrapper& query) {
	SqlParams params;
	//获取基础信息
	std::string sql = R"(
	SELECT 
	sre.id `id`,
	sre.frame frame,
	sre.customer customer,
	sre.time `time`,
	sre.number `number`,
	sre.total total,
	sre.actual actual,
	sre.money sre_money,
	bill.money bill_money,
	sre.cost cost,
	sre.people people,
	sre.examine examine,
	sre.nucleus nucleus,
	sre.cse cse,
	sre.invoice invoice,
	sre.check `check`,
	sre.user `user`,
	sre.data `data`
	FROM sre
	INNER JOIN 
	(SELECT pid,money FROM sre_bill) bill 
	ON bill.pid=sre.id
	WHERE sre.id=?
	)";
	return sqlSession->executeQuery<SreViewDO>(sql, SreMapper(), "%s", query->id.getValue(""));
}

bool SreDAO::insert(const PtrSreDO& sreDO) {
	try {
		//共插入22个字段
		std::string sql = R"(
			INSERT INTO sre
			(`id`,`source`,`frame`,`customer`,`time`,`number`,`total`,`actual`,`money`,`cost`,`account`,`people`,`logistics`,`file`,`data`,`more`,`user`,`examine`,`nucleus`,`cse`,`invoice`,`check`)
			VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)			 
		)";
		//注意:params的顺序要和insert的顺序完全一致
		SqlParams params;
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getId());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getSource());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getFrame());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getCustomer());
		SQLPARAMS_PUSH(params, "dt", std::string, sreDO->getTime());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getNumber());
		SQLPARAMS_PUSH(params, "d", double, sreDO->getTotal());
		SQLPARAMS_PUSH(params, "d", double, sreDO->getActual());
		SQLPARAMS_PUSH(params, "d", double, sreDO->getMoney());
		SQLPARAMS_PUSH(params, "d", double, sreDO->getCost());

		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getAccount());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getPeople());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getLogistics());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getFile());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getData());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getMore());
		SQLPARAMS_PUSH(params, "s", std::string, sreDO->getUser());

		SQLPARAMS_PUSH(params, "i", uint32_t, sreDO->getExamine());
		SQLPARAMS_PUSH(params, "i", uint32_t, sreDO->getNucleus());
		SQLPARAMS_PUSH(params, "i", uint32_t, sreDO->getCse());
		SQLPARAMS_PUSH(params, "i", uint32_t, sreDO->getInvoice());
		SQLPARAMS_PUSH(params, "i", uint32_t, sreDO->getCheck());
		
		return sqlSession->executeUpdate(sql, params) > 0;
	}
	catch (std::exception& e) {
		std::cerr << "SreDAO::insert error " << e.what() << std::endl;
		return false;
	}
	return false;
}


bool SreDAO::delById(const std::string& id) {
	try {
		std::string sql = "DELETE FROM sre WHERE `id`=?";
		SqlParams params;
		SQLPARAMS_PUSH(params, "s", std::string, id);
		return sqlSession->executeUpdate(sql, params) > 0;
	}
	catch (std::exception& e) {
		std::cerr << "SreDAO::delById error " << e.what() << std::endl;
		return false;
	}
	return false;
}

bool SreDAO::updateCheckStatus(const std::string& id, int checkStatus) {
	try {
		std::string sql = "UPDATE sre SET `check`=? WHERE `id`=?";
		SqlParams params;
		SQLPARAMS_PUSH(params, "i", int, checkStatus);
		SQLPARAMS_PUSH(params, "s", std::string, id);
		return sqlSession->executeUpdate(sql, params) > 0;
	}
	catch (std::exception& e) {
		std::cerr << "SreDAO::updateCheckStatus error " << e.what() << std::endl;
		return false;
	}
	return false;
}
