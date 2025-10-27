#include "stdafx.h"
#include "PersonnelService.h"
#include "dao/Personnel/PersonnelDAO.h"
#include "id/UuidFacade.h"

PeopleDeleteReportDTO::Wrapper PersonnelService::removePeopleByIds(const oatpp::List<oatpp::String>& ids)
{
	PersonnelDAO dao;
	auto result = PeopleDeleteReportDTO::createShared();
	result->total = ids->size();
	result->succnt = 0;
	result->failed = 0;
	result->details = oatpp::List<PeopleDeleteDetailDTO::Wrapper>::createShared();

	for (auto id : *ids.get()) {
		auto detail = PeopleDeleteDetailDTO::createShared();
		detail->personId = id;
		try {
			bool ok = dao.deleteById(id);
			if (ok) {
				detail->success = true;
				detail->message = u8"删除成功";
				result->succnt = result->succnt + 1;
			}
			else {
				detail->success = false;
				detail->message = u8"删除失败";
				result->failed = result->failed + 1;
			}
		}
		catch (const std::exception& e) {
			detail->success = false;
			string s = u8"存在关联数据，无法删除：";
			s += e.what();
			detail->message = s;
			result->failed = result->failed + 1;
		}
		result->details->push_back(detail);
	}
	return result;
}

PeopleImportReportDTO::Wrapper PersonnelService::importPeopleFromExcel(const oatpp::List<PersonnelImportDTO::Wrapper>& dtolist)
{
	//返回第一个参数为成功的条数 第二个参数为失败的条数
	int successCnt = 0;
	int failCnt = 0;
	std::vector<PeopleImportErrorDTO::Wrapper> errorList;
	UuidFacade uf;
	PersonnelDAO dao;

	int rowIndex = 1;
	for (auto dto : *dtolist) {
		rowIndex++;
		PersonnelFileDO da;

		//生成唯一标识
		std::string id = uf.genUuid();
		da.setId(id);
	
		ZO_STAR_DOMAIN_DTO_TO_DO(da, dto, Name, name, Py, py, Number, number, Frame, frame, Sex, sex, Tel, tel, Add, add, Card, card, Data, data, More, more);
		try {
			bool success=dao.insert(da);
			if (success) successCnt++;
			else {
				failCnt++;
				auto err = PeopleImportErrorDTO::createShared();
				err->row = rowIndex;
				err->field = "dato";
				err->value = dto->name;// 如何判断哪个参数出错
				err->message = "insert failed";
				errorList.push_back(err);
			}
		}
		catch (std::exception& e) {
			failCnt++;
			auto err = PeopleImportErrorDTO::createShared();
			err->row = rowIndex;
			err->field = "dato";
			err->value = dto->name;// 如何判断哪个参数出错
			err->message = e.what();
			errorList.push_back(err);
		}
	}
	auto report= PeopleImportReportDTO::createShared();
	report->total = successCnt + failCnt;
	report->success = successCnt;
	report->failed = failCnt;
	for (auto& e : errorList) {
		report->errors->push_back(e);
	}
	return report;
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


// 新增人员
oatpp::String PersonnelService::addPersonnel(const PersonnelAddDTO::Wrapper& dto) {
    PersonnelDAO dao;
    UuidFacade uf;

    auto po = std::make_shared<PersonnelFileDO>();
    po->setId(uf.genUuid());
    po->setName(dto->name ? dto->name->c_str() : "");
    po->setPy(""); // 可选，拼音生成逻辑
    po->setNumber(dto->number ? dto->number->c_str() : "");
    po->setFrame(dto->frame ? dto->frame->c_str() : "");
    po->setSex((dto->sex && *dto->sex == u8"男") ? 1 : 0);
    po->setTel(dto->tel ? dto->tel->c_str() : "");
    po->setAdd(dto->add ? dto->add->c_str() : "");
    po->setCard(dto->card ? dto->card->c_str() : "");
    po->setData(dto->data ? dto->data->c_str() : "");
    po->setMore("");

    try {
        if (dao.insert(po)) {
            return po->getId().c_str();
        }
    }
    catch (const std::exception& e) {
        OATPP_LOGE("PersonnelService", "Add personnel failed: %s", e.what());
    }
    return nullptr;
}

// 批量修改人员
bool PersonnelService::modifyPersonnel(const oatpp::List<PersonnelEditDTO::Wrapper>& dtolist)
{
    PersonnelDAO dao;
    bool allSuccess = true;

    for (auto dto : *dtolist) {
        if (!dto->id || dto->id->empty()) {
            OATPP_LOGE("PersonnelService", "Missing ID in modifyPersonnel");
            allSuccess = false;
            continue;
        }

        auto po = std::make_shared<PersonnelFileDO>();
        po->setId(dto->id->c_str());
        po->setName(dto->name ? dto->name->c_str() : "");
        po->setPy("");
        po->setNumber(dto->number ? dto->number->c_str() : "");
        po->setFrame(dto->frame ? dto->frame->c_str() : "");
        po->setSex((dto->sex && *dto->sex == u8"男") ? 1 : 0);
        po->setTel(dto->tel ? dto->tel->c_str() : "");
        po->setAdd(dto->add ? dto->add->c_str() : "");
        po->setCard(dto->card ? dto->card->c_str() : "");
        po->setData(dto->data ? dto->data->c_str() : "");
        po->setMore("");

        try {
            if (!dao.updateById(po)) {
                allSuccess = false;
                OATPP_LOGE("PersonnelService", "Update failed for id=%s", dto->id->c_str());
            }
        }
        catch (const std::exception& e) {
            OATPP_LOGE("PersonnelService", "Exception updating id=%s: %s", dto->id->c_str(), e.what());
            allSuccess = false;
        }
    }

    return allSuccess;
}


// 检查人员编号是否存在
bool PersonnelService::checkNumberExists(const oatpp::String& number)
{
    if (!number || number->empty())
        return false;

    PersonnelDAO dao;
    return dao.existsByNumber(number);
}


