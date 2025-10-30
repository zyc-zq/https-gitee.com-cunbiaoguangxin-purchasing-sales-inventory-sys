#include "stdafx.h"
#include "SreService.h"

SrePageDTO::Wrapper SreService::listAll(const SreListQuery::Wrapper& query) {
	cout << "Service In" << endl;
	//构建返回对象
    auto sreLists = SrePageDTO::createShared();
	sreLists->pageIndex = query->pageIndex;
	sreLists->pageSize = query->pageSize;

	//查询数据总条数
	SreDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0) {
		cout << "count zero" << endl;
		return sreLists;
	}

	//分页查询
	sreLists->total = count;
	cout << "count = " << count << endl;
	sreLists->calcPages();
	list<SreViewDO> result = dao.selectWithPage(query);
	
	cout << "Before DO to DTO" << endl;

	//SreViewDO转为SreListDTO并加入SrePageDTO
	for (SreViewDO& sub : result) {
		auto dto = SreListDTO::createShared();
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, id, Id, frame, Frame, customer, Customer, time, Time,number, Number);
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, totalMoney, Total, actual, Actual, money, Money, cost, Cost,people, People, data, Data);
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, examine, Examine, nucleus, Nucleus, cse, Cse, invoice, Invoice, check, Check, user, User);
		sreLists->addData(dto);
	}
	cout << "After DO to DTO" << endl;
	cout << "Service Out" << endl;

	return sreLists;
}