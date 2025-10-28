#include "SreService.h"
#include "./dao/SreDAO/SreDAO.h"       // 假设已经实现的SreDAO
#include "domain/do/SreDO.h"     // 销售退货单主表DO
#include "domain/do/SreInfoDO.h" // 销售退货单明细表DO

StringJsonVO::Wrapper SreService::update(const SreUpdateDTO::Wrapper& dto) {
    auto resp = StringJsonVO::createShared();
    try {
        // 1. DTO → DO 转换
        auto sreDO = std::make_shared<SreDO>();
        sreDO->setId(dto->id);
        //if (dto->customer)      sreDO->setCustomer(dto->customer.getValue(""));
        if (dto->time)          sreDO->setTime(dto->time.getValue(""));
        if (dto->data)          sreDO->setData(dto->data.getValue(""));
        if (dto->logistics)     sreDO->setLogistics(dto->logistics.getValue(""));
        if (dto->file)          sreDO->setFile(dto->file.getValue(""));
        if (dto->more)          sreDO->setMore(dto->more.getValue(""));

        // 2. 调用DAO执行修改
        SreDAO dao;
        bool isSuccess = dao.update(sreDO);

        // 3. 构造响应VO
        resp->code = 200;
        resp->message = isSuccess ? "销售退货单修改成功" : "销售退货单修改失败";
        resp->data = isSuccess ? "success" : "fail";
    }
    catch (const std::exception& e) {
        resp->code = 500;
        resp->message = "系统异常：" + std::string(e.what());
        resp->data = "";
    }
    return resp;
}

std::vector<SreExportSimpleDTO::Wrapper> SreService::querySimpleList(const SreExportSimpleQuery::Wrapper& query) {
    // 1. 调用DAO查询主表数据
    SreDAO dao;
    auto sreDOList = dao.querySimpleList(
        query->startDate,
        query->endDate,
        query->examineStatus
    );

    // 2. DO → DTO 转换
    std::vector<SreExportSimpleDTO::Wrapper> dtoList;
    for (const auto& doItem : sreDOList) {
        auto dto = SreExportSimpleDTO::createShared();
        dto->id = doItem->getId();
        dto->number = doItem->getNumber();
        //dto->customer = doItem->getCustomer();
        dto->time = doItem->getTime();
        //dto->total = doItem->getTotal();
        dto->examine = doItem->getExamine();
        dto->data = doItem->getData();
        dtoList.push_back(dto);
    }
    return dtoList;
}

std::vector<SreExportDetailDTO::Wrapper> SreService::queryDetailList(const SreExportDetailQuery::Wrapper& query) {
    // 1. 调用DAO查询主表+明细表关联数据
    SreDAO dao;
    auto detailDOList = dao.queryDetailList(
        query->orderNoLike,
        query->customer,
        query->examineStatus
    );

    // 2. DO → DTO 转换（主表+商品明细）
    std::vector<SreExportDetailDTO::Wrapper> dtoList;
    for (const auto& detailDO : detailDOList) {
        auto dto = SreExportDetailDTO::createShared();
        // 主表信息转换：detailDO是对象，mainDO是智能指针 → 用 .mainDO-> 访问
        dto->id = detailDO.mainDO->getId();
        dto->number = detailDO.mainDO->getNumber();
        //dto->customer = detailDO.mainDO->getCustomer();
        dto->time = detailDO.mainDO->getTime();
        //dto->total = detailDO.mainDO->getTotal();
        dto->examine = detailDO.mainDO->getExamine();
        dto->data = detailDO.mainDO->getData();

        // 商品明细转换：itemDOList是std::vector<智能指针> → 遍历后转换为oatpp::Vector
        auto oatppItems = oatpp::data::mapping::type::Vector<SreSingleInfoDTO::Wrapper>::createShared();
        for (const auto& itemDO : detailDO.itemDOList) {
            auto itemDTO = SreSingleInfoDTO::createShared();
            itemDTO->goods = itemDO->getGoods();
            itemDTO->attr = itemDO->getAttr();
            itemDTO->price = itemDO->getPrice();
            //itemDTO->nums = itemDO->getNums();
            itemDTO->total = itemDO->getTotal();
            oatppItems->push_back(itemDTO);
        }
        dto->items = oatppItems;
        dtoList.push_back(dto);
    }
    return dtoList;
}