#pragma once
#ifndef _DEL_SALE_RETURN_VO_H_
#define _DEL_SALE_RETURN_VO_H_

#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

// 删除销售退货单结果 VO
class DelSaleReturnResultVO : public oatpp::DTO {
    DTO_INIT(DelSaleReturnResultVO, DTO);

    DTO_FIELD(Int32, successCount) = 0;
    DTO_FIELD(Int32, failureCount) = 0;
    DTO_FIELD(List<String>, failedReturnIds) = {};
};

class DelSaleReturnJsonVO : public JsonVO<DelSaleReturnResultVO::Wrapper> {
    DTO_INIT(DelSaleReturnJsonVO, JsonVO<DelSaleReturnResultVO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
#endif
