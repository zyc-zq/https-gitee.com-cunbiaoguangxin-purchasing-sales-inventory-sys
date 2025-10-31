#include "stdafx.h"
#include "Macros.h"
#include "SalesSummaryReportService.h"


SalesSummaryReportPageDTO::Wrapper SalesSummaryReportService::listAll(const SalesSummaryReportQuery::Wrapper& query)
{
	auto page = SalesSummaryReportPageDTO::createShared();
	page->pageIndex = query->pageIndex;
	page->pageSize = query->pageSize;

	//Log
	cout << "query->pageIndex:" << query->pageIndex << endl;
	cout << "query->pageSize:" << query->pageSize << endl;


	SalesSummaryReportDAO pd;
	auto count = pd.count(query);
	//Log
	cout << "count:" << count << endl;
	cout << "-----------------------------------------------------" << endl;
	if (count <= 0)
	{
		return page;
	}
	page->total = count;
	page->calcPages();


	//Log
	cout << "count:" << count << endl;
	cout << "-----------------------------------------------------" << endl;

	list<SalesSummaryReportViewDOPtr> list = pd.selectWithPage(query, page->pageIndex, page->pageSize);
	for (auto one : list)
	{
		auto dto = SalesSummaryReportReportDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO_1(dto, one,
			id, Id,
			goods, Goods,
			attr, Attr,
			warehouse, Warehouse,
			unit, Unit,
			sale_price, SalePrice,
			sale_amount, SaleNums,
			sale_sum, SaleTotal,
			return_price, SrePrice,
			return_amount, SreNums,
			return_sum, SreTotal,
			summary_amount, TotalNums,
			summary_sum, TotalAmount,
		);

		page->addData(dto);
	}
	return page;
}

