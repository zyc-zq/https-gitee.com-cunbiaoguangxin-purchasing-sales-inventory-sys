#include "stdafx.h"
#include "SellService.h"
#include "../../dao/SellDAO/SellDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"
#include <iostream>
bool  SellService::updateData(const SellUpdateDTO::Wrapper& dto) {
	// 组装DO数据
	SellDO selldata;
	if (dto->id) selldata.setId(dto->id.getValue({})); if (dto->source) selldata.setSource(dto->source.getValue({})); if (dto->frame) selldata.setFrame(dto->frame.getValue({})); if (dto->customer) selldata.setCustomer(dto->customer.getValue({})); if (dto->time) selldata.setTime(dto->time.getValue({})); if (dto->number) selldata.setNumber(dto->number.getValue({})); if (dto->total) selldata.setTotal(dto->total.getValue({})); if (dto->actual) selldata.setActual(dto->actual.getValue({})); if (dto->money) selldata.setMoney(dto->money.getValue({})); if (dto->cost) selldata.setCost(dto->cost.getValue({})); if (dto->account) selldata.setAccount(dto->account.getValue({})); if (dto->people) selldata.setPeople(dto->people.getValue({})); if (dto->logistics) selldata.setLogistics(dto->logistics.getValue({})); if (dto->file) selldata.setFile(dto->file.getValue({}));;
	if (dto->data) selldata.setData(dto->data.getValue({})); if (dto->more) selldata.setMore(dto->more.getValue({})); if (dto->examine) selldata.setExamine(dto->examine.getValue({})); if (dto->nucleus) selldata.setNucleus(dto->nucleus.getValue({})); if (dto->cse) selldata.setCse(dto->cse.getValue({})); if (dto->invoice) selldata.setInvoice(dto->invoice.getValue({})); if (dto->check) selldata.setCheck(dto->check.getValue({})); if (dto->user) selldata.setUser(dto->user.getValue({}));;
	// 执行数据修改
	SellDAO dao;
	return dao.update(selldata) == 1;
}
SellUpdatePageDTO::Wrapper SellService::listAll(const  SellListQuery::Wrapper& query) {
	// 构建返回对象
	auto pages = SellUpdatePageDTO::createShared();

	// 查询数据总条数
	SellDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0)
	{
		return pages;
	}

	// 分页查询数据
	pages->total = count;
	pages->calcPages();
	list<SellDO> result = dao.selectWithPage(query);
	// 将DO转换成DTO
	for (SellDO& sub : result)
	{
		auto dto = SellUpdateDTO::createShared();
		dto->id = sub.getId(); dto->time = sub.getTime(); dto->number = sub.getNumber(); dto->total = sub.getTotal(); dto->frame = sub.getFrame(); dto->customer = sub.getCustomer(); dto->user = sub.getUser(); dto->actual = sub.getActual(); dto->money = sub.getMoney(); dto->cost = sub.getCost(); dto->examine = sub.getExamine(); dto->nucleus = sub.getNucleus(); dto->cse = sub.getCse(); dto->invoice = sub.getInvoice(); dto->check = sub.getCheck();;
		pages->addData(dto);
	}
	return pages;
}



SalenoteDeleteResultVO::Wrapper SellService::batchDelete(const SalenoteDeleteDTO::Wrapper& dto)
{
    auto result = SalenoteDeleteResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) {
        return result;
    }

    for (const auto& id : *dto->orderIds) {
        if (!id) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }

        if (id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }

        try {
            std::string idStr = id->c_str();
            if (sellDAO.deleteById(idStr)) {
                result->successCount = result->successCount + 1;
            }
            else {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
            }
        }
        catch (...) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
        }
    }

    return result;
}

