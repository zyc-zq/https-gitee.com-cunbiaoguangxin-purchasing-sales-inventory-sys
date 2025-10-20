#pragma once

//销售订单
#ifndef _SORVO_H_
#define _SORVO_H_

#include "../GlobalInclude.h"


#include OATPP_CODEGEN_BEGIN(DTO)

// 获取销售订单列表（条件+分页）
class SorListVO {};

// 获取指定销售订单详情
class SorDetailVO {};

// 批量删除销售订单返回结果
class SorDeleteResultVO : public oatpp::DTO {
    DTO_INIT(SorDeleteResultVO, DTO);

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

// 批量审核/反审核销售订单返回结果
class SorAuditResultVO : public oatpp::DTO {
    DTO_INIT(SorAuditResultVO, DTO);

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
class SorDeleteJsonVO : public JsonVO<SorDeleteResultVO::Wrapper> {
    DTO_INIT(SorDeleteJsonVO, JsonVO<SorDeleteResultVO::Wrapper>);
};

class SorAuditJsonVO : public JsonVO<SorAuditResultVO::Wrapper> {
    DTO_INIT(SorAuditJsonVO, JsonVO<SorAuditResultVO::Wrapper>);
};

//导出数据返回文件流
//导入暂时不返回vo
//其他接口可复用上面两个接口

#include OATPP_CODEGEN_END(DTO)

#endif // !_SORVO_H_