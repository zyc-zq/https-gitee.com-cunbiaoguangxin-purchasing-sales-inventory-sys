#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 11:08:56

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

	  https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#include"domain/query/SaleOrderListQuery.h"
#include"domain/dto/SaleOrderListDTO.h""

class SellService
{
public:
    // 分页查询销售订单列表（条件+分页）
    SaleOrderListPageDTO::Wrapper listAll(const SaleOrderListQuery::Wrapper& query);

    // 获取指定销售订单详情
    SaleOrderDetailDTO::Wrapper getById(std::string id);

    // 获取生成销售单数据
    //SellGenerateDTO::Wrapper getSellGenerateData(const SellGenerateQuery::Wrapper& query);

    // 获取生成采购订单数据
    //PurchaseGenerateDTO::Wrapper getPurchaseGenerateData(const PurchaseGenerateQuery::Wrapper& query);

    // 新增销售订单???
    bool saveData(const SaleOrderAddDTO::Wrapper& dto);

    // 删除销售订单（支持批量）
    bool removeData(const SorDeleteDTO::Wrapper& ids);

    // 修改销售订单
    bool updateData(const SorUpdateDTO::Wrapper& dto);

    // 审核/反审核（支持批量）
    bool auditData(const SorAuditDTO::Wrapper& dto);

    // 导入数据
    bool importData(const SorImportDTO::Wrapper& dto);

    // 导出简单报表
    SorExportSimpleDTO::Wrapper exportSimpleReport(const oatpp::String& query);

    // 导出详细报表
    SorExportDetailDTO::Wrapper exportDetailReport(const oatpp::String& query);

};

