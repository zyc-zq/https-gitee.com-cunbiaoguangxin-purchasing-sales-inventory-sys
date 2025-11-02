#ifndef _PURCHASEDATADTO_
#define _PURCHASEDATADTO_

#include "../GlobalInclude.h"
#include "PurchaseDetailDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)
/**
*生成采购单数据传输模型
*数据和采购订单详情一致，直接继承DTO即可
*/

class PurchaseDataDTO : public oatpp::DTO
{
    DTO_INIT(PurchaseDataDTO, PurchaseDetailDTO);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_PURCHASEDATADTO_