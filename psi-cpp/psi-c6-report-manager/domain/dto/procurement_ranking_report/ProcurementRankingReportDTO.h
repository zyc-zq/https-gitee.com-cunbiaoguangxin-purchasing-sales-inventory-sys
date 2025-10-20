#ifndef _PROCUREMENT_RANKING_REPORT_
#define _PROCUREMENT_RANKING_REPORT_
#include "../../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

//商品数据DTO
class GoodsDataDTO : public oatpp::DTO {
    DTO_INIT(GoodsDataDTO, DTO);

    API_DTO_FIELD_DEFAULT(Int32, id, ZH_WORDS_GETTER("procurement-ranking.field.id"));
    API_DTO_FIELD_DEFAULT(String, name, ZH_WORDS_GETTER("procurement-ranking.field.name"));
    API_DTO_FIELD_DEFAULT(String, py, ZH_WORDS_GETTER("procurement-ranking.field.py"));
    API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("procurement-ranking.field.number"));
    API_DTO_FIELD_DEFAULT(String, spec, ZH_WORDS_GETTER("procurement-ranking.field.spec"));
    API_DTO_FIELD_DEFAULT(Int32, category, ZH_WORDS_GETTER("procurement-ranking.field.category"));
    API_DTO_FIELD_DEFAULT(String, brand, ZH_WORDS_GETTER("procurement-ranking.field.brand"));
    API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("procurement-ranking.field.unit"));
    API_DTO_FIELD_DEFAULT(String, buy, ZH_WORDS_GETTER("procurement-ranking.field.buy"));
    API_DTO_FIELD_DEFAULT(String, sell, ZH_WORDS_GETTER("procurement-ranking.field.sell"));
    API_DTO_FIELD_DEFAULT(String, code, ZH_WORDS_GETTER("procurement-ranking.field.code"));
    API_DTO_FIELD_DEFAULT(String, location, ZH_WORDS_GETTER("procurement-ranking.field.location"));
    API_DTO_FIELD_DEFAULT(String, stock, ZH_WORDS_GETTER("procurement-ranking.field.stock"));
    API_DTO_FIELD_DEFAULT(Int32, type, ZH_WORDS_GETTER("procurement-ranking.field.type"));
    API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("procurement-ranking.field.data"));
    API_DTO_FIELD_DEFAULT(String, imgs, ZH_WORDS_GETTER("procurement-ranking.field.imgs"));
    API_DTO_FIELD_DEFAULT(String, details, ZH_WORDS_GETTER("procurement-ranking.field.details"));
    API_DTO_FIELD_DEFAULT(String, units, ZH_WORDS_GETTER("procurement-ranking.field.units"));
    API_DTO_FIELD_DEFAULT(String, strategy, ZH_WORDS_GETTER("procurement-ranking.field.strategy"));
    API_DTO_FIELD_DEFAULT(Int32, serial, ZH_WORDS_GETTER("procurement-ranking.field.serial"));
    API_DTO_FIELD_DEFAULT(Int32, batch, ZH_WORDS_GETTER("procurement-ranking.field.batch"));
    API_DTO_FIELD_DEFAULT(Int32, validity, ZH_WORDS_GETTER("procurement-ranking.field.validity"));
    API_DTO_FIELD_DEFAULT(Int32, protect, ZH_WORDS_GETTER("procurement-ranking.field.protect"));
    API_DTO_FIELD_DEFAULT(Int32, threshold, ZH_WORDS_GETTER("procurement-ranking.field.threshold"));
    API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("procurement-ranking.field.more"));
};


class ProcurementRankingDTO : public oatpp::DTO
{
	DTO_INIT(ProcurementRankingDTO, DTO);

    // 嵌套的商品数据对象
    API_DTO_FIELD_DEFAULT(Object<GoodsDataDTO>, goodsData, ZH_WORDS_GETTER("procurement-ranking.field.name"));

    // 采购排行相关字段
    API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("procurement-ranking.field.attr"));
    API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("procurement-ranking.field.unit"));
    API_DTO_FIELD_DEFAULT(Int64, nums, ZH_WORDS_GETTER("procurement-ranking.field.nums"));
    API_DTO_FIELD_DEFAULT(Int64, dsc, ZH_WORDS_GETTER("procurement-ranking.field.dsc"));
    API_DTO_FIELD_DEFAULT(Float32, tat, ZH_WORDS_GETTER("procurement-ranking.field.tat"));
    API_DTO_FIELD_DEFAULT(Float32, tpt, ZH_WORDS_GETTER("procurement-ranking.field.tpt"));
    API_DTO_FIELD_DEFAULT(Float32, bct, ZH_WORDS_GETTER("procurement-ranking.field.bct"));
    API_DTO_FIELD_DEFAULT(Float32, uct, ZH_WORDS_GETTER("procurement-ranking.field.uct"));

    //定义一个payloadDTO字段
    //CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);

};

//分页查询DTO
class ProcurementRankingPageDTO :public PageDTO<ProcurementRankingDTO::Wrapper>
{
    DTO_INIT(ProcurementRankingPageDTO, PageDTO<ProcurementRankingDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)
#endif