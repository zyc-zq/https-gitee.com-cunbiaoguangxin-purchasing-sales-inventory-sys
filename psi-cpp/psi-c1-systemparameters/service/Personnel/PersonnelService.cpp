#include "stdafx.h"
#include "PersonnelService.h"
#include "dao/Personnel/PersonnelDAO.h"

bool PersonnelService::removePeopleByIds(const oatpp::List<oatpp::String>& ids)
{
	PersonnelDAO dao;
	int deleteCnt = 0;
	for (auto id : *ids.get()) {
		if (dao.deleteById(id)) {
			deleteCnt++;
		}
	}
	return deleteCnt == ids->size();
}

std::pair<int, int> PersonnelService::importPeopleFromExcel(const oatpp::List<PersonnelImportDTO::Wrapper>& dtolist)
{
	//返回第一个参数为成功的条数 第二个参数为失败的条数
	int successCnt = 0;
	int failCnt = 0;
	
	UuidFacade uf;
	PersonnelDAO dao;
	for (auto dto : *dtolist) {
		PersonnelFileDO da;

		//生成唯一标识
		std::string id = uf.genUuid();
		da.setId(id);
	
		ZO_STAR_DOMAIN_DTO_TO_DO(da, dto, Name, name, Py, py, Number, number, Frame, frame, Sex, sex, Tel, tel, Add, add, Card, card, Data, data, More, more);
		bool success=dao.insert(da);
		if (success) successCnt++;
		else failCnt++;
	}
	return std::pair<int, int>(successCnt,failCnt);
}


oatpp::List<PersonnelExportDTO::Wrapper> PersonnelService::exportPeopleToExcel(const oatpp::List<oatpp::String>& ids)
{
	auto list = oatpp::List<PersonnelExportDTO::Wrapper>::createShared();
	PersonnelDAO dao;
	for (auto one : *ids) {
		auto dto = PersonnelExportDTO::createShared();
		auto res = dao.selectById(one);
		ZO_STAR_DOMAIN_DO_TO_DTO_1(dto, res, id, Id, name, Name, py, Py, number, Number, frame, Frame, sex, Sex, tel, Tel, add, Add, card, Card, data, Data ,more, More);
		list->push_back(dto);
	}
	return list;
}

bool PersonnelService::checkNumberExists(const oatpp::String& number)
{
	if (!number || number->empty()) return false;
	return false; // TODO: 未来连接 DAO
}

bool PersonnelService::checkFrameExists(const oatpp::String& orgId)
{
	if (!orgId || orgId->empty()) return false;
	return true; // TODO: 未来对接组织树
}

oatpp::String PersonnelService::addPersonnel(const PersonnelAddDTO::Wrapper& dto)
{
	// TODO: 插入数据库并返回 id
	return "personnel_temp_id";
}
