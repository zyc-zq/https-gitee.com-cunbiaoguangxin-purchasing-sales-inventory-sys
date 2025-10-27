#pragma once


#ifndef _INVENTORYBALANCEREPORTQUERY_H  // 头文件保护宏（全大写+下划线）
#define _INVENTORYBALANCEREPORTQUERY_H

#include "../../GlobalInclude.h"
#include "domain/query/PageQuery.h"

#include OATPP_CODEGEN_BEGIN(DTO)

class InventoryBalanceReportQuery : public PageQuery {
    DTO_INIT(InventoryBalanceReportQuery, PageQuery);

    // 字段定义
    DTO_FIELD(String, goods);       // 商品名称/编号（例如："p1"）
    DTO_FIELD(Vector<String>, warehouse); // 仓库名称（）     //支持多仓库查询
    DTO_FIELD(String, time);        // 查询时间（格式：YYYY-MM-DD，例如："2025-10-20"）

    // 字段描述（国际化支持）
    DTO_FIELD_INFO(goods) {
        info->description = ZH_WORDS_GETTER("inventory_balance_report.field.goods");
    }
    DTO_FIELD_INFO(warehouse) {
        info->description = ZH_WORDS_GETTER("inventory_balance_report.field.warehouse");
    }
    DTO_FIELD_INFO(time) {
        info->description = ZH_WORDS_GETTER("inventory_balance_report.field.time");
    }
};

#include OATPP_CODEGEN_END(DTO)
#endif // _INVENTORYBALANCEREPORTQUERY_H