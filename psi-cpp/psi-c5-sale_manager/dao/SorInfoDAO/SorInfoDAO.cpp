#include "stdafx.h"
#include "SorInfoDAO.h"
#include "SorInfoMapper.h"




bool SorInfoDAO::insertSorInfo(const SorInfoDO& soiDO)
{
	string id = soiDO.getId();
	string pid = soiDO.getPid();
	string goods = soiDO.getGoods();
	string attr = soiDO.getAttr();
	string unit = soiDO.getUnit();
	string warehouse = soiDO.getWarehouse();
	int price = soiDO.getPrice();
	int nums = soiDO.getNums();
	int discount = soiDO.getDiscount();
	int dsc = soiDO.getDsc();
	int total = soiDO.getTotal();
	int tax = soiDO.getTax();
	int tat = soiDO.getTat();
	int tpt = soiDO.getTpt();
	string data = soiDO.getData();
	int handle = soiDO.getHandle();

	if (id.empty() || pid.empty() || goods.empty())
		return false;
	// 构建SQL语句
	char sqlBuffer[1024] =
		"INSERT INTO `sor_info` (`id`,`pid`,`goods`,`attr`,\
								`unit`,`warehouse`,`price`,`nums`,\
								`discouce`,`dsc`,`total`,`tax`,`tat`,`tpt`,`data`,`handle`)\
		VALUE ('%s','%s','%s','%s','%s','%s','%i','%i','%i','%i','%i','%i','%i','%s','%i',)";
	snprintf
	(
		sqlBuffer,
		sizeof(sqlBuffer),
		id.c_str(),
		pid.c_str(),
		goods.c_str(),
		attr.c_str(),
		unit.c_str(),
		warehouse.c_str(),
		price,
		nums,
		discount,
		dsc,
		total,
		tax,
		tat,
		tpt,
		data.c_str(),
		handle
	);
	// 获得数据库会话并执行SQL
	SqlSession* session = getSqlSession();
	int affectedRows = session->executeUpdate(sqlBuffer);
	return affectedRows > 0;

}

//PtrSor_infoDO SorInfoDAO::querySorInfoByID(const string& id)
//{
//	const std::string sql = "SELECT * FROM sor_info WHERE id = ?";
//	return sqlSession->executeQueryOne<PtrSor_infoDO>(sql, PtrSorInfoMapper(), "%s", id);
//}

int64_t SorInfoDAO::count()
{
	return 0;
}

//std::list<PtrSor_infoDO> SorInfoDAO::selectAll(const SorInfoQuery::Wrapper& query)
//{
//	string sql = "select * from sor_info ORDER BY id ASC;";
//	return sqlSession->executeQuery<PtrSor_infoDO>(sql, PtrSorInfoMapper());
//}

int SorInfoDAO::deleteSorInfoByID(const string& id)
{
	if (id.empty())
	{
		std::cerr << "SorInfoDAO::deleteSorInfoByID: 查询失败，ID为空" << std::endl;
		return 0;
	}
	try
	{
		char sqlBuffer[1024] = { 0 };
		string sqlTemplate = "DELETE FROM `sor_info` WHERE `id`='%s'";

		snprintf(sqlBuffer, sizeof(sqlBuffer), sqlTemplate.c_str(), id.c_str());

		SqlSession* session = getSqlSession();
		int affectedRows = session->executeUpdate(sqlBuffer);

		return affectedRows;
	}
	catch (const std::exception& e)
	{
		std::cerr << "Error delete in SorInfoDAO::deleteSorInfoByID" << std::endl;
		return 0;
	}

}

int SorInfoDAO::updateSorInfo(const SorInfoDO& soiDO)
{
	string id = soiDO.getId();
	if (id.empty())
	{
		std::cerr << "SorInfoDAO::updateSorInfo: ID cannot be empty." << std::endl;
		return 0;
	}
	try
	{
		string pid = soiDO.getPid();
		string goods = soiDO.getGoods();
		string attr = soiDO.getAttr();
		string unit = soiDO.getUnit();
		string warehouse = soiDO.getWarehouse();
		int price = soiDO.getPrice();
		int nums = soiDO.getNums();
		int discount = soiDO.getDiscount();
		int dsc = soiDO.getDsc();
		int total = soiDO.getTotal();
		int tax = soiDO.getTax();
		int tat = soiDO.getTat();
		int tpt = soiDO.getTpt();
		string data = soiDO.getData();
		int handle = soiDO.getHandle();

		char sqlBuffer[1024] = { 0 };
		string sqlTemplate = "UPDATE UPDATE sor_info \
			SET\
			id = %s,\
			pid = %s,\
			goods = %s,\
			attr = %s,\
			unit = %s,\
			warehouse = %s,\
			price = %d,\
			nums = %d,\
			discount = %d,\
			dsc = %d,\
			total = %d,\
			tax = %d,\
			tat = %d,\
			tpt = %d,\
			data = %s,\
			handle = %d,\
			WHERE id = %s ";
		snprintf(sqlBuffer, sizeof(sqlBuffer),
			id.c_str(), pid.c_str(), goods.c_str(), attr.c_str(), unit.c_str(), warehouse.c_str(), price, nums, discount, dsc, total, tax, tat, tpt, data.c_str(), handle
		);

		SqlSession* session = getSqlSession();
		int affectedRows = session->executeUpdate(sqlBuffer);

		if (affectedRows > 0)
			std::cout << "SorInfo with ID " << id << " updated successfully." << std::endl;
		else
			std::cout << "No SorInfo found with ID " << id << "." << std::endl;
	}
	catch (const std::exception& e)
	{
		std::cerr << "Error updating SorInfo with ID " << id << ": " << e.what() << std::endl;
		return 0;
	}
}

bool SorInfoDAO::importData(const PayloadDTO& payload, const SorImportDTO::Wrapper& dto,const std::string &sor_uuid)
{
	UuidFacade uf;
	for (auto& item : (*dto->items)) {
		std::string insertSorInfoSQL = "INSERT INTO `sor_info` (\
        `id`, `pid`, `goods`, `attr`, `unit`, `warehouse`, `price`, `nums`,\
        `discount`, `dsc`, `total`, `tax`, `tat`, `tpt`, `data`\
        ) VALUES( '" + uf.genUuid() + "','" + sor_uuid + "','" + item->goods + "'," + \
			(item->attr->empty() ? "NULL" : "'" + item->attr + "'") + "," + \
			(item->unit->empty() ? "NULL" : "'" + item->unit + "'") + ",'" + \
			item->warehouse + "'," + std::to_string(item->price) + "," + \
			std::to_string(item->nums) + "," + std::to_string(item->discount) + "," + \
			std::to_string(item->dsc ? item->dsc : 0.0000) + "," + \
			std::to_string(item->total ? item->total : 0.0000) + "," + \
			std::to_string(item->tax) + "," + \
			std::to_string(item->tat ? item->tat : 0.0000) + "," + \
			std::to_string(item->tpt ? item->tpt : 0.0000) + "," + \
			(item->data->empty() ? "NULL" : "'" + item->data + "'") + ")";
		if (sqlSession->executeUpdate(insertSorInfoSQL) == 0) {
			//sqlSession->rollbackTransaction();
			return false;
		}
		//cout << "item get\n";
	}
	return true;
}









