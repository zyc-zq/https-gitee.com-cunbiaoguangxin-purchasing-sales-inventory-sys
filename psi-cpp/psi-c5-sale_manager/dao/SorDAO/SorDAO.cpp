#include "SorDAO.h"

bool SorDAO::SorUpdate(const PtrSorDO& sorDO)
{
	if(!sorDO || sorDO->getId().empty()) {
		return false;
	}

	SqlParams params;
	std::string sql = R"(
	UPDATE sor
	SET
		cusomer = ?,
		time = ?,
		data = ?,
		logistics = ?,
		people = ?,
		actual = ?,
		arrival = ?,
		file = ?
	WHERE id = ?
	)";
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getCustomer());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getTime());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getData());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getLogistics());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getPeople());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getActual());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getArrival());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getFile());
	SQLPARAMS_PUSH(params, "s", std::string, sorDO->getId());

	return sqlSession->executeUpdate(sql, params) > 0;
}

std::vector<PtrSorDO> SorDAO::querySimpleReport(const std::string& startDate, const std::string& endDate)
{
	

	SqlParams params;
	std::string sql = R"(
	SELECT
		frame,
		customer,
		time,
		number,
		total,
		actual,
		arrival,
		people,
		examine,
		state,
		user,
		data
	FROM sor 
	WHERE 1=1
	)";

	// 拼接时间范围条件
	if (!startDate.empty()) {
		sql += " AND `time` >= ?";
		SQLPARAMS_PUSH(params, "dt", std::string, startDate);
	}
	if (!endDate.empty()) {
		sql += " AND `time` <= ?";
		SQLPARAMS_PUSH(params, "dt", std::string, endDate);
	}

	auto listResult = sqlSession->executeQuery<PtrSorDO>(sql, SorSimpleReportMapper(), params);

	if(listResult.empty()) {
		return {};
	}
	return std::vector<PtrSorDO>(listResult.begin(), listResult.end());
}

std::vector<PtrSorDetailDO> SorDAO::queryDetailReport(const std::string& orderNoLike)
{

	std::vector<PtrSorDetailDO> detailList;

	SqlParams mainParams;
	std::string mainSql = R"(
	SELECT
		id,
		customer,
		time,
		number,
		total,
		actual,
		people,
		arrival,
		logistics,
		data
	FROM sor
	WHERE 1=1
	)";
	if (!orderNoLike.empty()) {
		mainSql += " AND `id` LIKE CONCAT('%', ?, '%')";
		SQLPARAMS_PUSH(mainParams, "s", std::string, orderNoLike);
	}

	auto mainListResult = sqlSession->executeQuery<PtrSorDO>(mainSql, SorDetailReportMapper(), mainParams);
	
	for(const auto& mainDO : mainListResult) {
		auto detailDO = std::make_shared<SorDetailDO>();
		detailDO->sor = mainDO;
		SqlParams infoParams;
		std::string infoSql = R"(
		SELECT
			g.name AS goodsName,
			g.spec AS sepc,
			si.attr,
			si.unit,
			si.warehouse,
			si.price,
			si.nums,
			si.handle,
			si.discount,	
			si.dsc,
			si.total,
			si.data
		FROM sor_info si
		LEFT JOIN goods g ON si.goods = g.id
		WHERE si.pid = ?
		)";
		SQLPARAMS_PUSH(infoParams, "s", std::string, mainDO->getId());
		auto infoListResult = sqlSession->executeQuery<PtrSor_infoDO>(infoSql, SorInfoMapper(), infoParams);
		detailDO->sorInfoList = std::vector<PtrSor_infoDO>(infoListResult.begin(), infoListResult.end());
		detailList.push_back(detailDO);
	}

	return detailList;
}
