#ifndef _PURCHASELISTDTO_
#define _PURCHASELISTDTO_

#include "../GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(DTO)

/**
*采购订单列表传输模型
*
*/

class PurchaseListDTO : public oatpp::DTO
{
    DTO_INIT(PurchaseListDTO, DTO);
    // ------------条件---------------
    // 商品名称
    API_DTO_FIELD_DEFAULT(String, goodsName, ZH_WORDS_GETTER("purchase.list.goodsName"));
    // 单据编号
    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("purchase.list.number"));
    // 供应商
    API_DTO_FIELD_DEFAULT(String, supplier, ZH_WORDS_GETTER("purchase.list.supplier"));
    // 关联人员
    API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("purchase.list.people"));
    // 到货开始日期
    API_DTO_FIELD_DEFAULT(String, arrivalStart, ZH_WORDS_GETTER("purchase.list.arrivalStart"));
    // 到货结束日期
    API_DTO_FIELD_DEFAULT(String, arrivalEnd, ZH_WORDS_GETTER("purchase.list.arrivalEnd"));
    // 制单人
    API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("purchase.list.user"));
    // 审核状态
    API_DTO_FIELD_DEFAULT(Int32, examine, ZH_WORDS_GETTER("purchase.list.examine"));
    // 入库状态
    API_DTO_FIELD_DEFAULT(Int32, state, ZH_WORDS_GETTER("purchase.list.state"));
    // 备注信息
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("purchase.list.data"));
    // ------------条件---------------

    // ------------列表信息---------------
    // ID
    API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("purchase.list.id"));
    // 关联单据
    API_DTO_FIELD_DEFAULT(String, source, ZH_WORDS_GETTER("purchase.list.source"));
    // 所属组织
    API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("purchase.list.frame"));
    // 单据时间
    API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("purchase.list.time"));
    // 单据金额
    API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("purchase.list.total"));
    // 实际金额
    API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("purchase.list.actual"));
    // 到货时间
    API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("purchase.list.arrival"));
    // 物流信息
    API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("purchase.list.logistics"));
    // 单据附件
    API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("purchase.list.file"));
    // 扩展信息
    API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("purchase.list.more"));
    // ------------列表信息---------------
};


/*** 采购订单列表分页数据传输模型*/
class PurchaseListPageDTO : public PageDTO<PurchaseListDTO::Wrapper>
{
    DTO_INIT(PurchaseListPageDTO, PageDTO<PurchaseListDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_PURCHASELISTDTO_