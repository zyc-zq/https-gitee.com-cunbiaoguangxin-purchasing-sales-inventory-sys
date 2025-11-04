#include "stdafx.h"
#include "SorService.h"
#include "dao/SorDAO/SorDAO.h"
#include "domain/do/SorDO.h"
#include "domain/do/SorInfoDO.h"

bool SorService::updateSaleOrder(const SorUpdateDTO::Wrapper& dto)
{
	if(!dto->id || dto->id->empty()) {
		return false;
	}
	auto id = dto->id->c_str();
	auto sorDO = std::make_shared<SorDO>();
	sorDO->setId(id);
	if(dto->customer && !dto->customer->empty()) {
		sorDO->setCustomer(dto->customer->c_str());
	}
	if(dto->time && !dto->time->empty()) {
		sorDO->setTime(dto->time->c_str());
	}
	if(dto->data && !dto->data->empty()) {
		sorDO->setData(dto->data->c_str());
	}
	if(dto->logistics && !dto->logistics->empty()) {
		sorDO->setLogistics(dto->logistics->c_str());
	}
	if(dto->people && !dto->people->empty()) {
		sorDO->setPeople(dto->people->c_str());
	}
	if(dto->actual && !dto->actual->empty()) {
		sorDO->setActual(dto->actual->c_str());
	}
	if(dto->arrival && !dto->arrival->empty()) {
		sorDO->setArrival(dto->arrival->c_str());
	}
	if(dto->file && !dto->file->empty()) {
		sorDO->setFile(dto->file->c_str());
	}
	SorDAO dao;
	return dao.SorUpdate(sorDO);
	
}

std::vector<SorExportSimpleDTO::Wrapper> SorService::querySimpleReport(const SorExportSimpleQuery::Wrapper& query)
{
	std::string startDate = query->startDate ? query->startDate->c_str() : "";
	std::string endDate = query->endDate ? query->endDate->c_str() : "";

	SorDAO dao;
	// 查询简单报表数据
	auto sorDOList = dao.querySimpleReport(startDate, endDate);
	std::vector<SorExportSimpleDTO::Wrapper> dtoList;
	for(const auto& sorDO : sorDOList) {
		auto dto = SorExportSimpleDTO::createShared();
		dto->frame = sorDO->getFrame();
		dto->customer = sorDO->getCustomer();
		dto->time = sorDO->getTime();
		dto->number = sorDO->getNumber();
		dto->total = sorDO->getTotal();
		dto->actual = sorDO->getActual();
		dto->arrival = sorDO->getArrival();
		dto->people = sorDO->getPeople();
		dto->examine = sorDO->getExamine();
		dto->state = sorDO->getState();
		dto->user = sorDO->getUser();
		dto->data = sorDO->getData();
		dtoList.push_back(dto);
	}
	return dtoList;
}

std::vector<SorExportDetailDTO::Wrapper> SorService::queryDetailReport(const SorExportDetailQuery::Wrapper& query)
{
	std::string orderNoLike = query->orderNoLike ? query->orderNoLike->c_str() : "";
	SorDAO dao;
	auto sorDOList = dao.queryDetailReport(orderNoLike);
	std::vector<SorExportDetailDTO::Wrapper> dtoList;
	for (const auto& sorDO : sorDOList) {
		auto dto = SorExportDetailDTO::createShared();
		dto->customer = sorDO->sor->getCustomer();
		dto->time = sorDO->sor->getTime();
		dto->number = sorDO->sor->getNumber();
		dto->total = sorDO->sor->getTotal();
		dto->actual = sorDO->sor->getActual();
		dto->people = sorDO->sor->getPeople();
		dto->arrival = sorDO->sor->getArrival();
		dto->logistics = sorDO->sor->getLogistics();
		dto->data = sorDO->sor->getData();

		auto items = oatpp::data::mapping::type::Vector<SorExportDetailItemDTO::Wrapper>::createShared();
		for (const auto& item : sorDO->sorInfoList) {
			auto itemDTO = SorExportDetailItemDTO::createShared();
			itemDTO->goodsName = item->getGoodsName();
			itemDTO->spec = item->getSpec();
			itemDTO->attr = item->getAttr();
			itemDTO->unit = item->getUnit();
			itemDTO->warehouse = item->getWarehouse();
			itemDTO->price = item->getPrice();
			itemDTO->nums = item->getNums();
			itemDTO->handle = item->getHandle();
			itemDTO->discount = item->getDiscount();
			itemDTO->dsc = item->getDsc();
			itemDTO->total = item->getTotal();
			itemDTO->data = item->getData();
			items->push_back(itemDTO);
		}
		dto->items = items;
		dtoList.push_back(dto);
	}
	return dtoList;
}