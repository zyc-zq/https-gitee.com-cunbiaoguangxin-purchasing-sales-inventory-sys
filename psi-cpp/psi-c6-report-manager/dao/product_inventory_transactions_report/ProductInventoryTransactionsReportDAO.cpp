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

	string sql = R"(
		SELECT 
			COUNT(DISTINCT bill.id) 
		FROM 
			bill
		LEFT JOIN bill_info ON bill_info.pid = bill.id
	)";

	// 构建查询条件
	sql += queryConditionBuilder(query, params);

	std::cout << "[DEBUG] count SQL:\n" << sql << std::endl;
	std::cout << "[DEBUG] SqlParams (safe dump): total = " << params.size() << std::endl;

	uint64_t result = 0;
	try {
		result = sqlSession->executeQueryNumerical(sql, params);
	}
	catch (const std::exception& ex) {
		std::cerr << "[ERROR] executeQueryNumerical threw: " << ex.what() << std::endl;
	}
	catch (...) {
		std::cerr << "[ERROR] executeQueryNumerical threw unknown exception" << std::endl;
	}
	return result;
}


std::string ProductInventoryTransactionsReportDAO::queryConditionBuilder(const ProductInventoryTransactionsReportQuery::Wrapper& query, SqlParams& params)
{

	stringstream where;
	where << " WHERE 1=1";  // 软删除过滤


	// 1. 单据日期范围（最重要的条件）
	if (query->start_date) {
		where << " AND time >= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->start_date.getValue(""));
	}
	if (query->end_date) {
		where << " AND time <= ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->end_date.getValue(""));
	}

	// 2. 供应商查询（模糊匹配）
	if (query->seller) {
		where << " AND (supplier LIKE ?)";
		std::string sellerParam = "%" + query->seller.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, sellerParam);
	}

	// 3. 单据编号查询（模糊匹配）
	if (query->number) {
		where << " AND number LIKE ?";
		std::string numberParam = "%" + query->number.getValue("") + "%";
		SQLPARAMS_PUSH(params, "s", std::string, numberParam);
	}

	// 4. 核销状态查询（精确匹配）
	if (query->verification_status) {
		where << " AND nucleus = ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->verification_status.getValue(""));
	}

	// 5. 单据类型查询（精确匹配）
	if (query->bill_type) {
		where << " AND mold = ?";
		SQLPARAMS_PUSH(params, "s", std::string, query->bill_type.getValue(""));
	}

	return where.str();
}

/**
 * 采购付款表
 * 使用的数据库表：buy（采购单），bre（采购退货单），bill（核销单），bill_info（核销单详情）
 * 查询条件:
 */
std::list<PtrPitrViewDO> ProductInventoryTransactionsReportDAO::selectWithPage(const ProductInventoryTransactionsReportQuery::Wrapper& query, uint32_t pageIndex, uint32_t pageSize)
{
	if (!query)
	{
		return {};  // Query为空，返回空列表
	}

	std::string sql = R"(
		SELECT
			bi.mold AS mold,
			b.frame AS frame,
			b.supplier AS supplier,
			DATE_FORMAT(b.time, '%Y-%m-%d') AS time,
			b.number number,
		CASE bi.mold
			WHEN '采购单' AND b.number = i.number THEN i.total
			WHEN '采购退货单' AND b.number = o.number THEN o.total
		END AS total,
		
		CASE bi.mold
			WHEN '采购单' AND b.number = i.number THEN i.actual
			WHEN '采购退货单' AND b.number = o.number THEN o.actual
		END AS actual,
		
		CASE bi.mold
			WHEN '采购单' AND b.number = i.number THEN i.money
			WHEN '采购退货单' AND b.number = o.number THEN o.money
		END AS money,
		
		CASE bi.mold
			WHEN '采购单' AND b.number = i.number THEN i.actual - i.money
			WHEN '采购退货单' AND b.number = o.number THEN o.actual - o.money
		END AS balance_due,
		
		CASE bi.mold
			WHEN '采购单' AND b.number = i.number THEN i.actual / i.money
			WHEN '采购退货单' AND b.number = o.number THEN o.actual / o.money
		END AS payment_rate,
		
		CASE bi.mold
			WHEN '采购单' AND b.number = i.number THEN i.nucleus
			WHEN '采购退货单' AND b.number = o.number THEN o.nucleus
		END AS nucleus,
		
		CASE bi.mold
			WHEN '采购单' AND b.number = i.number THEN i.data
			WHEN '采购退货单' AND b.number = o.number THEN o.data
		END AS data		
		
		FROM bill b
		LEFT JOIN bill_info bi 
			ON b.id = bi.pid
		LEFT JOIN buy i 
			ON bi.mold = '采购单' AND b.number = i.number
		LEFT JOIN bre o 
			ON bi.mold = '采购退货单' AND b.number = o.number
	)";

	// 拼接筛选条件
	SqlParams params;
	sql += queryConditionBuilder(query, params);

	// 排序逻辑
	sql += R"(
		ORDER BY 
			time DESC; 
	)";

	// 构建分页语句
	//sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

	// 执行查询
	return sqlSession->executeQuery<PtrPitrViewDO>(sql, PtrProductInventoryTransactionsReportWrapper(), params);
}