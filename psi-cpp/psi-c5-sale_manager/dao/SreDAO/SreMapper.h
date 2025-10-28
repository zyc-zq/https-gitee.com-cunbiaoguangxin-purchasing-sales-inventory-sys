#ifndef _SRE_MAPPER_H_
#define _SRE_MAPPER_H_

#include "Mapper.h"
#include "domain/do/SreDO.h"
#include "domain/do/SreInfoDO.h"

class SreMapper : public Mapper<PtrSreDO> {
public:
        PtrSreDO mapper(ResultSet* resultSet) const override {
        auto sreDO = std::make_shared<SreDO>();
        // 按`sre`表字段顺序映射（需与数据库表字段顺序完全对齐）
        sreDO->setId(resultSet->getString(1));         // 第1列：id
        sreDO->setSource(resultSet->getString(2));     // 第2列：source
        sreDO->setFrame(resultSet->getString(3));      // 第3列：frame
        //sreDO->setCustomer(resultSet->getString(4));   // 第4列：customer
        sreDO->setTime(resultSet->getString(5));       // 第5列：time
        sreDO->setNumber(resultSet->getString(6));     // 第6列：number
        //sreDO->setTotal(resultSet->getDouble(7));      // 第7列：total
        sreDO->setActual(resultSet->getDouble(8));     // 第8列：actual
        sreDO->setMoney(resultSet->getDouble(9));      // 第9列：money
        sreDO->setCost(resultSet->getDouble(10));      // 第10列：cost
        sreDO->setAccount(resultSet->getString(11));   // 第11列：account
        sreDO->setPeople(resultSet->getString(12));    // 第12列：people
        sreDO->setLogistics(resultSet->getString(13)); // 第13列：logistics
        sreDO->setFile(resultSet->getString(14));      // 第14列：file
        sreDO->setData(resultSet->getString(15));      // 第15列：data
        sreDO->setMore(resultSet->getString(16));      // 第16列：more
        sreDO->setExamine(resultSet->getInt(17));    // 第17列：examine
        sreDO->setNucleus(resultSet->getInt(18));    // 第18列：nucleus
        sreDO->setCse(resultSet->getInt(19));        // 第19列：cse
        sreDO->setInvoice(resultSet->getInt(20));    // 第20列：invoice
        sreDO->setCheck(resultSet->getInt(21));      // 第21列：check
        sreDO->setUser(resultSet->getString(22));      // 第22列：user
        return sreDO;
    }
};

// 明细表SreInfoMapper（若需映射明细表，需补充实现）
class SreInfoMapper : public Mapper<PtrSreInfoDO> {
public:
        PtrSreInfoDO mapper(ResultSet* resultSet) const override {
        auto infoDO = std::make_shared<SreInfoDO>();
        // 按`sre_info`表字段顺序映射
        infoDO->setId(resultSet->getString(1));         // 明细表ID
        infoDO->setPid(resultSet->getString(2));        // 主表ID（pid）
        infoDO->setGoods(resultSet->getString(3));      // 商品名称
        infoDO->setAttr(resultSet->getString(4));       // 规格
        infoDO->setPrice(resultSet->getDouble(5));      // 单价
        //infoDO->setNums(resultSet->getDouble(6));       // 数量
        infoDO->setTotal(resultSet->getDouble(7));      // 金额
        // 其他字段按需映射...
        return infoDO;
    }
};

#endif // !_SRE_MAPPER_H_