#include "stdafx.h"
#include "ProcurementSummaryListService.h"
#include "../../dao/procurement_summary_list/ProcurementSummaryListDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"

ProcurementSummaryListPageDTO::Wrapper ProcurementSummaryListService::listAll(const ProcurementSummaryListQuery::Wrapper& query)
{
	// 构建返回对象
	auto pages = ProcurementSummaryListPageDTO::createShared();
	pages->pageIndex = query->pageIndex;
	pages->pageSize = query->pageSize;

	// 查询数据总条数
	ProcurementSummaryListDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0)
	{
		return pages;
	}

	// 分页查询数据
	pages->total = count;
	pages->calcPages();
	list<ProcurementSummaryListViewDO> result = dao.selectWithPage(query);
	// 将DO转换成DTO
	for (ProcurementSummaryListViewDO& sub : result)
	{
		auto dto = ProcurementSummaryListDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, goods, Goods, warehouse, Warehouse, unit, Unit, buyPrice, BuyPrice, buyNums, BuyNums,
			buyAmount, BuyAmount, brePrice, BrePrice, breNums, BreNums, breAmount, BreAmount, totalNums, TotalNums, totalAmount, TotalAmount,
			buyTotalAmount, BuyTotalAmount, breTotalAmount, BreTotalAmount, summaryAmount, SummaryAmount);

		// 按分组条件赋值对应字段（确保DTO能正确接收分组维度数据）
		if (query->supplier && !query->supplier.getValue("").empty()) {
			dto->supplier = sub.getDynamicField();
		}
		else if (query->user && !query->user.getValue("").empty()) {
			dto->user = sub.getDynamicField();
		}
		else if (query->people && !query->people.getValue("").empty()) {
			dto->people = sub.getDynamicField();
		}
		else if (query->orderMethod == "按供应商") {
			dto->supplier = sub.getDynamicField();
		}
		else if (query->orderMethod == "按用户") {
			dto->user = sub.getDynamicField();
		}
		else if (query->orderMethod == "按人员") {
			dto->people = sub.getDynamicField();
		}

		pages->addData(dto);
	}
	return pages;
}