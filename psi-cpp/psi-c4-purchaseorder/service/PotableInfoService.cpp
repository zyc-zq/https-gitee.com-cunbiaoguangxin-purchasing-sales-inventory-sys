#include"stdafx.h"
#include"./PotableInfoService.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"
#include"../dao/PotableInfoDAO.h"
#include"../domain/dto/PotableInfoDTO.h"
#include"../domain/do/PotableInfoDO.h"

PotableInfoDTO::Wrapper PotableInfoService::tableInfo(const PotableInfoQuery::Wrapper& query)
{
		auto pages= PotableInfoDTO::createShared();
		PotableInfoDAO dao;
		// 查询数据总条数
		auto res = dao.selectPotableInfoPID(query);
	//将DO转换成DTO
		for (auto& sud:res) {
			auto dto = Potable_InfoDTO::createShared();
			ZO_STAR_DOMAIN_DO_TO_DTO(dto, sud, name, Name, attr, Attr, unit, Unit, warehouse, Warehouse,
				data, Data, price, Price, nums, Nums, dsc, Dsc, total, Total);
			pages->addData(dto);
		}

	return pages;
	
}