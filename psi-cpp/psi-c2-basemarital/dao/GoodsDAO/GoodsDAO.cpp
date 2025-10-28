#include "GoodsDAO.h"
#include "GoodsMapper.h"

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
	SqlParams params;
	string sql = "SELECT name,number,spec,category,brand,unit,code,type,data FROM is_goods ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 构建排序语句
	// sql += " ORDER BY IFNULL(`update_time`, `create_time`) DESC, `id` DESC ";
	// 构建分页条件
	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

	// 执行查询
	return sqlSession->executeQuery<GoodsDO>(sql, GoodsMapper(), params);
}
