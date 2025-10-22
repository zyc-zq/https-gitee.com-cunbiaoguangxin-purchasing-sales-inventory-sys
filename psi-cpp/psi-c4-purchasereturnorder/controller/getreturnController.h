#pragma once

#ifndef _GETRETURNCONTROLLER_H_
#define _GETRETURNCONTROLLER_H_

#include "ApiHelper.h"
#include "domain/query/getreturnlist.h"
#include "domain/query/getreturndetail.h"
#include "domain/vo/getreturnlistVo.h"
#include "domain/vo/getreturndetailVo.h"
#include "Macros.h"
#include "ServerInfo.h"
using namespace oatpp;

#include OATPP_CODEGEN_BEGIN(ApiController) //<- Begin Codegen
#define API_TAG ZH_WORDS_GETTER("purchasereturnorder.tag")

class getreturnController : public oatpp::web::server::api::ApiController
{
    // 添加访问定义
    API_ACCESS_DECLARE(getreturnController);
public:
    // 定义获取采购退货单列表接口描述
    API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("purchasereturnorder.query-list.summary"), queryList, getreturnlist, getreturnlistPageJsonVO::Wrapper, API_TAG);
    // // 定义获取采购退货单列表接口端点
    API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/purchasereturnorder/query-list", queryList, getreturnlist, executeQueryList(query));

    // 定义获取采购退货单详情接口描述
    API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("purchasereturnorder.query-detail.summary"), queryDetail, getreturndetailPageJsonVO::Wrapper, API_TAG,
        API_DEF_ADD_QUERY_PARAMS(String, "id", ZH_WORDS_GETTER("purchasereturnorder.detail-field.id"), "", true);
    );
    // 定义获取采购退货单详情接口端点
    API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/purchasereturnorder/query-detail", queryDetail, QUERY(String, id), executeQueryDetail(id));

private:
    //获取采购退货单列表接口
    getreturnlistPageJsonVO::Wrapper executeQueryList(const getreturnlist::Wrapper& query);
    //获取采购退货单详情接口
    getreturndetailPageJsonVO::Wrapper executeQueryDetail(const String& id);
};

#undef API_TAG
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen

#endif // _GETRETURNCONTROLLER_H_