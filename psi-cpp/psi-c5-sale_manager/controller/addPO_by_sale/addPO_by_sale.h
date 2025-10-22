#pragma once

#ifndef _ADDPOBYSALE_H_
#define _ADDPOBYSALE_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "../../domain/vo/addPO_by_saleVO/addPO_by_saleVO.h"
#include "../../domain/dto/addPO_by_saleDTO/addPO_by_saleDTO.h"



#include OATPP_CODEGEN_BEGIN(ApiController)

// 通过现有销售订单生成采购订单
#define API_TAG ZH_WORDS_GETTER("PO.tag")

class addPO_by_saleController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(addPO_by_saleController);
public://定义接口
	//定义描述：获得生成采购订单数据
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("PO.summary"), addPO_by_sale,
		StringJsonVO::Wrapper, API_TAG);
	
	//定义端点：获得生成采购订单数据
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/add/PO-by-sale", 
		addPO_by_sale, BODY_DTO(addPO_by_saleDTO::Wrapper, dto), executeAddPO(dto));


private:
	//定义接口执行函数
	StringJsonVO::Wrapper executeAddPO(const addPO_by_saleDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController)

#endif