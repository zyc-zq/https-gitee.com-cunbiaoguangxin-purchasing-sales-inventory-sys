//#pragma once
//
////销售退货单
//#ifndef _SRECONTROLLER_H_
//#define _SRECONTROLLER_H_
//
//#include "ApiHelper.h"
//#include "domain/vo/BaseJsonVO.h"
//#include "domain/query/SreQuery.h"
//#include "domain/vo/SreVO.h"
//
//#include OATPP_CODEGEN_BEGIN(ApiController)
//
//#define API_TAG ZH_WORDS_GETTER("cus.tag")
//
//class SreController : public oatpp::web::server::api::ApiController {
//	API_ACCESS_DECLARE(SreController);
//public://定义接口
//
//
//private://定义接口执行函数
//
//};
//
//#include OATPP_CODEGEN_END(ApiController)
//
//#endif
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

class SreController : public oatpp::web::server::api::ApiController {
	API_ACCESS_DECLARE(SreController);
public://定义接口

    // 接口 1：修改销售退货单（POST 请求）
    // 接口描述（元信息定义：标题、端点名、返回值、标签）
    API_DEF_ENDPOINT_INFO_AUTH(
        ZH_WORDS_GETTER("Sre.update.summary"),  // 多语言标题：“修改销售退货单”
        updateSre,                               // 端点函数唯一标识
        StringJsonVO::Wrapper,                   // 返回值类型：操作结果提示
        API_TAG                                  // 模块标签
    );
    // 端点绑定（请求方法、路径、参数、执行逻辑）
    API_HANDLER_ENDPOINT_AUTH(
        API_M_POST,                              // HTTP 方法：POST
        "api/sre/update",                        // 接口路径
        updateSre,                               // 端点函数标识（与上面一致）
        BODY_DTO(SreUpdateDTO::Wrapper, sreUpdateDto),  // 请求体绑定 SreUpdateDTO
        executeUpdateSre(sreUpdateDto)           // 调用执行函数
    );

        // 接口 2：导出销售退货单简单报表（GET 请求）
    // 接口描述（元信息定义：标题、端点名、查询DTO、返回值、标签）
        API_DEF_ENDPOINT_INFO_QUERY_AUTH(
            ZH_WORDS_GETTER("Sre.export.simple.summary"),  // 多语言标题：“导出简单报表”
            exportSreSimple,                               // 端点函数唯一标识
            SreExportSimpleQuery,                          // 查询参数 DTO 类型
            ListJsonVO<SreExportSimpleQuery::Wrapper>::Wrapper,  // 返回值类型：简单报表列表
            API_TAG                                      // 模块标签
        );
        // 端点绑定（请求方法、路径、参数、执行逻辑）
        API_HANDLER_ENDPOINT_OPTION_AUTH(
            API_M_GET,                               // HTTP 方法：GET
            "api/sre/export/simple",                 // 接口路径
            exportSreSimple,                         // 端点函数标识
            QUERIES(QueryParams, queryParams),       // 接收所有 URL 查询参数
            // 解析查询参数 + 调用执行函数
            API_HANDLER_QUERY_PARAM(userQuery, SreExportSimpleQuery,queryParams);
        return executeExportSreSimple(userQuery);
        );
        // 接口 3：导出销售退货单详细报表（GET 请求）
    // 接口描述（元信息定义：标题、端点名、查询DTO、返回值、标签）
        API_DEF_ENDPOINT_INFO_QUERY_AUTH(
            ZH_WORDS_GETTER("Sre.export.detail.summary"),  // 多语言标题：“导出详细报表”
            exportSreDetail,                               // 端点函数唯一标识
            SreExportDetailQuery,                          // 查询参数 DTO 类型
            ListJsonVO<SreExportDetailQuery::Wrapper>::Wrapper,  // 返回值类型：详细报表列表
            API_TAG                                      // 模块标签
        );
        // 端点绑定（请求方法、路径、参数、执行逻辑）
        API_HANDLER_ENDPOINT_OPTION_AUTH(
            API_M_GET,                               // HTTP 方法：GET
            "api/sre/export/detail",                 // 接口路径
            exportSreDetail,                         // 端点函数标识
            QUERIES(QueryParams, queryParams),       // 接收所有 URL 查询参数
            // 解析查询参数 + 调用执行函数
            API_HANDLER_QUERY_PARAM(userQuery, SreExportDetailQuery, queryParams);
        return executeExportSreDetail(userQuery);
        );
private://定义接口执行函数
    // 接口执行函数声明（空实现）返回“字符串类型”的响应
    StringJsonVO::Wrapper executeUpdateSre(const SreUpdateDTO::Wrapper& sreUpdateDto);

    std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> executeExportSreSimple(const SreExportSimpleQuery::Wrapper& query);

    std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> executeExportSreDetail(const  SreExportDetailQuery::Wrapper& query);

};

#include OATPP_CODEGEN_END(ApiController)

#endif