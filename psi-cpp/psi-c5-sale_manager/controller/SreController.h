#pragma once

//销售退货单
#ifndef _SRECONTROLLER_H_
#define _SRECONTROLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/SreQuery.h"
#include "domain/vo/SreVO.h"
#include "domain/dto/SreDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")
//需求：需要定义两个GET，一个POST。
class SreController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SreController);
	//1.定义查询接口描述
	// 1.1获取退货单列表
	ENDPOINT_INFO(querySreList) {
		//定义接口标题
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sre.get.list"));
		//定义默认授权参数
		API_DEF_ADD_AUTH();
		//定义响应格式
		API_DEF_ADD_RSP_JSON_WRAPPER(SreListJsonVO);
		//定义标签
		API_DEF_ADD_TAG(API_TAG);
		//定义分页查询参数描述
		API_DEF_ADD_PAGE_PARAMS();
		//定义其他查询参数描述
		//商品名称
		API_DEF_ADD_QUERY_PARAMS(String, "name", ZH_WORDS_GETTER("goods.field.name"), "knife", false);
		//单据编号
		API_DEF_ADD_QUERY_PARAMS(String, "number", ZH_WORDS_GETTER("sre.field.number"), "", false);
		//客户
		API_DEF_ADD_QUERY_PARAMS(String, "customer", ZH_WORDS_GETTER("sre.field.customer"), "", false);
		//关联人员
		API_DEF_ADD_QUERY_PARAMS(String, "people", ZH_WORDS_GETTER("sre.field.people"), "", false);
		//搜索开始时间
		API_DEF_ADD_QUERY_PARAMS(String, "begintime", ZH_WORDS_GETTER("sre.field.begintime"), "2020-01-01", false);
		//搜索结束时间
		API_DEF_ADD_QUERY_PARAMS(String, "endtime", ZH_WORDS_GETTER("sre.field.endtime"), "2030-01-01", false);
		//制单人
		API_DEF_ADD_QUERY_PARAMS(String, "user", ZH_WORDS_GETTER("sre.field.user"), "", false);
		//审核状态[0:未审核|1:已审核]
		API_DEF_ADD_QUERY_PARAMS(Int8, "examine", ZH_WORDS_GETTER("sre.field.examine"),, false);
		//核销状态[0:未核销|1:部分核销|2:已核销]
		API_DEF_ADD_QUERY_PARAMS(Int8, "nucleus", ZH_WORDS_GETTER("sre.field.nucleus"),, false);
		//费用状态[0:未结算|1:部分解释|2:已结算|3:无需结算]
		API_DEF_ADD_QUERY_PARAMS(Int8, "cse", ZH_WORDS_GETTER("sre.field.cse"),, false);
		//发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]
		API_DEF_ADD_QUERY_PARAMS(Int8, "invoice", ZH_WORDS_GETTER("sre.field.invoice"),, false);
		//核对状态[0:未核对|1:已核对]
		API_DEF_ADD_QUERY_PARAMS(Int8, "check", ZH_WORDS_GETTER("sre.field.check"),, false);
		//备注信息
		API_DEF_ADD_QUERY_PARAMS(String, "data", ZH_WORDS_GETTER("sre.field.data"), "", false);
	}

	// 1.2获取退货单详情
	ENDPOINT_INFO(querySreDetail) {
		// 定义接口标题
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sre.get.detail"));
		// 定义默认授权参数
		API_DEF_ADD_AUTH();
		// 定义响应参数格式
		API_DEF_ADD_RSP_JSON_WRAPPER(SreDetailJsonVO);
		// 定义标签
		API_DEF_ADD_TAG(API_TAG);
		// 定义查询参数-退货单id-listid
		API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("sre.filed.listid"),"N", true);
	}
	// 1.3
	ENDPOINT_INFO(sreAddList) {
		// 定义接口标题
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("sre.post.list"));
		// 定义默认授权参数
		API_DEF_ADD_AUTH();
		// 定义响应参数格式
		API_DEF_ADD_RSP_JSON_WRAPPER(SreDetailJsonVO);
		// 定义标签
		API_DEF_ADD_TAG(API_TAG);
	}

public:// 定义接口

	// 1.1获取退货单列表--定义查询接口
	ENDPOINT(API_M_GET, "/sre/list", querySreList, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		// 将查询参数解析为SreListQuery
		API_HANDLER_QUERY_PARAM(sreListQuery, SreListQuery, queryParams);
		// 调用执行函数
		API_HANDLER_RESP_VO(execSreQueryList(sreListQuery));
	}

	// 1.2获取退货单详情--定义查询接口
	ENDPOINT(API_M_GET, "/sre/detail", querySreDetail, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		// 将查询参数解析为SreDetailQuery
		API_HANDLER_QUERY_PARAM(sreDetailQuery, SreDetailQuery, queryParams);
		// 调用执行函数
		API_HANDLER_RESP_VO(execSreQueryDetail(sreDetailQuery));
	}

	// 1.3新增退货单
	ENDPOINT(API_M_POST, "/sre/add", sreAddList, BODY_DTO(SreAddDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME) {
		// 调用执行函数
		API_HANDLER_RESP_VO(execSreAddList(dto));
	}

private://定义接口执行函数

	//退货单分页查询数据
	SreListJsonVO::Wrapper execSreQueryList(const SreListQuery::Wrapper& query) {
		SreListJsonVO::Wrapper a;
		return a;
	}
	
	//退货单详情查询数据
	SreDetailJsonVO::Wrapper execSreQueryDetail(const SreDetailQuery::Wrapper& query) {
		SreDetailJsonVO::Wrapper b;
		return b;
	}

	//退货单
	StringJsonVO::Wrapper execSreAddList(const SreAddDTO::Wrapper& dto) {
		StringJsonVO::Wrapper c;
		return c;
	}
};

#include OATPP_CODEGEN_END(ApiController)

#endif