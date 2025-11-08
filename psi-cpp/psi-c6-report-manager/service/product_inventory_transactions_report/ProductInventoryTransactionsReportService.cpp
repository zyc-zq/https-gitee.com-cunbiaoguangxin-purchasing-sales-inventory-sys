#include "stdafx.h"
#include "ProductInventoryTransactionsReportService.h"
#include "id/UuidFacade.h"
#include "../../dao/product_inventory_transactions_report/ProductInventoryTransactionsReportDAO.h"
// 放到最后导入防止编译冲突
#include "SimpleDateTimeFormat.h"
#include "Macros.h"

// 内联函数：将DO对象映射为DTO对象
inline void mapProductInventoryTransactionsReport(const PtrPitrViewDO& source, ProductInventoryTransactionsReportDTO::Wrapper& target) {
	// 基本商品信息
	target->bill_type = source->getBillType();
	target->frame = source->getFrame();
	target->seller = source->getSeller();
	target->time = source->getTime();
	target->number = source->getNumber();
	target->amount_documents = source->getAmount_documents();
	target->actual_amount = source->getActual_amount();
	target->bill_document = source->getBill_document();
	target->amount_payable = source->getAmount_payable();
	target->rate_payment = source->getRate_payment();
	target->verification_status = source->getVerification_status();
	target->data = source->getData();
}


ProductInventoryTransactionsReportPageDTO::Wrapper ProductInventoryTransactionsReportService::listAll(const ProductInventoryTransactionsReportQuery::Wrapper& query) {

	// 构建返回对象
	auto page = ProductInventoryTransactionsReportPageDTO::createShared();
	page->pageIndex = query->pageIndex;
	page->pageSize = query->pageSize;

	// 查询数据总条数
	ProductInventoryTransactionsReportDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0)
	{
		return page;
	}

	// 分页查询数据
	page->total = count;
	page->calcPages();
	list<PtrPitrViewDO> result = dao.selectWithPage(query, page->pageIndex, page->pageSize);
	// 将DO转换成DTO
	for (PtrPitrViewDO& sub : result)
	{
		auto dto = ProductInventoryTransactionsReportDTO::createShared();
		mapProductInventoryTransactionsReport(sub, dto);

		page->addData(dto);
	}
	return page;
}