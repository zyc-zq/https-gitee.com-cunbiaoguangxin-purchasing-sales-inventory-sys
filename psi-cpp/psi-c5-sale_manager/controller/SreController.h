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

    //  接口定义 
    // 1. 修改销售退货单（POST 请求）
    ENDPOINT("POST", "api/sre/update", updateSre,
        BODY_DTO(SreUpdateDTO::Wrapper, sreUpdateDto));

    // 2. 导出销售退货单简单报表（GET 请求）
    ENDPOINT("GET", "api/sre/export/simple", exportSreSimple,
        QUERY(String, startDate, "startDate"),
        QUERY(String, endDate, "endDate"),
        QUERY(Int32, examineStatus, "examineStatus"));

    // 3. 导出销售退货单详细报表（GET 请求）
    ENDPOINT("GET", "api/sre/export/detail", exportSreDetail,
        QUERY(String, startDate, "startDate"),
        QUERY(String, endDate, "endDate"),
        QUERY(Int32, examineStatus, "examineStatus"));


private://定义接口执行函数
    // 接口执行函数声明（空实现）返回“字符串类型”的响应
    StringJsonVO::Wrapper execUpdateSre(const SreUpdateDTO::Wrapper& sreUpdateDto);

    // 执行函数：导出简单报表      返回类型可能会根据具体的VO决定!!
    ListJsonVO<SreListVO>::Wrapper execExportSreSimple(
        const String& startDate,
        const String& endDate,
        const Int32& examineStatus
    );
    // 执行函数：导出详细报表      返回类型可能会根据具体的VO决定!!
        ListJsonVO<SreDetailVO>::Wrapper execExportSreDetail(
        const String& orderNoLike,
        const String& customer,
        const Int32& examineStatus
    );
};

#include OATPP_CODEGEN_END(ApiController)

#endif