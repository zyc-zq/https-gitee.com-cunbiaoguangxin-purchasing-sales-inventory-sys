#pragma once

#include"domain/query/SaleOrderListQuery.h"
#include"domain/dto/SaleOrderListDTO.h""

class SorService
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

	bool updateSaleOrder(const SorUpdateDTO::Wrapper& dto);

    // 导出简单报表
    std::vector<SorExportSimpleDTO::Wrapper> querySimpleReport(const SorExportSimpleQuery::Wrapper& query);

    // 导出详细报表
    std::vector<SorExportDetailDTO::Wrapper> queryDetailReport(const SorExportDetailQuery::Wrapper& query);

};

