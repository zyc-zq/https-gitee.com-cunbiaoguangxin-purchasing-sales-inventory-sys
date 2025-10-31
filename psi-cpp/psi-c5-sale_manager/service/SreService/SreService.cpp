#include "stdafx.h"
#include "SreService.h"
#include "dao/SreInfoDAO/SreInfoDAO.h"
#include "../SreInfoService/SreInfoService.h"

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
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, id, Id, frame, Frame, customer, Customer, time, Time,number, Number);
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, totalMoney, Total, actual, Actual, money, Money, cost, Cost,people, People, data, Data);
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, examine, Examine, nucleus, Nucleus, cse, Cse, invoice, Invoice, check, Check, user, User);
		sreLists->addData(dto);
	}

	return sreLists;
}

SreDetailDTO::Wrapper SreService::getDetail(const SreDetailQuery::Wrapper& query) {
	SreListDTO listDto;
	SreInfoDAO infDao;
	SreDAO listDao;
	SreInfoService infService;
	auto detail = SreDetailDTO::createShared();

	//listDO转为detailDTO中的对应部分
	uint64_t count = listDao.countById(query);
	if (count <= 0) {
		return detail;
	}

	//实际上list内只有一个变量,但是不知道为什么用front取值会显示临时变量被销毁
	for (auto& listDo : listDao.selectById(query)) {
		ZO_STAR_DOMAIN_DO_TO_DTO(detail, listDo, id, Id, frame, Frame, customer, Customer, time, Time, number, Number);
		ZO_STAR_DOMAIN_DO_TO_DTO(detail, listDo, totalMoney, Total, actual, Actual, money, Money, cost, Cost, people, People, data, Data);
		ZO_STAR_DOMAIN_DO_TO_DTO(detail, listDo, examine, Examine, nucleus, Nucleus, cse, Cse, invoice, Invoice, check, Check, user, User);
	}
	
	count = infDao.count(query);
	if (count <= 0) {
		return detail;
	}
	detail->handle = count;
	auto infos = infService.getSreInfosByid(query);
	detail->sreinfos = infos;
	return detail;
}