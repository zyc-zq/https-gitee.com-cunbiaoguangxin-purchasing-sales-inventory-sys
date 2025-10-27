#include "GoodsDAO.h"

inline std::string GoodsDAO::queryConditionBuilder(const GoodsQuery::Wrapper& query, SqlParams& params)
{
	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";
	if (query->name) {

		sqlCondition << " AND name=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
	}
	if (query->number) {

		sqlCondition << " AND number=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
	}
	if (query->specification_model) {

		sqlCondition << " AND model=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->specification_model.getValue(""));
	}
	if (query->category) {

		sqlCondition << " AND category=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->category.getValue(""));
	}	
	if (query->brand) {

		sqlCondition << " AND brand=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->brand.getValue(""));
	}
	if (query->goods_unit) {

		sqlCondition << " AND goods_unit=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->goods_unit.getValue(""));
	}	
	if (query->term) {

		sqlCondition << " AND term=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->term.getValue(""));
	}
	if (query->type) {

		sqlCondition << " AND type=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->type.getValue(""));
	}
	if (query->memo) {

		sqlCondition << " AND memo=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->memo.getValue(""));
	}

	return sqlCondition.str();
}

uint64_t GoodsDAO::count(const GoodsQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "SELECT COUNT(*) FROM is_goods ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 执行查询
	return sqlSession->executeQueryNumerical(sql, params);
}

std::list<GoodsDO> GoodsDAO::selectWithPage(const GoodsQuery::Wrapper& query)
{
	return std::list<GoodsDO>();
}
