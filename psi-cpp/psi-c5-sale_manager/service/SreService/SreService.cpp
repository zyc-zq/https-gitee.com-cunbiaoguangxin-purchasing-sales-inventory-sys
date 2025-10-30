#include "stdafx.h"
#include "SreService.h"

SrePageDTO::Wrapper SreService::listAll(const SreListQuery::Wrapper& query) {
	//构建返回对象
    auto sreLists = SrePageDTO::createShared();
	sreLists->pageIndex = query->pageIndex;
	sreLists->pageSize = query->pageSize;

	//查询数据总条数
	SreDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0) {
		return sreLists;
	}

	//分页查询
	sreLists->total = count;
	sreLists->calcPages();
	list<SreViewDO> result = dao.selectWithPage(query);

	//SreViewDO转为SreListDTO并加入SrePageDTO
	for (SreViewDO& sub : result) {
		auto dto = SreListDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, id, Id, source, Source, frame, Frame, customer, Customer, time, Time, totalMoney, Total, actual, Actual, money, Money, cost, Cost);
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, account, Account, people, People, logistics, Logistics, file, File, data, Data, more, More);
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, examine, Examine, nucleus, Nucleus, cse, Cse, invoice, Invoice, check, Check, user, User);
		sreLists->addData(dto);
	}
	return sreLists;
}