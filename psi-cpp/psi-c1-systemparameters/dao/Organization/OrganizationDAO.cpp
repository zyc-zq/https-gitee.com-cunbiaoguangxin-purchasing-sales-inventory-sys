#include "OrganizationDAO.h"
bool OrganizationDAO :: insertOrganization(const OrganizationDO& OrganizationDO)
{
	string id = OrganizationDO.getId();
	string data = OrganizationDO.getData();
	int sort = OrganizationDO.getSort();
	string pid = OrganizationDO.getPid();
	string name = OrganizationDO.getName();
	if (id.empty() || sort < 0 || pid.empty() || name.empty())
	{
		return false;
	}
	char sqlBuffer[1024] = { 0 };
	string sqlTemplate = "INSERT INTO `frame` (`id`,`pid`,`name`,`sort`,`data`) VALUES(`%s`,`%s`,`%s`,`%d`,`%s`)";
	snprintf(
		sqlBuffer,
		sizeof(sqlBuffer),
		sqlTemplate.c_str(),
		id.c_str(),
		pid.c_str(),
		name.c_str(),
		sort,
		data.c_str()
	);
	SqlSession* session = getSqlSession();
	int affectedRows = session->executeUpdate(sqlBuffer); // 执行插入，返回受影响行数
	return affectedRows > 0; // 受影响行数 >0 表示插入成功

}