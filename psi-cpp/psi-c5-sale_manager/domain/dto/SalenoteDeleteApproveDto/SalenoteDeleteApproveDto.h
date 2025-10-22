#pragma once

//销售单

#ifndef _SORDTO_H_
#define _SORDTO_H_

#include "../../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)


// 删除销售单（支持批量）
class SalenoteDeleteDTO :public oatpp::DTO {
    DTO_INIT(SalenoteDeleteDTO, DTO);

    // 订单ID列表
    DTO_FIELD(List<String>, orderIds);
    DTO_FIELD_INFO(orderIds) {
        //	info->description = "要删除的订单ID列表";
        info->required = true;
    }
};

// 审核/反审核（支持批量）
class SalenoteAuditDTO :public oatpp::DTO {
    DTO_INIT(SalenoteAuditDTO, DTO);
    // 订单ID列表
    DTO_FIELD(List<String>, orderIds);
    DTO_FIELD_INFO(orderIds) {
        //    info->description = "要审核/反审核的订单ID列表";
        info->required = true;
    }

    // 审核备注（可选）
    DTO_FIELD(String, SalenoteauditRemark);
    DTO_FIELD_INFO(SalenoteauditRemark) {
        //    info->description = "审核备注信息";
    }
};



#include OATPP_CODEGEN_END(DTO)

#endif 