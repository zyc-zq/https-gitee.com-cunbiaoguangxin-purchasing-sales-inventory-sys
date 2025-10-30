#pragma once
#ifndef _DINGDANDTO_H_
#define _DINGDANDTO_H_
#include "../GlobalInclude.h"

//// 前向声明
//class PayloadDTO;

#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 采购订单列表数据传输模型
 */
class DingdanListDTO : public oatpp::DTO {
	DTO_INIT(DingdanListDTO, DTO);

	// ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("dingdan.field.id"));
	// 关联单据
	API_DTO_FIELD_DEFAULT(String, source, ZH_WORDS_GETTER("dingdan.field.source"));
	// 所属组�?
	API_DTO_FIELD_DEFAULT(String, frame, ZH_WORDS_GETTER("dingdan.field.frame"));
	// 供应�?
	API_DTO_FIELD_DEFAULT(String, supplier, ZH_WORDS_GETTER("dingdan.field.supplier"));
	// 单据时间
	API_DTO_FIELD_DEFAULT(String, time, ZH_WORDS_GETTER("dingdan.field.time"));
	// 单据编号
	API_DTO_FIELD_DEFAULT(String, number, ZH_WORDS_GETTER("dingdan.field.number"));
	// 单据金额
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("dingdan.field.total"));
	// 实际金额
	API_DTO_FIELD_DEFAULT(Float64, actual, ZH_WORDS_GETTER("dingdan.field.actual"));
	// 关联人员
	API_DTO_FIELD_DEFAULT(String, people, ZH_WORDS_GETTER("dingdan.field.people"));
	// 到货时间
	API_DTO_FIELD_DEFAULT(String, arrival, ZH_WORDS_GETTER("dingdan.field.arrival"));
	// 物流信息
	API_DTO_FIELD_DEFAULT(String, logistics, ZH_WORDS_GETTER("dingdan.field.logistics"));
	// 单据附件
	API_DTO_FIELD_DEFAULT(String, file, ZH_WORDS_GETTER("dingdan.field.file"));
	// 备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("dingdan.field.data"));
	// 扩展信息
	API_DTO_FIELD_DEFAULT(String, more, ZH_WORDS_GETTER("dingdan.field.more"));
	// 审核状�?
	API_DTO_FIELD_DEFAULT(Int32, examine, ZH_WORDS_GETTER("dingdan.field.examine"));
	// 入库状�?
	API_DTO_FIELD_DEFAULT(Int32, state, ZH_WORDS_GETTER("dingdan.field.state"));
	// 制单�?
	API_DTO_FIELD_DEFAULT(String, user, ZH_WORDS_GETTER("dingdan.field.user"));
	
};	


/**
 * 采购订单列表分页数据传输模型
 */
class DingdanListPageDTO : public PageDTO<DingdanListDTO::Wrapper> {
	DTO_INIT(DingdanListPageDTO, PageDTO<DingdanListDTO::Wrapper>);
};

/**
 * 采购订单详情数据传输模型
 */
class DingdanDetailDTO : public oatpp::DTO {
	DTO_INIT(DingdanDetailDTO, DTO);

	// ID
	API_DTO_FIELD_DEFAULT(String, id, ZH_WORDS_GETTER("dingdan.detail.id"));
	// 所属ID
	API_DTO_FIELD_DEFAULT(String, pid, ZH_WORDS_GETTER("dingdan.detail.pid"));
	// 所属商�?
	API_DTO_FIELD_DEFAULT(String, goods, ZH_WORDS_GETTER("dingdan.detail.goods"));
	// 辅助属�?
	API_DTO_FIELD_DEFAULT(String, attr, ZH_WORDS_GETTER("dingdan.detail.attr"));
	// 单位
	API_DTO_FIELD_DEFAULT(String, unit, ZH_WORDS_GETTER("dingdan.detail.unit"));
	// 仓库
	API_DTO_FIELD_DEFAULT(String, warehouse, ZH_WORDS_GETTER("dingdan.detail.warehouse"));
	// 单价
	API_DTO_FIELD_DEFAULT(Float64, price, ZH_WORDS_GETTER("dingdan.detail.price"));
	// 数量
	API_DTO_FIELD_DEFAULT(Float64, nums, ZH_WORDS_GETTER("dingdan.detail.nums"));
	// 折扣�?
	API_DTO_FIELD_DEFAULT(Float64, discount, ZH_WORDS_GETTER("dingdan.detail.discount"));
	// 折扣�?
	API_DTO_FIELD_DEFAULT(Float64, dsc, ZH_WORDS_GETTER("dingdan.detail.dsc"));
	// 金额
	API_DTO_FIELD_DEFAULT(Float64, total, ZH_WORDS_GETTER("dingdan.detail.total"));
	// 税率
	API_DTO_FIELD_DEFAULT(Float64, tax, ZH_WORDS_GETTER("dingdan.detail.tax"));
	// 税额
	API_DTO_FIELD_DEFAULT(Float64, tat, ZH_WORDS_GETTER("dingdan.detail.tat"));
	// 价税合计
	API_DTO_FIELD_DEFAULT(Float64, tpt, ZH_WORDS_GETTER("dingdan.detail.tpt"));
	// 备注信息
	API_DTO_FIELD_DEFAULT(String, data, ZH_WORDS_GETTER("dingdan.detail.data"));
	// 入库数量
	API_DTO_FIELD_DEFAULT(Float64, handle, ZH_WORDS_GETTER("dingdan.detail.handle"));

	// 关联一个PayloadDTO负载数据对象
	CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);
};


#include OATPP_CODEGEN_END(DTO)

#endif // !_DINGDANDTO_H_
