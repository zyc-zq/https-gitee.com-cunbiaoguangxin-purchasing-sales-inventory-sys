#pragma once

#ifndef _ADDSOBYSALE_H_
#define _ADDSOBYSALE_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "../../domain/vo/addPO_by_saleVO/addPO_by_saleVO.h"
#include "../../domain/dto/addSO_by_saleDTO/addSO_by_saleDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

// 通过现有销售订单生成销售单
#define API_TAG ZH_WORDS_GETTER("SO.tag")

class addSO_by_saleController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(addSO_by_saleController);
public://定义接口
	
	//定义描述：获得生成销售单数据
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("SO.summary"),
		addPO_by_sale, StringJsonVO::Wrapper, API_TAG);

	//定义端点：获得生成销售单数据
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/add/SO-by-sale", 
		addPO_by_sale, BODY_DTO(addSO_by_saleDTO::Wrapper, dto), executeAddSO(dto) );


private:
	//定义接口执行函数
	StringJsonVO::Wrapper executeAddSO(const addSO_by_saleDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController)

#endif