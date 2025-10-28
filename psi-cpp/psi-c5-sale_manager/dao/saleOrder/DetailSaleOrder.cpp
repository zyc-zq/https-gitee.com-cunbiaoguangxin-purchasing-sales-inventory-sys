#include "stdafx.h"
#include "DetailSaleOrder.h"
#include "DetailSaleOrderMapper.h"




bool DetailSaleOrder::insertdetailsaleorder(const Sor_infoDO& soiDO)
{
	string id = soiDO.getId();
	string pid = soiDO.getPid();
	string goods = soiDO.getGoods();
	string attr = soiDO.getAttr();
	string unit = soiDO.getUnit();
	string warehouse = soiDO.getWarehouse();
	int price = soiDO.getPrice();
	int nums = soiDO.getNums();
	int discouce = soiDO.getDiscount();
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
		discouce,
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

Sor_infoDO DetailSaleOrder::queryDetailByID(const string& id)
{
	if (id.empty())
	{
		std::cerr << "DetailSaleOrder::queryDetailByID: 查询失败，ID为空" << std::endl;
		return {};
	}

	const std::string sql = "SELECT * FROM `sor_info` WHERE `id` = ?";

	try
	{
		// 获取数据库会话
		SqlSession* session = getSqlSession();
		if (session == nullptr)
			throw std::runtime_error("获取数据库会话失败");
		// 构建操作列表，SqlSession 提供的 SQLPARAMS_PUSH 宏
		// 宏说明：SQLPARAMS_PUSH(参数集, 参数类型, 数据类型, 参数值)
		SqlParams params;
		SQLPARAMS_PUSH(params, "s", std::string, id);
		string record = session->executeQuery(sql,)
	}

}

int64_t DetailSaleOrder::queryAll()
{

}

bool DetailSaleOrder::deleteDetailByID(const string& id)
{

}
