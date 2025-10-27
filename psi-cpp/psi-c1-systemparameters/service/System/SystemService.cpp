#include "SystemService.h"

oatpp::Vector<SystemDTO::Wrapper> SystemService::listAll() {
	SystemDAO systemDO;
	list<PtrSystemDO> result = systemDO.selectAllSys();
	auto vectorData = oatpp::Vector<SystemDTO::Wrapper>::createShared();
	for (auto& item : result) {
		auto dto = SystemDTO::createShared();
		dto->id = item->getId();
		dto->info = item->getInfo();
		dto->name = item->getName();
		dto->remark = item->getRemark();
		vectorData->emplace_back(dto);
	}
	return vectorData;
}

oatpp::Int32 SystemService::updateById(const oatpp::Vector<SystemDTO::Wrapper>& data) {
	SystemDAO systemDO;
	list<PtrSystemDO> datas;
	for (auto &one : (*data)) {
		if (!one->id) {		// id为空了
			return oatpp::Int32(5444);
		}
		if ((one->name = "name") && (!one->info || one->info == "")) {	// 系统名称不能为空
			return oatpp::Int32(5437);
		}
		if ((one->name = "company") && (!one->info || one->info =="")) {	// 公司名称不能为空
			return oatpp::Int32(5436);
		}
		if (one->id->size() > 48) {		// id太长了
			return oatpp::Int32(5443);
		}
		if (one->info->size() > 1000) {		// info太长了
			return oatpp::Int32(5442);
		}
		if (one->remark->size() > 64) {		// data太长了
			return oatpp::Int32(5440);
		}
		if (one->name->size() > 64) {		// name太长了
			return oatpp::Int32(5439);
		}
		auto dos = std::make_shared<SystemDO>();
		dos->setId(one->id);
		dos->setInfo(one->info);
		dos->setName(one->name);
		dos->setRemark(one->remark);
		datas.push_back(dos);
	}
	oatpp::Int32 result = systemDO.updateById(datas);
	return oatpp::Int32(result);
}
