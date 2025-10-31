#include "stdafx.h"
#include "SreInfoDAO.h"
#include "SreInfoMapper.h"

std::string SreInfoDAO::queryConditionBuilder(const SreDetailQuery::Wrapper& query, SqlParams& params) {
	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";
	if (query->id) {
		sqlCondition << " AND pid=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->id.getValue(""));
	}
	return sqlCondition.str();
}

uint64_t SreInfoDAO::count(const SreDetailQuery::Wrapper& query) {
	SqlParams params;
	string sql = "SELECT COUNT(*) FROM sre_info";
	sql += queryConditionBuilder(query, params);
	return sqlSession->executeQueryNumerical(sql, params);
}

list<SreInfoViewDO> SreInfoDAO::selectById(const SreDetailQuery::Wrapper& query) {
	//得到多条数据DO(query函数返回的本来就是多条)
	//查询子表
	//内联商品表获取商品名称和商品编号
	//最后再用id筛选一下
	string sql = R"(
	SELECT 
		g.name goods_name,
		g.number goods_number,
		g.spec goods_spec,
		inf.attr `attr`,
		inf.unit `unit`,
		inf.warehouse warehouse,
		inf.price price,
		inf.nums `nums`,
		inf.discount discount,
		inf.dsc dsc,
		inf.nums * inf.price total,
		inf.data `data`
	FROM sre_info inf
	INNER JOIN (SELECT id,name,number,spec FROM goods) g
	ON g.id = inf.goods
	WHERE inf.pid=?
	)";
	SqlParams params;
	SQLPARAMS_PUSH(params, "s", std::string, query->id.getValue(""));
	return sqlSession->executeQuery<SreInfoViewDO>(sql, SreInfoMapper(), params);
}
