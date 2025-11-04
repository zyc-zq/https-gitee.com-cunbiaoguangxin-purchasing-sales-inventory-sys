#include "stdafx.h"
#include "SellService.h"
#include "../../dao/SellDAO/SellDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"
#include <iostream>
#include"../../dao/SellInfoDAO/SellInfoDAO.h"
SellGenerateReturnDTO::Wrapper SellService::getSellGenerateReturn(const oatpp::String& number)
{
	SellDAO selldao;
	SellInfoDAO sellinfodao;
    auto& res = selldao.selectByNumber(number);
    if (res.empty())return SellGenerateReturnDTO::Wrapper();
	auto& selldo = res.front();//不知道这算不算移动构造会不会半路销毁
	//SellDO selldo;
	auto sellinfodos = sellinfodao.selectByPid(selldo.getId());
	auto dto = SellGenerateReturnDTO::createShared();
    dto->items = {};
    dto->source = selldo.getSource();//存疑
    dto->frame = selldo.getFrame();
    dto->customer = selldo.getCustomer();
    dto->time = selldo.getTime();
    dto->number = selldo.getNumber();
    dto->total = selldo.getTotal();
    dto->actual = selldo.getActual();
    dto->money = selldo.getMoney();
    dto->cost = selldo.getCost();
    dto->account = selldo.getAccount();
    dto->people = selldo.getPeople();
    dto->logistics = selldo.getLogistics();
    dto->file = selldo.getFile();
    dto->data = selldo.getData();
    dto->more = selldo.getMore();
    dto->examine = selldo.getExamine();
    dto->nucleus = selldo.getNucleus();
    dto->cse = selldo.getCse();
    dto->invoice = selldo.getInvoice();
    dto->check = selldo.getCheck();
    dto->user = selldo.getUser();
    for (auto& tmp : sellinfodos) {
        auto sellinfodto = SellToSreInfoDTO::createShared();
        sellinfodto->source = tmp.getSource();
        sellinfodto->goods = tmp.getGoods();
        sellinfodto->attr = tmp.getAttr();
        sellinfodto->unit = tmp.getUnit();
        sellinfodto->warehouse = tmp.getWarehouse();
        sellinfodto->batch = tmp.getBatch();
        sellinfodto->mfd = tmp.getMfd();
        sellinfodto->price = tmp.getPrice();
        sellinfodto->nums = tmp.getNums();
        sellinfodto->serial = tmp.getSerial();
        sellinfodto->discount = tmp.getDiscount();
        sellinfodto->dsc = tmp.getDsc();
        sellinfodto->total = tmp.getTotal();
        sellinfodto->tax = tmp.getTax();
        sellinfodto->tat = tmp.getTat();
        sellinfodto->tpt = tmp.getTpt();
        sellinfodto->data = tmp.getData();
        dto->items->push_back(sellinfodto);
    }
	return dto;
}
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

bool SellService::importData(const PayloadDTO& payload, const SellImportDTO::Wrapper& dto) {
    // TODO: 参数校验（必填项、取值范围、时间格式等）
    SellDAO dao;
    std::string sell_uuid;
    return dao.importData(payload, dto, sell_uuid);
}

SellAuditResultVO::Wrapper
SellService::batchApprove(const SellAuditDTO::Wrapper& dto) {
    auto result = SellAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) return result;

    SellDAO dao;
    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }
        try {
            // 已审核则直接算失败（也可算成功，看你业务口径）
            if (dao.isOrderApproved(id)) {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
                continue;
            }
            if (dao.approveById(id)) {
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

SellAuditResultVO::Wrapper
SellService::batchUnapprove(const SellAuditDTO::Wrapper& dto) {
    auto result = SellAuditResultVO::createShared();
    result->successCount = 0;
    result->failureCount = 0;
    result->failedOrderIds = oatpp::List<oatpp::String>::createShared();

    if (!dto || !dto->orderIds) return result;

    SellDAO dao;
    for (const auto& id : *dto->orderIds) {
        if (!id || id->empty()) {
            result->failureCount = result->failureCount + 1;
            result->failedOrderIds->push_back(id);
            continue;
        }
        try {
            // 未审核则无法反审核（业务口径同上）
            if (!dao.isOrderApproved(id)) {
                result->failureCount = result->failureCount + 1;
                result->failedOrderIds->push_back(id);
                continue;
            }
            if (dao.unapproveById(id)) {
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