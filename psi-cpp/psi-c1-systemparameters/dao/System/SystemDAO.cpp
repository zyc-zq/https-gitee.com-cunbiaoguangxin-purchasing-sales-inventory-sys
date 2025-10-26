
#include "SystemDAO.h"
#include "domain/do/System/SystemDO.h"
#include "SystemMapper.h"


uint64_t SystemDAO::count() {
	std::string sql = "SELECT COUNT(*) FROM sys;";
	return sqlSession->execute(sql);
}


list<PtrSystemDO> SystemDAO::selectAllSys() {
	std::string sql = "SELECT id, name, info, data FROM sys;";
	return sqlSession->executeQuery<PtrSystemDO>(sql, SystemMapper());
}

oatpp::Boolean SystemDAO::updateById(const list<PtrSystemDO>& data) {
	std::string sql = "UPDATE sys SET name=?, info=?, data=? WHERE id=?;";
	for (auto& one : data) {
		bool result = sqlSession->executeUpdate(sql, "%s%s%s%s", one->getName(), one->getInfo(), one->getRemark(), one->getId());
		if (result < 0) {
			sqlSession->rollbackTransaction();
			return oatpp::Boolean(false);
		}
	}
	sqlSession->commitTransaction();
	return oatpp::Boolean(true);
}