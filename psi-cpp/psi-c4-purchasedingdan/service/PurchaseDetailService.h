#pragma once
#ifndef _PURCHASEDETAIL_SERVICE_
#define _PURCHASEDETAIL_SERVICE_

#include "../domain/query/PurchaseDetailQuery.h"
#include "../domain/dto/PurchaseDetailDTO.h"         

class PurchaseDetailService
{
public:
    PurchaseDetailPageDTO::Wrapper listAll(const PurchaseDetailQuery::Wrapper& query);
};

#endif // !_PURCHASEDETAIL_SERVICE_