#include "SupplierService.h"
#include "../../dao/SupplierDAO/SupplierDAO.h"


SupplierListPageDTO::Wrapper SupplierService::listSuppliers(const SupplierQuery::Wrapper& query)
{
	// 构建返回分页对象
	auto pages = SupplierListPageDTO::createShared();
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
	/*for (auto& sub : result)
	{
		auto dto = SupplierDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub,
			id, Id,
			name, Name,
			category, Category,
			rate, Rate,
			bank, Bank,
			account, Account,
			tax, Tax,
			balance, Balance,
			frame, Frame,
			user, User,
			data, Data,
			contacts, Contacts
		);
		pages->addData(dto);
	}*/
	for (auto& sub : result)
	{
		auto dto = SupplierListDTO::createShared();
		dto->id = sub.getId();
		dto->name = sub.getName();
		dto->category = sub.getCategory();
		dto->rate = std::to_string(sub.getRate());   // 如果是double
		dto->bank = sub.getBank();
		dto->account = sub.getAccount();
		dto->tax = sub.getTax();
		dto->balance = std::to_string(sub.getBalance()); // 如果是double
		dto->frame = sub.getFrame();
		dto->user = sub.getUser();
		dto->data = sub.getData();
		dto->contacts = sub.getContacts();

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

	//auto dto = SupplierDTO::createShared();
	//ZO_STAR_DOMAIN_DO_TO_DTO_1(dto, res,
	//	id, Id,
	//	name, Name,
	//	category, Category,
	//	rate, Rate,
	//	bank, Bank,
	//	account, Account,
	//	tax, Tax,
	//	balance, Balance,
	//	frame, Frame,
	//	user, User,
	//	data, Data,
	//	contacts, Contacts
	//);
	//auto dto = SupplierDetailDTO::createShared();
	auto dto = SupplierDetailDTO::createShared();
	dto->id = std::stoi(res->getId());
	dto->name = res->getName();
	dto->category = res->getCategory();
	dto->rate = res->getRate();
	dto->bank = res->getBank();
	dto->account = res->getAccount();
	dto->tax = res->getTax();
	dto->balance = res->getBalance();
	dto->frame = std::stoi(res->getFrame());
	dto->user = std::stoi(res->getUser());
	dto->data = res->getData();
	dto->contacts = res->getContacts();
	return dto;
}
