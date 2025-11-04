#pragma once

//销售单
#ifndef _SELLVO_H_
#define _SELLVO_H_

#include "../GlobalInclude.h"
#include "../dto/SellDTO.h"
#include "domain/vo/BaseJsonVO.h"

#include OATPP_CODEGEN_BEGIN(DTO)
 
// 获取销售单列表（条件+分页）
class SellListJsonVO : public JsonVO<Object<SellListDTO>>
{

    DTO_INIT(SellListJsonVO, JsonVO<Object<SellListDTO>>);
};

// 获取单条商品信息（与销售单详情关联）
class SellSingleInfoJsonVO : public JsonVO<Object<SellSingleInfoDTO>>
{

    DTO_INIT(SellSingleInfoJsonVO, JsonVO<Object<SellSingleInfoDTO>>);
};

// 获取指定销售单详情
class SellDetailJsonVO : public SellListJsonVO
{

    DTO_INIT(SellDetailJsonVO, SellListJsonVO);

    // 销售单商品信息
    API_DTO_FIELD_REQUIRE(List<Object<SellSingleInfoJsonVO>>, infos, ZH_WORDS_GETTER("sell.field.infos"), false);
};

// 新增销售单后返回信息
class SellAddJsonVO : public StringJsonVO
{

    DTO_INIT(SellAddJsonVO, StringJsonVO);

    // 销售单 id
    API_DTO_FIELD_REQUIRE(String, id, ZH_WORDS_GETTER("sell.field.listid"), false);
};

// 批量删除销售单返回结果
class SalenoteDeleteResultVO : public oatpp::DTO {
    DTO_INIT(SalenoteDeleteResultVO, DTO);

    // 成功删除的订单数量
    DTO_FIELD(Int32, successCount) = 0;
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

#include OATPP_CODEGEN_END(DTO)

#endif // !_SELLVO_H_