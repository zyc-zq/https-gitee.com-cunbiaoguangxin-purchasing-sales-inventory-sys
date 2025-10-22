#ifndef _PURCHASEDETAILQUERY_H_
#define _PURCHASEDETAILQUERY_H_

#include "../GlobalInclude.h"
#include "domain/query/PageQuery.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/*
 * 采购订单详情查询对象
 *
 */

class PurchaseDetailQuery : public PageQuery
{
    DTO_INIT(PurchaseDetailQuery, PageQuery);
    // ID
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("purchase.detail.id"));
    // 供应商
    API_DTO_FIELD_DEFAULT(String, supplier, ZH_WORDS_GETTER("purchase.detail.supplier"));
    // 单据日期
    API_DTO_FIELD_DEFAULT(String, docDate, ZH_WORDS_GETTER("purchase.detail.docDate"));
    // 单据编号
    API_DTO_FIELD_DEFAULT(String, docNo, ZH_WORDS_GETTER("purchase.detail.docNo"));
    // 商品名称
    API_DTO_FIELD_DEFAULT(String, goodsName, ZH_WORDS_GETTER("purchase.detail.goodsName"));
    // 商品编号
    API_DTO_FIELD_DEFAULT(String, goodsNo, ZH_WORDS_GETTER("purchase.detail.goodsNo"));
    // 规格型号
    API_DTO_FIELD_DEFAULT(String, specModel, ZH_WORDS_GETTER("purchase.detail.specModel"));
    // 辅助属性
    API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("purchase.detail.attr"));
    // 单位
    API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("purchase.detail.unit"));
    // 仓库
    API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("purchase.detail.warehouse"));
    // 单价
    API_DTO_FIELD_DEFAULT(Float64, price, ZH_WORDS_GETTER("purchase.detail.price"));
    // 数量
    API_DTO_FIELD_DEFAULT(Int32, qty, ZH_WORDS_GETTER("purchase.detail.qty"));
    // 入库数量
    API_DTO_FIELD_DEFAULT(Int32, inQty, ZH_WORDS_GETTER("purchase.detail.inQty"));
    // 单据金额
    API_DTO_FIELD_DEFAULT(Float64, docAmount, ZH_WORDS_GETTER("purchase.detail.docAmount"));
    // 实际金额
    API_DTO_FIELD_DEFAULT(Float64, actualAmount, ZH_WORDS_GETTER("purchase.detail.actualAmount"));
    // 关联人员
    API_DTO_FIELD_DEFAULT(String, relatedPerson, ZH_WORDS_GETTER("purchase.detail.relatedPerson"));
    // 到货日期
    API_DTO_FIELD_DEFAULT(String, arrivalDate, ZH_WORDS_GETTER("purchase.detail.arrivalDate"));
    // 物流信息
    API_DTO_FIELD_DEFAULT(String, logisticsInfo, ZH_WORDS_GETTER("purchase.detail.logisticsInfo"));
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, remark, ZH_WORDS_GETTER("purchase.detail.remark"));

};

#include OATPP_CODEGEN_END(DTO)

#endif // !_PURCHASEDETAILQUERY_H_