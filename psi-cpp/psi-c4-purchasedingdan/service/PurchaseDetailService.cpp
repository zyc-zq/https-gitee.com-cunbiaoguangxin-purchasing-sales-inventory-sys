#include "stdafx.h"
#include "PurchaseDetailService.h"
#include "id/UuidFacade.h"
#include "../dao/PurchaseDetailDAO.h" 
#include "NacosClient.h"

// 采购订单列表分页查询实现
PurchaseDetaiPagelDTO::Wrapper PurchaseDetailService::listAll(const PurchaseDetailQuery::Wrapper& query)
{
    // 构建分页返回对象
    auto pages = PurchaseDetaiPagelDTO::createShared();
    pages->pageIndex = query->pageIndex;
    pages->pageSize = query->pageSize;

    // 查询总条数
    PurchaseDetailDAO dao;
    uint64_t count = dao.count(query);
    if (count <= 0)
    {
        return pages; // 无数据时直接返回空分页
    }

    // 分页查询数据
    pages->total = count;
    pages->calcPages(); // 计算总页数
    std::list<PurchaseDetailViewDO> data_list = dao.selectWithPage(query);

    // 将DO转换为DTO并添加到分页结果
    for (auto& sub : data_list)
    {
        auto dto = PurchaseDetaiPagelDTO::createShared();
        // DO到DTO的字段映射
        ZO_STAR_DOMAIN_DO_TO_DTO(
            dto, sub,
            goodsName, GoodsName,    // 商品名称
            goodsNo, GoodsNo,        // 商品编号
            specModel, SpecModel,    // 规格型号
            attr, Attr,              // 辅助属性
            unit, Unit,              // 单位
            warehouse, Warehouse,    // 仓库
            price, Price,            // 单价
            nums, Nums,              // 数量
            total, Total,            // 金额
            remark, Remark,          // 备注信息
            handle, Handle           // 入库数量
        );
        pages->addData(dto);
    }
    return pages;
}
