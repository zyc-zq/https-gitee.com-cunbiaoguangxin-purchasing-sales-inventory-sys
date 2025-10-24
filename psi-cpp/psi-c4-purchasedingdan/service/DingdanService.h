#pragma once
#ifndef _DINGDANSERVICE_H_
#define _DINGDANSERVICE_H_

#include "domain/query/DingdanQuery.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/vo/DingdanVO.h"
#include "domain/dto/DingdanDTO.h"
#include "domain/dto/DingdanExamineDTO.h"

#include "NacosClient.h"
/**
 * 订单业务逻辑类
 */
class DingdanService {

private:
	inline string getDfsServerAddrssUrl();

public:
	// 查询所有订单
	DingdanListPageJsonVO::Wrapper queryAllDingdan(const DingdanQuery::Wrapper& query);

	// 查询订单详细信息
	DingdanDetailJsonVO::Wrapper queryOneDingdan(const String& id);

	// 修改订单
	StringJsonVO::Wrapper modifyDingdan(const DingdanDetailDTO::Wrapper& dto);

	// 审核订单
	StringJsonVO::Wrapper examineDingdan(const DingdanExamineDTO::Wrapper& dto);

	// 反审核订单
	StringJsonVO::Wrapper unexamineDingdan(const DingdanExamineDTO::Wrapper& dto);

};


#endif // !_DINGDANSERVICE_H_