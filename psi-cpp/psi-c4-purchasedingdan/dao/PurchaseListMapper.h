#ifndef _PURCHASELIST_MAPPER_
#define _PURCHASELIST_MAPPER_

#include "Mapper.h"
#include "../domain/do/PurchaseDingDanDO.h"

/**
 * 采购订单DO与数据库字段的映射器
 */
class PurchaseListMapper : public Mapper<PurchaseDingDanDO> {
public:
    PurchaseDingDanDO mapper(ResultSet* resultSet) const override {
        PurchaseDingDanDO data;
        data.setId(resultSet->getString(1));
        data.setSource(resultSet->getString(2));
        data.setFrame(resultSet->getString(3));
        data.setSupplier(resultSet->getString(4));
        data.setTime(resultSet->getString(5));
        data.setNumber(resultSet->getString(6));
        data.setTotal(resultSet->getDouble(7));
        data.setActual(resultSet->getDouble(8));
        data.setPeople(resultSet->getString(9));
        data.setArrival(resultSet->getString(10));
        data.setLogistics(resultSet->getString(11));
        data.setFile(resultSet->getString(12));
        data.setData(resultSet->getString(13));
        data.setMore(resultSet->getString(14));
        data.setExamine(resultSet->getInt(15));
        data.setState(resultSet->getInt(16));
        data.setUser(resultSet->getString(17));
        return data;
    }
};

#endif // !_PURCHASELIST_MAPPER_