#pragma once

//销售单
#ifndef _SORVO_H_
#define _SORVO_H_

#include "../../GlobalInclude.h"


#include OATPP_CODEGEN_BEGIN(DTO)


// 批量删除销售单返回结果
class SalenoteDeleteResultVO : public oatpp::DTO {
    DTO_INIT(SalenoteDeleteResultVO, DTO);

    // 成功删除的订单数量
    DTO_FIELD(Int32, successCount) = 2;
    DTO_FIELD_INFO(successCount) {
        //info->description = "成功删除的订单数量";
    }

    // 删除失败的订单数量
    DTO_FIELD(Int32, failureCount) = 0;
    DTO_FIELD_INFO(failureCount) {
        //info->description = "删除失败的订单数量";
    }

    // 删除失败的订单ID列表
    DTO_FIELD(List<String>, failedOrderIds) = {};
    DTO_FIELD_INFO(failedOrderIds) {
        //info->description = "删除失败的订单ID列表";
    }
};

// 批量审核/反审核销售单返回结果
class SalenoteAuditResultVO : public oatpp::DTO {
    DTO_INIT(SalenoteAuditResultVO, DTO);

    // 成功审核/反审核的订单数量
    DTO_FIELD(Int32, successCount) = 2;
    DTO_FIELD_INFO(successCount) {
        //info->description = "成功处理的订单数量";
    }

    // 失败的订单数量
    DTO_FIELD(Int32, failureCount) = 0;
    DTO_FIELD_INFO(failureCount) {
        //info->description = "处理失败的订单数量";
    }

    // 失败的订单ID列表
    DTO_FIELD(List<String>, failedOrderIds) = {};
    DTO_FIELD_INFO(failedOrderIds) {
        //info->description = "处理失败的订单ID列表";
    }
};
class SalenoteDeleteJsonVO : public JsonVO<SalenoteDeleteResultVO::Wrapper> {
    DTO_INIT(SalenoteDeleteJsonVO, JsonVO<SalenoteDeleteResultVO::Wrapper>);
};

class SalenoteAuditJsonVO : public JsonVO<SalenoteAuditResultVO::Wrapper> {
    DTO_INIT(SalenoteAuditJsonVO, JsonVO<SalenoteAuditResultVO::Wrapper>);
};

//导出数据返回文件流
//导入暂时不返回vo
//其他接口可复用上面两个接口

#include OATPP_CODEGEN_END(DTO)

#endif // !_SORVO_H_