#pragma once


#ifndef _REVIEWORDER_SERVICE_
#define _REVIEWORDER_SERVICE_
#include "domain/dto/ReviewDTO.h"

/**
 * 审核订单服务实现，演示基础的审核订单服务实现
 */
class ReviewOrderService
{
public:

	// 根据ID修改采购退货单的审核状态
	pair<bool, string> reviewOrder(const ReviewDTO::Wrapper& dto);

};

#endif // !_REVIEWORDER_SERVICE_