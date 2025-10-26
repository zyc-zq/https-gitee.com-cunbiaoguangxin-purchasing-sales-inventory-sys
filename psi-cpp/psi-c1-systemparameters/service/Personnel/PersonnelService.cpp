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

// 检查人员编号是否存在（暂时返回 false）
bool PersonnelService::checkNumberExists(const oatpp::String& number) {
	return false;
}

// 新增人员（暂时返回一个假ID）
oatpp::String PersonnelService::addPersonnel(const PersonnelAddDTO::Wrapper& dto) {
	return "TEMP_PERSONNEL_ID";
}

bool PersonnelService::modifyPersonnel(const oatpp::List<PersonnelEditDTO::Wrapper>& dtolist)
{
	// TODO: 这里以后再实现批量更新逻辑（目前只保证 Controller 层能编译运行）
	return true;
}
