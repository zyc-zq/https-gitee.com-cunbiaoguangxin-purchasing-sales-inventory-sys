#pragma once
#ifndef _SELL_MAPPER_H_
#define _SELL_MAPPER_H_

#include "Mapper.h"                  // 项目基础 Mapper 类
#include "domain/do/SellViewDO.h" // 销售单主表 DO ————合并时换成#include "domain/do/SellDO.h"

/**
 * 销售单数据映射器（将 ResultSet 映射为 PtrSellDO）
 */
class SellMapper : public Mapper<PtrSellDO> {
public:
    /**
     * 实现 Mapper 的核心方法：从 ResultSet 提取字段并构建 SellDO 对象
     * @param resultSet 数据库查询结果集
     * @return 映射后的销售单智能指针对象
     */
    PtrSellDO mapper(ResultSet* resultSet) const override {
        auto sellDO = std::make_shared<SellDO>();
        // 调用公共setter方法赋值（避免直接访问private字段）
        sellDO->setId(resultSet->getString(1));         // 第1列：id
        sellDO->setSource(resultSet->getString(2));     // 第2列：source
        sellDO->setFrame(resultSet->getString(3));      // 第3列：frame
        sellDO->setCustomer(resultSet->getString(4));   // 第4列：customer
        sellDO->setTime(resultSet->getString(5));       // 第5列：time
        sellDO->setNumber(resultSet->getString(6));     // 第6列：number
        sellDO->setTotal(resultSet->getDouble(7));      // 第7列：total
        sellDO->setActual(resultSet->getDouble(8));     // 第8列：actual
        sellDO->setMoney(resultSet->getDouble(9));      // 第9列：money
        sellDO->setCost(resultSet->getDouble(10));      // 第10列：cost
        sellDO->setAccount(resultSet->getString(11));   // 第11列：account
        sellDO->setPeople(resultSet->getString(12));    // 第12列：people
        sellDO->setLogistics(resultSet->getString(13)); // 第13列：logistics
        sellDO->setFile(resultSet->getString(14));      // 第14列：file
        sellDO->setData(resultSet->getString(15));      // 第15列：data
        sellDO->setMore(resultSet->getString(16));      // 第16列：more
        sellDO->setExamine(resultSet->getInt(17));    // 第17列：examine
        sellDO->setNucleus(resultSet->getInt(18));    // 第18列：nucleus
        sellDO->setCse(resultSet->getInt(19));        // 第19列：cse
        sellDO->setInvoice(resultSet->getInt(20));    // 第20列：invoice
        sellDO->setCheck(resultSet->getInt(21));      // 第21列：check
        sellDO->setUser(resultSet->getString(22));      // 第22列：user
        return sellDO;
    }
};


#endif // !_SELL_MAPPER_H_