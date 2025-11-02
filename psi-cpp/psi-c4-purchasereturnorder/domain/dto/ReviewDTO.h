#pragma once

#ifndef _REVIEWRETRUN_DTO_
#define _REVIEWRETRUN_DTO_
#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)




/**
 * 核销单数据传输对象
 */
class WriteOffOrderDTO : public oatpp::DTO
{
    DTO_INIT(WriteOffOrderDTO, DTO);
    // 主键ID
    API_DTO_FIELD_REQUIRE(Int32, id, ZH_WORDS_GETTER("writeOffOrder.field.id"), true);
    // 所属单据ID
    API_DTO_FIELD_REQUIRE(Int32, pid, ZH_WORDS_GETTER("writeOffOrder.field.pid"), true);
    // 核销类型
    API_DTO_FIELD_REQUIRE(String, type, ZH_WORDS_GETTER("writeOffOrder.field.type"), true);
    // 关联单据ID
    API_DTO_FIELD_REQUIRE(Int32, source, ZH_WORDS_GETTER("writeOffOrder.field.source"), true);
    // 单据时间（时间戳）
    API_DTO_FIELD_REQUIRE(Int32, time, ZH_WORDS_GETTER("writeOffOrder.field.time"), true);
    // 核销金额
    API_DTO_FIELD_REQUIRE(Float64, money, ZH_WORDS_GETTER("writeOffOrder.field.money"), true);
};



/**
 * 审核操作请求DTO
 */
class ReviewDTO : public oatpp::DTO {
    DTO_INIT(ReviewDTO, DTO);
    // 单据ID（必填，支持批量）
    API_DTO_FIELD_REQUIRE(List<Int64>, orderId, ZH_WORDS_GETTER("reviewRetrunOrder.field.OrderId"), true);
    // 审核人ID（必填）
    API_DTO_FIELD_REQUIRE(String, reviewerId, ZH_WORDS_GETTER("reviewRetrunOrder.field.ReviewerId"), true);
    // 审核备注（可选）
    API_DTO_FIELD_REQUIRE(String, remark, ZH_WORDS_GETTER("reviewRetrunOrder.field.Remark"), false);
};



#include OATPP_CODEGEN_END(DTO)
#endif // !_SAMPLE_DTO_