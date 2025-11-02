#ifndef _SOR_MAPPER_H_
#define _SOR_MAPPER_H_

#include "Mapper.h"
#include "domain/do/SorDO.h"

/*
实现mapper的映射，将resultSet映射为一个智能指针的对象SorDO
*/
class SorMapper : public Mapper<PtrSorDO> {
public:
	//mapper的数量多余查询结果
	PtrSorDO mapper(ResultSet* resultSet) const override {
		PtrSorDO sorDO = std::make_shared<SorDO>();
		sorDO->setId(resultSet->getString("id"));
		sorDO->setFrame(resultSet->getString("frame"));
		sorDO->setCustomer(resultSet->getString("customer"));
		sorDO->setTime(resultSet->getString("time"));
		sorDO->setNumber(resultSet->getString("number"));
		sorDO->setTotal(resultSet->getDouble("total"));
		sorDO->setActual(resultSet->getDouble("actual"));
		sorDO->setPeople(resultSet->getString("people"));
		sorDO->setArrival(resultSet->getString("arrival"));
		sorDO->setLogistics(resultSet->getString("logistics"));
		sorDO->setData(resultSet->getString("data"));
		sorDO->setMore(resultSet->getString("more"));
		sorDO->setExamine(resultSet->getInt("examine"));
		sorDO->setState(resultSet->getInt("state"));
		sorDO->setUser(resultSet->getString("user"));
        sorDO->setFile(resultSet->getString("file"));
		//附件
		if (sorDO->getFile() != "") {
			PtrAnnexDO fd = std::make_shared<AnnexDO>();
			fd->setId(sorDO->getFile());
			fd->setName(resultSet->getString("name"));
			fd->setSavePath(resultSet->getString("save_path"));
			sorDO->setAnnex(fd);
		}
		return sorDO;
	}
};

class SorSimpleMapper : public Mapper<PtrSorDO> {
public:
	PtrSorDO mapper(ResultSet* resultSet) const override {
		cout << endl << "mapper" << endl;
		PtrSorDO sorDO = std::make_shared<SorDO>();
		sorDO->setId(resultSet->getString("id"));
		sorDO->setFrame(resultSet->getString("frame"));
		sorDO->setCustomer(resultSet->getString("customer"));
		sorDO->setTime(resultSet->getString("time"));
		sorDO->setNumber(resultSet->getString("number"));
		sorDO->setTotal(resultSet->getDouble("total"));
		sorDO->setActual(resultSet->getDouble("actual"));
		sorDO->setArrival(resultSet->getString("arrival"));
		sorDO->setPeople(resultSet->getString("people"));
		sorDO->setExamine(resultSet->getInt("examine"));
		sorDO->setState(resultSet->getInt("state"));
		sorDO->setUser(resultSet->getString("user"));
		sorDO->setData(resultSet->getString("data"));
		cout << "mapper" << endl;
		return sorDO;
	}
};

#endif