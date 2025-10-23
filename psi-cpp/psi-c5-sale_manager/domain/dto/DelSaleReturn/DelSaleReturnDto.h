#pragma once
#ifndef _DEL_SALE_RETURN_DTO_H_
#define _DEL_SALE_RETURN_DTO_H_

#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

// 删除销售退货单 DTO
class DelSaleReturnDTO : public oatpp::DTO {
    DTO_INIT(DelSaleReturnDTO, DTO);

    // 退货单ID列表
    DTO_FIELD(List<String>, returnIds);
    DTO_FIELD_INFO(returnIds) {
        info->required = true;
    }
};

#include OATPP_CODEGEN_END(DTO)
#endif
