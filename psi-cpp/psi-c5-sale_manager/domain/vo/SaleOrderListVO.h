#pragma once

#include "../GlobalInclude.h"
#include "domain/dto/SaleOrderListDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class SaleOrderListPageJsonVO :public JsonVO<SaleOrderListPageDTO::Wrapper>{
	DTO_INIT(SaleOrderListPageJsonVO, JsonVO<SaleOrderListPageDTO::Wrapper>);
};

class SaleOrderDetailJsonVO :public JsonVO<SaleOrderDetailDTO::Wrapper> {
	DTO_INIT(SaleOrderDetailJsonVO, JsonVO<SaleOrderDetailDTO::Wrapper>);
};

/*
	将生成的销售单响应给客户端的JSON对象
*/
class SO_by_saleJsonVO : public JsonVO<addSO_by_saleDTO::Wrapper> {
	DTO_INIT(SO_by_saleJsonVO, JsonVO<addSO_by_saleDTO::Wrapper>);
};

/*
	将生成的销售单响应给客户端的JSON对象
*/
class PO_by_saleJsonVO : public JsonVO<addPO_by_saleDTO::Wrapper> {
	DTO_INIT(PO_by_saleJsonVO, JsonVO<addPO_by_saleDTO::Wrapper>);
};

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

class SorExportJsonVO : public JsonVO<SorExportDTO::Wrapper> {
    DTO_INIT(SorExportJsonVO, JsonVO<SorExportDTO::Wrapper>);
};


#include OATPP_CODEGEN_END(DTO)
