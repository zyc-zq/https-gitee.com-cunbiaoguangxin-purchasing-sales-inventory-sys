#include "stdafx.h"
#include "SreService.h"
#include "dao/SreInfoDAO/SreInfoDAO.h"
#include "../SreInfoService/SreInfoService.h"
#include "domain/do/SrebillDO.h"
#include "dao/SrebillDAO/SrebillDAO.h"
#include "id/UuidFacade.h"
#include <regex>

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

std::string SreService::addList(const SreAddDTO::Wrapper& dto) {
	//虽然标了下划线，但是生成id没问题
	UuidFacade uf(1);
	string sreid = uf.genUuid();

	//获取多条SreInfoDO并插入
	double totalMoney = 0;
	double actual = 0;
	if (dto->infos) {
		int serial = 0;
		SreInfoDAO infoDAO;
		for (auto& one : *dto->infos) {
			serial++;
			auto infoDO = make_shared<SreInfoDO>();
			infoDO->setId(uf.genUuid());
			infoDO->setPid(sreid);
			infoDO->setSource(one->source ? one->source->c_str() : "");
			infoDO->setGoods(one->goods ? one->goods->c_str() : "");
			infoDO->setAttr(one->attr ? one->attr->c_str() : "");
			infoDO->setUnit(one->unit ? one->unit->c_str() : "");
			infoDO->setWarehouse(one->warehouse ? one->warehouse->c_str() : "");
			infoDO->setBatch(one->batch ? one->batch->c_str() : "");
			infoDO->setMfd(one->mfd ? one->mfd->c_str() : "2025-1-1");
			infoDO->setSerial(std::to_string(serial));
			infoDO->setData(one->mfd ? one->data->c_str() : "");
			infoDO->setPrice(one->price ? *one->price : 0.0);
			infoDO->setNums(one->nums ? *one->nums : 0.0);
			infoDO->setDiscount(one->discount ? *one->discount : 0.0);
			
			//计算金额
			double total = infoDO->getNums() * infoDO->getPrice();
			totalMoney += total;
			double dsc = infoDO->getDiscount() * total;
			total -= dsc;
			actual += total;

			infoDO->setTotal(total);
			infoDO->setDsc(dsc);
			infoDO->setTax(0.0);		//找不到税率相关的传入入口
			infoDO->setTat(0.0);
			infoDO->setTpt(0.0);
			try {
				infoDAO.insert(infoDO);
			}
			catch (const exception& e) {
				OATPP_LOGE("SreService", "addList SreInfoDO Failed %s,serial = %d", e.what(),serial);
				return "";
			}
		}
	}else{
		return "";
	}

	//获取SreDO并插入
	auto sreDO = std::make_shared<SreDO>();
	sreDO->setId(sreid);
	sreDO->setSource(dto->source ? dto->source->c_str() : "");
	sreDO->setFrame(dto->frame ? dto->frame->c_str() : "");
	sreDO->setCustomer(dto->customer ? dto->customer->c_str() : "");
	sreDO->setTime(dto->time ? dto->time->c_str() : "2025-1-1");
	sreDO->setNumber(dto->number ? dto->source->c_str() : "xxxx");

	sreDO->setTotal(totalMoney);
	sreDO->setActual(actual);
	sreDO->setMoney(dto->money ? *dto->money : 0.0);
	sreDO->setCost(dto->cost ? *dto->cost : 0.0);

	sreDO->setAccount(dto->account ? dto->account->c_str() : "");
	sreDO->setPeople(dto->people ? dto->people->c_str() : "");
	sreDO->setLogistics(dto->logistics ? dto->logistics->c_str() : "");
	sreDO->setFile(dto->file ? dto->file->c_str() : "");
	sreDO->setData(dto->data ? dto->data->c_str() : "");
	sreDO->setMore(dto->more ? dto->more->c_str() : "");
	sreDO->setUser(dto->user ? dto->user->c_str() : "");

	sreDO->setExamine(dto->examine ? *dto->examine : 0);
	sreDO->setNucleus(dto->nucleus ? *dto->nucleus : 0);
	sreDO->setCse(dto->cse ? *dto->cse : 0);
	sreDO->setInvoice(dto->invoice ? *dto->invoice : 0);
	sreDO->setCheck(dto->check ? *dto->check : 0);
	SreDAO sreDAO;
	try {
		sreDAO.insert(sreDO);
	}
	catch (const exception& e) {
		OATPP_LOGE("SreService", "addList sreDO Failed:%s", e.what());
		return "";
	}

	//获取SreBillDO并插入
	auto srebillDO = std::make_shared<SrebillDO>();
	srebillDO->setId(uf.genUuid());
	srebillDO->setPid(sreid);
	srebillDO->setType("");		//不清楚什么叫做核销类型
	srebillDO->setSource(dto->source ? dto->source->c_str() : "");
	srebillDO->setTime(dto->time ? dto->time->c_str() : "2025-1-1");
	srebillDO->setMoney(0);		//默认核销金额为0
	SrebillDAO billDAO;
	try {
		billDAO.insert(srebillDO);
	}
	catch (const exception& e) {
		OATPP_LOGE("SreService", "addList SrebillDO Failed %s", e.what());
		return "";
	}
	return sreDO->getId();
}