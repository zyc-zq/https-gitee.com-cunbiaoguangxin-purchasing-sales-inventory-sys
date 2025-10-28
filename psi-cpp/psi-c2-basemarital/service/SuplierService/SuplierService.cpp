#include "SuplierService.h"


SupplierListPageDTO::Wrapper SupplierService::listSuppliers(const SupplierQuery::Wrapper& query)
{
	// 构建返回分页对象
	auto pages = SupplierPageDTO::createShared();
	pages->pageIndex = query->pageIndex;
	pages->pageSize = query->pageSize;

	// 查询总数
	SupplierDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0)
	{
		return pages;
	}

	// 分页查询
	pages->total = count;
	pages->calcPages();
	std::list<SupplierDO> result = dao.selectWithPage(query);

	// DO -> DTO
	for (auto& sub : result)
	{
		auto dto = SupplierDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub,
			id, Id,
			name, Name,
			contact, Contact,
			phone, Phone,
			address, Address,
			email, Email
		);
		pages->addData(dto);
	}
	return pages;
}

SupplierDetailDTO::Wrapper SupplierService::getSupplierDetail(const oatpp::String& name)
{
	SupplierDAO dao;
	auto res = dao.selectByName(name);

	if (!res)
		return nullptr;

	auto dto = SupplierDTO::createShared();
	ZO_STAR_DOMAIN_DO_TO_DTO_1(dto, res,
		id, Id,
		name, Name,
		contact, Contact,
		phone, Phone,
		address, Address,
		email, Email
	);
	return dto;
}
