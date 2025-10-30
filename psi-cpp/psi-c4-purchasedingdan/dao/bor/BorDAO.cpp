#include "stdafx.h"
#include "BorDAO.h"

// 查询条件构建器
//string DingdanDAO::queryConditionBuilder(const DingdanQuery::Wrapper& query, SqlParams& params)
//{
//	stringstream sqlCondition;
//	sqlCondition << " WHERE 1=1";
//
//	// 关联单据
//	if (query->source) {
//		sqlCondition << " AND `source`=?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->source.getValue(""));
//	}
//
//	// 所属组织
//	if (query->frame) {
//		sqlCondition << " AND `frame`=?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->frame.getValue(""));
//	}
//
//	// 供应商
//	if (query->supplier) {
//		sqlCondition << " AND `supplier`=?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->supplier.getValue(""));
//	}
//
//	// 单据时间范围
//	if (query->time) {
//		sqlCondition << " AND `time` >= ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->time.getValue(""));
//	}
//
//	// 单据编号
//	if (query->number) {
//		sqlCondition << " AND `number` LIKE CONCAT('%',?,'%')";
//		SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
//	}
//
//	// 单据金额
//	if (query->total) {
//		auto totalValue = query->total.getValue(0.0);
//		SQLPARAMS_PUSH(params, "d", double, totalValue);
//	}
//
//	// 实际金额
//	if (query->actual) {
//		auto actualValue = query->actual.getValue(0.0);
//		SQLPARAMS_PUSH(params, "d", double, actualValue);
//	}
//
//	// 关联人员
//	if (query->people) {
//		sqlCondition << " AND `people`=?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->people.getValue(""));
//	}
//
//	// 到货时间范围
//	if (query->arrival) {
//		sqlCondition << " AND `arrival` >= ?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->arrival.getValue(""));
//	}
//
//	// 审核状态
//	if (query->examine) {
//		auto examineValue = query->examine.getValue(0);
//		SQLPARAMS_PUSH(params, "i", int, examineValue);
//	}
//
//	// 入库状态
//	if (query->state) {
//		auto stateValue = query->state.getValue(0);
//		SQLPARAMS_PUSH(params, "i", int, stateValue);
//	}
//
//	// 制单人
//	if (query->user) {
//		sqlCondition << " AND `user`=?";
//		SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
//	}
//
//	// 备注信息
//	if (query->data) {
//		sqlCondition << " AND `data` LIKE CONCAT('%',?,'%')";
//		SQLPARAMS_PUSH(params, "s", std::string, query->data.getValue(""));
//	}
//
//	return sqlCondition.str();
//}

//uint64_t DingdanDAO::count(const DingdanQuery::Wrapper& query)
//{
//	SqlParams params;
//	string sql = "SELECT COUNT(id) FROM bor ";
//	// 添加查询条件
//	sql += queryConditionBuilder(query, params);
//	// 执行查询
//	return sqlSession->executeQueryNumerical(sql, params);
//}

//std::list<PtrDingdanDO> DingdanDAO::selectWithPage(const DingdanQuery::Wrapper& query)
//{
//	SqlParams params;
//	string sql = "SELECT id,source,frame,supplier,time,number,total,actual,people,arrival,logistics,file,data,more,examine,state,user FROM bor ";
//	// 添加查询条件
//	sql += queryConditionBuilder(query, params);
//	// 添加排序
//	sql += " ORDER BY time DESC, id DESC ";
//	// 添加分页
//	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);
//
//	// 执行查询
//	return sqlSession->executeQuery<PtrDingdanDO>(sql, DingdanMapper(), params);
//}
//
//PtrDingdanDO DingdanDAO::selectById(std::string id)
//{
//	string sql = "SELECT id,source,frame,supplier,time,number,total,actual,people,arrival,logistics,file,data,more,examine,state,user FROM bor WHERE id=?";
//	return sqlSession->executeQueryOne<PtrDingdanDO>(sql, DingdanMapper(), "%s", id);
//}


bool BorDAO::batchUpdateExamineStatus(const oatpp::List<oatpp::String>& ids, int examineStatus)
{
	if (ids == nullptr || ids->size() == 0) {
		return false;
	}

	string sql = "UPDATE bor SET examine=? WHERE id IN (";
	SqlParams params;
	SQLPARAMS_PUSH(params, "i", int, examineStatus);

	// 构建IN查询的参数
	for (size_t i = 0; i < ids->size(); ++i) {
		if (i > 0) {
			sql += ",";
		}
		sql += "?";
		SQLPARAMS_PUSH(params, "s", std::string, ids[i]->c_str());
	}
	sql += ")";

	return sqlSession->executeUpdate(sql, params) > 0;
}

bool BorDAO::updateBor(const PtrBorDO& borDO)
{
	if (!borDO) {
		return false;
	}

	string sql = "UPDATE bor SET ";
	SqlParams params;
	bool hasUpdateFields = false;

	// 供应商
	if (!borDO->getSupplier().empty()) {
		sql += "supplier=?";
		SQLPARAMS_PUSH(params, "s", std::string, borDO->getSupplier());
		hasUpdateFields = true;
	}

	// 单据时间
	if (!borDO->getTime().empty()) {
		if (hasUpdateFields) sql += ", ";
		sql += "time=?";
		SQLPARAMS_PUSH(params, "s", std::string, borDO->getTime());
		hasUpdateFields = true;
	}

	// 单据编号
	if (!borDO->getNumber().empty()) {
		if (hasUpdateFields) sql += ", ";
		sql += "number=?";
		SQLPARAMS_PUSH(params, "s", std::string, borDO->getNumber());
		hasUpdateFields = true;
	}

	// 到货时间
	if (!borDO->getArrival().empty()) {
		if (hasUpdateFields) sql += ", ";
		sql += "arrival=?";
		SQLPARAMS_PUSH(params, "s", std::string, borDO->getArrival());
		hasUpdateFields = true;
	}

	// 物流信息
	if (!borDO->getLogistics().empty()) {
		if (hasUpdateFields) sql += ", ";
		sql += "logistics=?";
		SQLPARAMS_PUSH(params, "s", std::string, borDO->getLogistics());
		hasUpdateFields = true;
	}

	// 关联人员
	if (!borDO->getPeople().empty()) {
		if (hasUpdateFields) sql += ", ";
		sql += "people=?";
		SQLPARAMS_PUSH(params, "s", std::string, borDO->getPeople());
		hasUpdateFields = true;
	}

	// 单据附件
	if (!borDO->getFile().empty()) {
		if (hasUpdateFields) sql += ", ";
		sql += "file=?";
		SQLPARAMS_PUSH(params, "s", std::string, borDO->getFile());
		hasUpdateFields = true;
	}

	// 单据金额
	if (borDO->getTotal() > 0) {
		if (hasUpdateFields) sql += ", ";
		sql += "total=?";
		SQLPARAMS_PUSH(params, "d", double, borDO->getTotal());
		hasUpdateFields = true;
	}

	// 实际金额
	if (borDO->getActual() > 0) {
		if (hasUpdateFields) sql += ", ";
		sql += "actual=?";
		SQLPARAMS_PUSH(params, "d", double, borDO->getActual());
		hasUpdateFields = true;
	}

	if (!hasUpdateFields) {
		return false; // 没有需要更新的字段
	}

	sql += " WHERE id=?";
	SQLPARAMS_PUSH(params, "s", std::string, borDO->getId());

	return sqlSession->executeUpdate(sql, params) > 0;
}
