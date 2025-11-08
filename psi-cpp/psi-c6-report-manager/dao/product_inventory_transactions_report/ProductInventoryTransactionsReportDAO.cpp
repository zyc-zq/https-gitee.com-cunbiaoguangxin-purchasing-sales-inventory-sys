#include "ProductInventoryTransactionsReportDAO.h"
#include <sstream>
#include <iomanip>
#include <ctime>
#include <iostream>
#include "ProductInventoryTransactionsReportMapper.h"


// count：统计符合条件的商品数量（用于分页总数）
uint64_t ProductInventoryTransactionsReportDAO::count(const ProductInventoryTransactionsReportQuery::Wrapper& query)
{
	SqlParams params;

	string sql = "SELECT COUNT(*) FROM goods INNER JOIN buy ON record.id = buy.number";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	cout << "sql查询语句:" + sql << endl;
	// 执行查询
	return sqlSession->executeQueryNumerical(sql, params);
}




std::string ProductInventoryTransactionsReportDAO::queryConditionBuilder(const ProductInventoryTransactionsReportQuery::Wrapper& query, SqlParams& params)
{

	stringstream where;
	where << " WHERE 1=1";  // 软删除过滤

	// 1. 单据日期范围（最重要的条件）
	if (query->start_date && !query->start_date.getValue("").empty()) {
		where << " AND buy.time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
	}
	if (query->end_date && !query->end_date.getValue("").empty()) {
		where << " AND buy.time <= ?";
		std::string endTime = query->end_date.getValue("") + " 23:59:59";
		SQLPARAMS_PUSH(params, "s", std::string, endTime);
	}

	// 2. 供应商查询（支持模糊匹配）
	if (query->seller && !query->seller.getValue("").empty()) {
		where << " AND (buy.supplier LIKE ?)";
		std::string sellerParam = "%" + query->seller.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, sellerParam);
	}

	// 3. 单据编号查询（精确或模糊匹配）
	if (query->number && !query->number.getValue("").empty()) {
		where << " AND buy.number LIKE ?";
		std::string docNoParam = "%" + query->number.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, docNoParam);
	}

	// 4. 核销状态查询
	if (query->verification_status) {
		string status = query->verification_status.getValue("");
		if (status == "0") {
			where << " AND buy.nucleus = 0";
		}
		else if (status == "1") {
			where << " AND buy.nucleus = 1";
		}
		else if (status == "2") {
			where << " AND buy.nucleus = 2";
		}
	}

	// 5. 单据类型查询
	if (query->bill_type) {
		where << " AND record.type = ?";
		std::string docNoParam = "%" + query->bill_type.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, docNoParam);
	}

	return where.str();
}


/**
 * 采购付款表
 * 使用的数据库表：buy（采购单），record（单据记录）
 * 查询条件:
 */

std::list<PtrPitrViewDO> ProductInventoryTransactionsReportDAO::selectWithPage(const ProductInventoryTransactionsReportQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
{
	std::stringstream sql;

	sql << R"(
		SELECT
			record.type,
			buy.frame,
			buy.supplier,
			buy.time,
			buy.number,
			buy.total,
			buy.actual,
			buy.money,
			buy.nucleus,
			buy.data,
		FROM buy
		INNER JOIN buy ON record.id = sor_info.number
	)";

	// 构建查询条件
	SqlParams params;
	string whereClause = queryConditionBuilder(query, params);
	sql << whereClause;

	// 添加分页
	if (query->pageIndex && query->pageSize) {
		int pageIndex = query->pageIndex.getValue(1);
		int pageSize = query->pageSize.getValue(20);
		int offset = (pageIndex - 1) * pageSize;

		sql << " LIMIT ?, ?";
		SQLPARAMS_PUSH(params, "i", int, offset);
		SQLPARAMS_PUSH(params, "i", int, pageSize);
	}
	cout << "sql查询语句:" + sql.str() << endl;
	// 执行查询
	return sqlSession->executeQuery<PtrPitrViewDO>(sql.str(), PtrProductInventoryTransactionsReportWrapper(), params);
}